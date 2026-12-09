import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;





import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.xpath.XPathExpression;
import org.xml.sax.SAXException;


 
public class Weather_REST {
	static Document doc = null;
	static ForecastList forecastList = new ForecastList();
	
	public static void main(String[] args) {
		forecastList.initialize("c:\\temp\\controller\\forecastlist.xml");
		
		// Define the NDFD parameters we want to return.
		// Note: the mapping from their parameter to our local table is hard coded in updateParameter.. 
		//       So if you add a new one, you need to update the mapper too
		String [] ndfdParms = {
				"temp:temperature",                    //setTemperature
				"rh:xxx",							   //setRelativeHumidity
				"pop12:probability-of-precipitation",  //setPOP
				"sky:cloud-amount",                    //setCloudCover
				"wspd:wind-speed",                     //setWindSpeed
				"dew:xxx",							   //setDewPoint
				"qpf:precipitation"};				   //setPrecipitationQTY
		
		// First make sure we have a forecastdef for each hour for 7 days in the future
		Calendar cal = Calendar.getInstance();
		for (int i = 0; i <= (24 * 7); i++){
			if (forecastList.getIndexForDate(cal) == 999999){
				forecastList.createForecast(cal);
			}
			cal.add(Calendar.HOUR_OF_DAY, 1);
		}
		
		// Find index for current date/time
		int startIndex = forecastList.getIndexForDate(Calendar.getInstance());
		if (startIndex == 999999){
			//TODO Error
			System.out.println("Error 999999");
			return;
		} else {
			//System.out.println("Index:" + startIndex);
		}
		
		// Go get the NOAA forecast XML
		try {
			DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			DocumentBuilder db;
			db = dbf.newDocumentBuilder();

			// Create the request URL
			String NOAAHost = "http://graphical.weather.gov";
			String meathod = "/xml/sample_products/browser_interface/ndfdXMLclient.php";
			String zipCode = "zipCodeList=28277";
			String product = "product=time-series";
			String beginDate = "begin=2014-02-12T00:00:00";
			String endDate = "end=2015-04-20T00:00:00";

			//URL url = new URL("http://graphical.weather.gov/xml/sample_products/browser_interface/ndfdXMLclient.php?zipCodeList=28277&product=time-series&begin=2014-02-12T00:00:00&end=2015-04-20T00:00:00&temp=temp&pop12=pop12&sky=sky&rh=rh&wspd=wspd");
			String sURL = NOAAHost + meathod +"?" + zipCode + "&" + product + "&" +beginDate + "&" + endDate;
			// Add in the required parameters
			for (String ndfdParm : ndfdParms){
				String parm = ndfdParm.substring(0,ndfdParm.indexOf(":"));
				sURL = sURL + "&" + parm + "=" + parm; 
			}
			URL url = new URL(sURL);
			
			// Get the XML doc
			doc = db.parse(url.openStream());
			//doc = db.parse("C:\\workspace\\Weather\\NewFile.xml");

			printDocument(doc, System.out);
		} catch (ParserConfigurationException | SAXException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
			
		//updateTemperature(startIndex);
		
		// Update our local table
		updateParameter (startIndex, "/dwml/data/parameters/temperature[@type='hourly']");
		updateParameter (startIndex, "/dwml/data/parameters/cloud-amount[@type='total']");
		updateParameter (startIndex, "/dwml/data/parameters/wind-speed[@type='sustained']");
		updateParameter (startIndex, "/dwml/data/parameters/probability-of-precipitation[@type='12 hour']");
		updateParameter (startIndex, "/dwml/data/parameters/humidity[@type='relative']");
		updateParameter (startIndex, "/dwml/data/parameters/temperature[@type='dew point']");
		updateParameter (startIndex, "/dwml/data/parameters/precipitation");
		
	}

	private static void updateParameter(int _startIndex, String _xQuery){
	    try {
	    	XPathExpression expr = null;
	    	XPath xPath =  XPathFactory.newInstance().newXPath();
	    	String layoutKey = xPath.compile(_xQuery + "/@time-layout").evaluate(doc);
	    	NodeList parmValues = (NodeList) xPath.compile(_xQuery +  "/value").evaluate(doc, XPathConstants.NODESET);
		
	    	// 	Ensure we received at least one parameter
	    	//System.out.println("Recieved:" + parmValues.getLength() + " values for:" + _xQuery);
	    	if (parmValues.getLength() <= 0){
	    		//TODO Error
	    		System.out.println("Error retrieving parameter:" + _xQuery);
	    		return;
	    	}
	    	//iterate over each value received / assign a date to it / Add it to our table
	    	for (int i = 0; i < parmValues.getLength(); i++) {
	    		Node valueNode = parmValues.item(i);
    			String parmValue =  valueNode.getTextContent();
    			//System.out.println("parmValue" + ":" + parmValue);

				// 	Date[0]= start date, date[1]=end date
				Calendar[] dates = getStartEndDates(doc, layoutKey, i);

				// 	Iterate over each of our local forecast rows to see which ones can be updated
				for (int fIndex=_startIndex; fIndex<forecastList.getList().size(); fIndex++){
					ForecastDef forecast = forecastList.getForecastByIndex(fIndex);
					Calendar referenceDate = forecast.getDateHour();
					if ((dates[0].before(referenceDate) || dates[0].equals(referenceDate)) && (dates[1].after(referenceDate) || dates[1].equals(referenceDate))){
						switch (_xQuery) {
			            	case "/dwml/data/parameters/temperature[@type='hourly']":  
			            		forecast.setTemperature(Integer.parseInt(parmValue));
			            		break;
			            	case "/dwml/data/parameters/cloud-amount[@type='total']":  
			            		forecast.setCloudCover(Integer.parseInt(parmValue));
		                		break;
			            	case "/dwml/data/parameters/wind-speed[@type='sustained']":  
			            		forecast.setWindSpeed(Integer.parseInt(parmValue));
		                	 	break;
			            	case "/dwml/data/parameters/probability-of-precipitation[@type='12 hour']":  
			            		//System.out.println("pop:" + parmValue + " date:" + forecast.getDateHour().getTime());
			            		forecast.setPOP(Integer.parseInt(parmValue));
			            		break;
			            	case "/dwml/data/parameters/humidity[@type='relative']":  
			            		forecast.setRelativeHumidity(Integer.parseInt(parmValue));
			            		break;
			            	case "/dwml/data/parameters/temperature[@type='dew point']":  
			            		forecast.setDewPoint(Integer.parseInt(parmValue));
			            		break;
			            	case "/dwml/data/parameters/precipitation":  
			            		forecast.setPrecipitationQTY(Double.parseDouble(parmValue));
			            		break;
			            	default :
			            		//TODO Error
			            		System.out.println("Invalid xQuery string defined:" + _xQuery);
						}
						forecast.setSource("NDFD");
						forecastList.updateForecast(fIndex, forecast);
					}
				}
			}
	    } catch (XPathExpressionException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	    
    }
	
	private static Calendar[] getStartEndDates (Document doc, String _timeLayoutKey, int _index){
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
		Calendar [] dates = {Calendar.getInstance(), Calendar.getInstance() };
		dates[0].clear();
		dates[1].clear();

		try {
			NodeList timeLayoutNL = doc.getElementsByTagName("time-layout");
			//	Ensure we find at least one time layout
			if(timeLayoutNL.getLength() > 0){
				for (int i=0; i<timeLayoutNL.getLength();i++){
					Element timeLayoutElem = (Element) timeLayoutNL.item(i);
					String timeLayoutKey = timeLayoutElem.getElementsByTagName("layout-key").item(0).getTextContent();
					if (timeLayoutKey.equals(_timeLayoutKey)){
						// Make sure we have at least a start date
						Node startTimeNode = timeLayoutElem.getElementsByTagName("start-valid-time").item(_index);
						if (startTimeNode!= null){
							String sStartDate = startTimeNode.getTextContent();
							dates[0].setTime(sdf.parse(sStartDate));
						} else {
							//TODO Start date not found
							System.out.println("eeerror");
							return dates;
						}
						
						// Test if EndDate is provided
						Node endTimeNode = timeLayoutElem.getElementsByTagName("end-valid-time").item(_index);
						if (endTimeNode!= null){
							String sEndDate = endTimeNode.getTextContent();
							dates[1].setTime(sdf.parse(sEndDate));
						} else {
							// Assume 3 hour interval if endDate is not set
							dates[1] = (Calendar) dates[0].clone();
							dates[1].add(Calendar.HOUR_OF_DAY, 3);
						}
					} else {
						//TODO No timelayout found
					}
				}
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return dates;		
	}
	
	private static void printDocument(Document doc, OutputStream out){
	    TransformerFactory tf = TransformerFactory.newInstance();
	    Transformer transformer;
		try {
			transformer = tf.newTransformer();
	    transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "no");
	    transformer.setOutputProperty(OutputKeys.METHOD, "xml");
	    transformer.setOutputProperty(OutputKeys.INDENT, "yes");
	    transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
	    transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");

	    transformer.transform(new DOMSource(doc), new StreamResult(new OutputStreamWriter(out, "UTF-8")));
	    
		} catch (UnsupportedEncodingException | TransformerException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}