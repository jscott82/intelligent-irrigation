package com.intelligentControlSystems;

import java.io.IOException;

import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Properties;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import com.intelligentControlSystems.dataTypes.Codes;
import com.intelligentControlSystems.dataTypes.Weather;
import com.intelligentControlSystems.dataTypes.WeatherList;
import com.intelligentControlSystems.helperFunctions.Logger;

/*
 import javax.xml.transform.OutputKeys;
 import javax.xml.transform.Transformer;
 import javax.xml.transform.TransformerException;
 import javax.xml.transform.TransformerFactory;
 import javax.xml.transform.dom.DOMSource;
 import javax.xml.transform.stream.StreamResult;
 import java.io.OutputStream;
 import java.io.OutputStreamWriter;
 import java.io.UnsupportedEncodingException;
*/

public class WeatherDetail {
	private static WeatherList _weatherDetail = Controller.weatherDetail;
	static Document ndfdDoc = null;

	public static void callNOAA() {
		Properties systemProperties = Controller.systemProperties;
		Boolean wxForecastEnabled = Boolean.valueOf(systemProperties.getProperty("wx.enableForecast").trim());
		String latitude = systemProperties.getProperty("Latitude");
		String longitude = systemProperties.getProperty("Longitude");
		if (!wxForecastEnabled){
			return;
		}
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "WeatherDetail.callNOAA", "Calling NOAA.");

		String wxProvider = systemProperties.getProperty("wx.Provider");

		// Make sure we have the right parms
		if (latitude.length() < 2){
			Logger.logEvent(Codes.LOGLEVEL_WARNING, "WeatherDetail.callNOAA", "Latitude is not set in controllerconfig.properties.  Skipping the weather update");
			return;
		}
		if (longitude.length() < 2){
			Logger.logEvent(Codes.LOGLEVEL_WARNING, "WeatherDetail.callNOAA", "Longitude is not set in controllerconfig.properties.  Skipping the weather update");
			return;
		}
		if (!wxProvider.toLowerCase().startsWith("http")){
			Logger.logEvent(Codes.LOGLEVEL_WARNING, "WeatherDetail.callNOAA", "wx.provider in ControllerConfig.properties is invalid (must start with http or https.  Skipping the weather update");
			return;
		}

		// Define the NDFD parameters we want to return.
		// Note: the mapping from their parameter to our local table is hard coded in updateParameter..
		// So if you add a new one, you need to update the mapper too
		String[] ndfdParms = { "temp:temperature", // setTemperature
				"rh:xxx", // setRelativeHumidity
				"pop12:probability-of-precipitation", // setPOP
				"sky:cloud-amount", // setCloudCover
				"wspd:wind-speed", // setWindSpeed
				"dew:xxx", // setDewPoint
				"qpf:precipitation" }; // setPrecipitationQTY
		
		// Go get the NOAA forecast XML
		try {
			DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			DocumentBuilder db;
			db = dbf.newDocumentBuilder();

			// Create the request URL
			//String zipCodeList = "zipCodeList=" + zipCode;
			String lat = "lat=" + latitude;
			String lon = "lon=" + longitude;
			String product = "product=time-series";
			String beginDate = "begin=";
			String endDate = "end=";
			String sURL = wxProvider + "?" + lat + "&" + lon + "&" + product + "&" + beginDate + "&" + endDate;
			// Add in the required parameters
			for (String ndfdParm : ndfdParms) {
				String parm = ndfdParm.substring(0, ndfdParm.indexOf(":"));
				sURL = sURL + "&" + parm + "=" + parm;
			}

			Logger.logEvent(Codes.LOGLEVEL_CONFIG, "WeatherDetail.CallNOAA", "URL:" + sURL) ;
			URL url = new URL(sURL);
			ndfdDoc = db.parse(url.openStream());
			// ndfdDoc = db.parse("C:\\workspace\\Weather\\NewFile.xml");
            //printDocument(ndfdDoc, System.out);
		} catch (ParserConfigurationException | SAXException | IOException e) {
			Logger.logEvent(Codes.LOGLEVEL_WARNING, "WeatherDetail.CallNOAA", "Failed to parse the returned XML.  Skipping the weather update") ;
			return;
		}

		// Reset the list and create new entries for each hour for 7 days
		_weatherDetail.clear();
		Calendar cal = (Calendar) Controller.currentDate.clone();
		cal.set(Calendar.MINUTE, 0);
		cal.set(Calendar.SECOND, 0);
		cal.set(Calendar.MILLISECOND,0);
		for (int i = 0; i <= (24 * 7); i++) {
			Weather newForecast = new Weather();
			newForecast.setDateHour((Calendar) cal.clone());
			_weatherDetail.appendForecast(newForecast);
			cal.add(Calendar.HOUR_OF_DAY, 1);
		}
		
		// Update our local table
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "WeatherDetail.update", "Updating Temperatures.");
		updateParameter("/dwml/data/parameters/temperature[@type='hourly']");
		
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "WeatherDetail.update", "Updating Cloud Cover.");
		updateParameter("/dwml/data/parameters/cloud-amount[@type='total']");
		
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "WeatherDetail.update", "Updating Wind Speeds.");
		updateParameter("/dwml/data/parameters/wind-speed[@type='sustained']");
		
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "WeatherDetail.update", "Updating Probability of Precipitation.");
		updateParameter("/dwml/data/parameters/probability-of-precipitation[@type='12 hour']");
		
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "WeatherDetail.update", "Updating Humidity");
		updateParameter("/dwml/data/parameters/humidity[@type='relative']");
		
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "WeatherDetail.update", "Updating Dew Point");
		updateParameter("/dwml/data/parameters/temperature[@type='dew point']");
		
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "WeatherDetail.update", "Updating Precip Qty");
		updateParameter("/dwml/data/parameters/precipitation");
		
		_weatherDetail.writeToDisk();
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "WeatherDetail.CallNOAA", "Weather Update Complete.");
	}

	private static void updateParameter(String _xQuery) {
		try {
			XPath xPath = XPathFactory.newInstance().newXPath();
			String layoutKey = xPath.compile(_xQuery + "/@time-layout").evaluate(ndfdDoc);
			NodeList parmValues = (NodeList) xPath.compile(_xQuery + "/value")
					.evaluate(ndfdDoc, XPathConstants.NODESET);

			// Ensure we received at least one parameter
			Logger.logEvent(Codes.LOGLEVEL_FINER, "WeatherDetail.updateParameter", "Recieved:" + parmValues.getLength() + " values for:"
							+ _xQuery);
			if (parmValues.getLength() <= 0) {
				Logger.logEvent(Codes.LOGLEVEL_WARNING, "WeatherDetail.updateParameter", "This parameter does not exist in the returned XML, parameter:" + _xQuery);
				return;
			}
			// iterate over each value received / assign a date to it / Add it
			// to our table
			for (int i = 0; i < parmValues.getLength(); i++) {
				Node valueNode = parmValues.item(i);
				String parmValue = valueNode.getTextContent();
				Logger.logEvent(Codes.LOGLEVEL_FINER, "WeatherDetail.updateParameter", "Parameter retrieved, parmValue" + ":" + parmValue);
				// Date[0]= start date, date[1]=end date
				Calendar[] dates = getStartEndDates(ndfdDoc, layoutKey, i);

				// Iterate over each of our local forecast rows to see which
				// ones can be updated
				for (int fIndex = 0; fIndex < _weatherDetail.getList().size(); fIndex++) {
					Weather weatherData = _weatherDetail.getForecastByIndex(fIndex);
					Calendar referenceDate = weatherData.getDateHour();
					if ((dates[0].before(referenceDate) || dates[0].equals(referenceDate)) && (dates[1].after(referenceDate) || dates[1].equals(referenceDate))) {
						switch (_xQuery) {
						case "/dwml/data/parameters/temperature[@type='hourly']":
							weatherData.setTemperature(Integer.parseInt(parmValue));
							break;
						case "/dwml/data/parameters/cloud-amount[@type='total']":
							weatherData.setCloudCover(Integer.parseInt(parmValue));
							break;
						case "/dwml/data/parameters/wind-speed[@type='sustained']":
							weatherData.setWindSpeed(Integer.parseInt(parmValue));
							break;
						case "/dwml/data/parameters/probability-of-precipitation[@type='12 hour']":
							// System.out.println("pop:" + parmValue + " date:" + forecast.getDateHour().getTime());
							weatherData.setPOP(Integer.parseInt(parmValue));
							break;
						case "/dwml/data/parameters/humidity[@type='relative']":
							weatherData.setRelativeHumidity(Integer.parseInt(parmValue));
							break;
						case "/dwml/data/parameters/temperature[@type='dew point']":
							weatherData
									.setDewPoint(Integer.parseInt(parmValue));
							break;
						case "/dwml/data/parameters/precipitation":
							// Since this metric is precip over 6 hours, need to divide by 6 for hourly.
							weatherData.setPrecipitationQTY(Double.parseDouble(parmValue)/6);
							break;
						default:
							Logger.logEvent(Codes.LOGLEVEL_WARNING, "WeatherDetail.updateParameter", "Invalid xQuery string defined:" + _xQuery);
						}
						weatherData.setSource("NDFD");
						_weatherDetail.updateForecast(fIndex, weatherData);
					}
				}
			}
		} catch (XPathExpressionException e) {
			e.printStackTrace();
		}
	}

	private static Calendar[] getStartEndDates(Document doc, String _timeLayoutKey, int _index) {
		Calendar[] dates = { (Calendar) Codes.defaultDate().clone(), (Calendar) Codes.defaultDate().clone() };
		SimpleDateFormat wxDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
		
		try {
			NodeList timeLayoutNL = doc.getElementsByTagName("time-layout");
			// Ensure we find at least one time layout
			if (timeLayoutNL.getLength() < 1) {
				Logger.logEvent(Codes.LOGLEVEL_WARNING, "WeatherDetail.getStartEndDates", "No time-layout keys found in the XML, something is terribly wrong:");
				return dates;
			}
			
			// Iterate over each time layout node looking for the requested
			Boolean timeLayoutFound = false;
			for (int i = 0; i < timeLayoutNL.getLength(); i++) {
				Element timeLayoutElem = (Element) timeLayoutNL.item(i);
				String timeLayoutKey = timeLayoutElem.getElementsByTagName("layout-key").item(0).getTextContent();
				if (timeLayoutKey.equals(_timeLayoutKey)) {
					// Make sure we have at least a start date
					Node startTimeNode = timeLayoutElem.getElementsByTagName("start-valid-time").item(_index);
					if (startTimeNode != null) {
						String sStartDate = startTimeNode.getTextContent();
						dates[0].setTime(wxDateFormat.parse(sStartDate));
					} else {
						Logger.logEvent(Codes.LOGLEVEL_WARNING, "WeatherDetail.getStartEndDates", "No start times found for time-layout-key:" + _timeLayoutKey);
						return dates;
					}
					// Test if EndDate is provided
					Node endTimeNode = timeLayoutElem.getElementsByTagName("end-valid-time").item(_index);
					if (endTimeNode != null) {
						String sEndDate = endTimeNode.getTextContent();
						dates[1].setTime(wxDateFormat.parse(sEndDate));
					} else {
						// If end date is not set, go look at the next start date
						Node tempNode = timeLayoutElem.getElementsByTagName("start-valid-time").item(_index + 1);
						if (tempNode != null) {
							String sTempDate = tempNode.getTextContent();
							dates[1].setTime(wxDateFormat.parse(sTempDate));
						// If all else fails, assume 3 hour interval
						} else {
							dates[1] = (Calendar) dates[0].clone();
							dates[1].add(Calendar.HOUR_OF_DAY, 3);
						}
					}
					timeLayoutFound = true;
				}
			}
			if (timeLayoutFound==false){
				Logger.logEvent(Codes.LOGLEVEL_WARNING, "WeatherDetail.getStartEndDates", "Time-Layout_Key not found:" + _timeLayoutKey);
			}

		} catch (ParseException e) {
			e.printStackTrace();
		}
		return dates;
	}
/*	
	  private static void printDocument(Document doc, OutputStream out){
	  TransformerFactory tf = TransformerFactory.newInstance(); Transformer
	  transformer; try { transformer = tf.newTransformer();
	  transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "no");
	  transformer.setOutputProperty(OutputKeys.METHOD, "xml");
	  transformer.setOutputProperty(OutputKeys.INDENT, "yes");
	  transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
	  transformer.setOutputProperty
	  ("{http://xml.apache.org/xslt}indent-amount", "4");
	  
	  transformer.transform(new DOMSource(doc), new StreamResult(new
	  OutputStreamWriter(out, "UTF-8")));
	  
	  } catch (UnsupportedEncodingException | TransformerException e) {
	  e.printStackTrace(); }
	  
	  }
	*/ 
}
