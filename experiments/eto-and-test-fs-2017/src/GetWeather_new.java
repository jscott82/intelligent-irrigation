

import java.io.FileInputStream;
import java.io.FileNotFoundException;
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

public class GetWeather_new {
	
	public static WeatherList _weatherList;
	static Document ndfdDoc = null;
	static int updateInterval = 24;
	
	public static void main(String[] args) {
		String _latitude = "35.050869";
		String _longitude = "-80.824914";
		
		Calendar starttime = Calendar.getInstance();
		callNOAA(_latitude, _longitude );
		Calendar endtime = Calendar.getInstance();
		System.out.println("Run Time:" + String.valueOf(endtime.getTimeInMillis() - starttime.getTimeInMillis()));
		
	}
	
	public static void callNOAA(String _latitude, String _longitude) {
		_weatherList = new WeatherList();
		String weatherFile = "weatherfile.xml";
		
		_weatherList.initialize(weatherFile);
		
		// Enforce update interval
		Calendar dateThreshold = Calendar.getInstance();
		dateThreshold.add(Calendar.HOUR, (updateInterval * -1));
		if (_weatherList.getLastUpdate().after(dateThreshold)) {
			return;
		}

		// Prune all times older than 7 days
		Calendar thresholdDate = Calendar.getInstance();
		thresholdDate.add(Calendar.DATE, -7);
		for (int i =0; i < _weatherList.getList().size(); i++){
			Weather forecast = _weatherList.getForecastByIndex(i);
			if (forecast.dateHour.before(thresholdDate)){
				_weatherList.removeEntry(i);;
			} else {
				continue;
			}
		}
		
		// First make sure we have a forecastdef for each hour for 7 days in the
		// future
		Calendar cal = Calendar.getInstance();
		for (int i = 0; i <= (24 * 7); i++) {
			if (_weatherList.getIndexForDate(cal) == 999999) {
				_weatherList.createForecast(cal);
			}
			cal.add(Calendar.HOUR_OF_DAY, 1);
		}

		// Find index for current date/time
		int startIndex = _weatherList.getIndexForDate(Calendar.getInstance());
		if (startIndex == 999999) {
			logEvent(1, "GetForecast.callNOAA", "Failed to create row for current date.  This should never happen.");
			return;
		} else {
			logEvent(1, "GetForecast.callNOAA", "WeatherInfo Index for current date/time:" + startIndex);
		}

		// Go get the NOAA forecast XML
		logEvent(1, "GetForecast.callNOAA", "Calling NOAA.");
		// Define the NDFD parameters we want to return.
		// Note: the mapping from their parameter to our local table is hard coded in updateParameter..
		// So if you add a new one, you need to update the mapper too
		String[] ndfdParms = { "temp:temperature", // setTemperature
				//"rh:xxx", // setRelativeHumidity
				"pop12:probability-of-precipitation", // setPOP
				"sky:cloud-amount", // setCloudCover
				"wspd:wind-speed", // setWindSpeed
				//"dew:xxx", // setDewPoint
				"qpf:precipitation" }; // setPrecipitationQTY
		try {
			DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			DocumentBuilder db;
			db = dbf.newDocumentBuilder();

			// Create the request URL
			
			String NOAAHost = "https://graphical.weather.gov";
			String meathod = "/xml/SOAP_server/ndfdXMLclient.php";
			//String zipCodeList = "zipCodeList=" + zipCode;
			String lat = "lat=" + _latitude;
			String lon = "lon=" + _longitude;
			String product = "product=time-series";
			String beginDate = "begin=";
			String endDate = "end=";
			String sURL = NOAAHost + meathod + "?" + lat + "&" + lon + "&" + product + "&" + beginDate + "&" + endDate;
			// Add in the required parameters
			for (String ndfdParm : ndfdParms) {
				String parm = ndfdParm.substring(0, ndfdParm.indexOf(":"));
				sURL = sURL + "&" + parm + "=" + parm;
			}

			logEvent(1, "GetForecast.CallNOAA", "URL:" + sURL) ;
			URL url = new URL(sURL);
			ndfdDoc = db.parse(url.openStream());
			// ndfdDoc = db.parse("C:\\workspace\\Weather\\NewFile.xml");
            //printDocument(ndfdDoc, System.out);
		} catch (ParserConfigurationException | SAXException | IOException e) {
			e.printStackTrace();
		}

		// Update our local table
		logEvent(1, "GetForecast.UpdateLocal", "Updating Temperatures.");
		updateParameter(startIndex, "/dwml/data/parameters/temperature[@type='hourly']");
		
		logEvent(1, "GetForecast.UpdateLocal", "Updating Cloud Cover.");
		updateParameter(startIndex, "/dwml/data/parameters/cloud-amount[@type='total']");
		
		logEvent(1, "GetForecast.UpdateLocal", "Updating Wind Speeds.");
		updateParameter(startIndex, "/dwml/data/parameters/wind-speed[@type='sustained']");
		
		logEvent(1, "GetForecast.UpdateLocal", "Updating Probability of Precipitation.");
		updateParameter(startIndex, "/dwml/data/parameters/probability-of-precipitation[@type='12 hour']");
		
		//logEvent(1, "GetForecast.UpdateLocal", "Updating Humidity");
		//updateParameter(startIndex,	"/dwml/data/parameters/humidity[@type='relative']");
		
		//logEvent(1, "GetForecast.UpdateLocal", "Updating Dew Point");
		//updateParameter(startIndex,	"/dwml/data/parameters/temperature[@type='dew point']");
		
		logEvent(1, "GetForecast.UpdateLocal", "Updating Precip Qty");
		updateParameter(startIndex, "/dwml/data/parameters/precipitation");
		
		logEvent(1, "GetForecast.UpdateLocal", "Weather Update Complete");
		
		_weatherList.writeToDisk();
	}

	private static void updateParameter(int _startIndex, String _xQuery) {
		try {
			XPath xPath = XPathFactory.newInstance().newXPath();
			String layoutKey = xPath.compile(_xQuery + "/@time-layout").evaluate(ndfdDoc);
			NodeList parmValues = (NodeList) xPath.compile(_xQuery + "/value").evaluate(ndfdDoc, XPathConstants.NODESET);

			// Ensure we received at least one parameter
			logEvent(1, "GetForecast.updateParameter",	"Recieved:" + parmValues.getLength() + " values for:" + _xQuery);
			if (parmValues.getLength() <= 0) {
				logEvent(1, "GetForecast.updateParameter", "This parameter does not exist in the returned XML, parameter:" + _xQuery);
				return;
			}
			
			// iterate over each value received / assign a date to it / Add it to our table
			for (int i = 0; i < parmValues.getLength(); i++) {
				Node valueNode = parmValues.item(i);
				String parmValue = valueNode.getTextContent();
				// Date[0]= start date, date[1]=end date
				Calendar[] dates = getStartEndDates(ndfdDoc, layoutKey, i);
				SimpleDateFormat DEFAULT_DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				logEvent(1, "GetForecast.updateParameter", "Updating local weather, parmValue:" + parmValue + " StartDate:" + DEFAULT_DATE_FORMAT.format(dates[0].getTime())+ " EndDate:" + DEFAULT_DATE_FORMAT.format(dates[1].getTime()));
				// Iterate over each of our local forecast rows to see which ones can be updated
				boolean dateFound = false;
				for (int fIndex = _startIndex; fIndex < _weatherList.getList().size(); fIndex++) {
					//logEvent(1, "GetForecast.GetForecast.updateParameter", "Searching " + ":" + parmValue);
					Weather weatherData = _weatherList.getForecastByIndex(fIndex);
					Calendar referenceDate = weatherData.getDateHour();
					if ((dates[0].before(referenceDate) || dates[0].equals(referenceDate)) && (dates[1].after(referenceDate) || dates[1].equals(referenceDate))) {
						dateFound = true;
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
							weatherData.setDewPoint(Integer.parseInt(parmValue));
							break;
						case "/dwml/data/parameters/precipitation":
							// Hard coded for now.  QPT =  is cumulative over a 6 hour period...
							weatherData.setPrecipitationQTY(Double.parseDouble(parmValue)/6);
							break;
						default:
							logEvent(1, "GetForecast.updateParameter", "Invalid xQuery string defined:" + _xQuery);
						}
						weatherData.setSource("NDFD");
						_weatherList.updateForecast(fIndex, weatherData);
					}
				}
				if (!dateFound){
					logEvent(1, "GetForecast.updateParameter", "!Unable to find a local date for, parmValue:" + parmValue + " StartDate:" + DEFAULT_DATE_FORMAT.format(dates[0].getTime())+ " EndDate:" + DEFAULT_DATE_FORMAT.format(dates[1].getTime()));
				}
			}
		} catch (XPathExpressionException e) {
			e.printStackTrace();
		}
	}

	private static Calendar[] getStartEndDates(Document doc, String _timeLayoutKey, int _index) {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
		Calendar[] dates = { Calendar.getInstance(), Calendar.getInstance() };
		dates[0].clear();
		dates[1].clear();

		try {
			NodeList timeLayoutNL = doc.getElementsByTagName("time-layout");
			// Ensure we find at least one time layout
			if (timeLayoutNL.getLength() < 1) {
				logEvent(1, "GetForecast.getStartEndDates", "No time-layout keys found in the XML, something is terribly wrong:");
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
						dates[0].setTime(sdf.parse(sStartDate));
					} else {
						logEvent(1, "GetForecast.getStartEndDates", "No start times found for time-layout-key:" + _timeLayoutKey);
						return dates;
					}
					// Test if EndDate is provided
					Node endTimeNode = timeLayoutElem.getElementsByTagName("end-valid-time").item(_index);
					if (endTimeNode != null) {
						String sEndDate = endTimeNode.getTextContent();
						dates[1].setTime(sdf.parse(sEndDate));
					} else {
						// If end date is not set, go look at the next start date
						Node tempNode = timeLayoutElem.getElementsByTagName("start-valid-time").item(_index + 1);
						if (tempNode != null) {
							String sTempDate = tempNode.getTextContent();
							dates[1].setTime(sdf.parse(sTempDate));
						} else {
							dates[1] = (Calendar) dates[0].clone();
							dates[1].add(Calendar.HOUR_OF_DAY, 3);
						}

					}
					timeLayoutFound = true;
				}
			}
			if (timeLayoutFound==false){
				logEvent(1, "GetForecast.getStartEndDates", "Time-Layout_Key not found:" + _timeLayoutKey);
			}

		} catch (ParseException e) {
			e.printStackTrace();
		}
		return dates;
	}
	private static void logEvent (int severityString, String _module, String _message) {
		SimpleDateFormat DEFAULT_DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		System.out.println(DEFAULT_DATE_FORMAT.format(Calendar.getInstance().getTime()) + " | " + severityString + " | " + _module + " | " + _message);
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
