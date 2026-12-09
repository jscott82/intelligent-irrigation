
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlElement;

@XmlRootElement
public class WeatherList{
	private ArrayList<Weather>forecastArray;
	private String fileName = "";
	private Calendar lastUpdate = defaultCalendar();
	
	
	@XmlElement (name="Forecast")
	public synchronized void setList(ArrayList<Weather> _fa){
		forecastArray = _fa;
		//writeToDisk();
	}

	public ArrayList<Weather> getList(){
		return forecastArray;
	}

	public synchronized void initialize(String _fileName){
		logEvent(1, "WeatherList.Init", "Initializing Forecast List");
		// SafeGaurd to prevent initializing twice
		if (fileName.isEmpty()){
			try {
				File file = new File(_fileName);
				// Check if the file is empty bytes... Not sure why this is happening but seeing it be 0 bytes.
				if (file.length() < 10){
					logEvent(1, "WeatherList.Init", _fileName + ", exists, but is empty.  Deleting the file");
					file.delete();
				}
				if (file.canRead()){
					logEvent(1, "WeatherList.Init", _fileName + ", found, reading file");
					JAXBContext jaxbContext;
					jaxbContext = JAXBContext.newInstance(WeatherList.class);
					Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
					WeatherList tempList = (WeatherList) unmarshaller.unmarshal(file);
					forecastArray = tempList.getList();
				} else {
					logEvent(1, "WeatherList.Init", _fileName + ", not found");
				}
				if (forecastArray == null){
					forecastArray = new ArrayList<Weather>();
				}
			} catch (JAXBException e) {
				e.printStackTrace();
			}
			fileName = _fileName;
		}
	}

	public synchronized Weather getForecastByIndex (int _index){
		//logEvent(1, "WeatherList.getForecastByIndex", "Getting forecast, Index=" + _index);
		return forecastArray.get(_index);
	}
	
	public synchronized int getIndexForDate (Calendar _fd){
		//logEvent(1, "WeatherList.GetIndexForDate", "Getting Index for Time:" + _fd.getTime());
		_fd.set(Calendar.MINUTE, 0);
		_fd.set(Calendar.SECOND, 0);
		_fd.set(Calendar.MILLISECOND,0);
		Weather forecast = new Weather();
		for (int i=0; i < forecastArray.size(); i++){
			forecast = forecastArray.get(i);
			//System.out.println(_fd);
			if (forecast.getDateHour().compareTo(_fd)==0){
				return i;
			}
		}
		//logEvent(1, "WeatherList.GetIndexForDate", "Date not found:" + _fd.getTime());
		return 999999;
	}
	
	public synchronized boolean createForecast(Calendar _forecastDate){
		//logEvent(1, "WeatherList.createForecast", "Creating an empty forecast.");
		Calendar fd = (Calendar) _forecastDate.clone();
		fd.set(Calendar.MINUTE, 0);
		fd.set(Calendar.SECOND, 0);
		fd.set(Calendar.MILLISECOND,0);
		Weather newForecast = new Weather();
		newForecast.setDateHour(fd);
	
		forecastArray.add(newForecast);
		return true;
	}
	
	public synchronized void updateForecast(int _index, Weather _forecast){
		//logEvent(1, "WeatherList.Update", "Updating forecast. Index=" + _index);
		_forecast.setUpdateDate(Calendar.getInstance());
		lastUpdate = Calendar.getInstance();
		//writeToDisk();
	}

	public synchronized void removeEntry(int _index){
		logEvent(1, "WeatherList.RemoveForecast", "Remove forecast. Index=" + _index);
		forecastArray.remove(_index);
		//writeToDisk();
	}

	public synchronized Calendar getLastUpdate(){
		return lastUpdate;
	}
	
	public synchronized void writeToDisk(){ 
		// Write to disk, If this is the result of the initialize, filename will not be set, so skip it....
		if (!fileName.isEmpty()){
			logEvent(1, "WeatherList.Set", "Saving to file:" + fileName);
			try {
				File file = new File(fileName);
				JAXBContext JaxbContext;
				JaxbContext = JAXBContext.newInstance(WeatherList.class);
				Marshaller marshaller = JaxbContext.createMarshaller();
				marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
				marshaller.marshal(this, file);
				//	marshaller.marshal(this, System.out);
			} catch (JAXBException e) {
				e.printStackTrace();
			}
		}
	}
	
	private Calendar defaultCalendar(){
		Calendar tempCal = Calendar.getInstance();
		tempCal.setTimeInMillis(0);
		return tempCal;
	}
	private static void logEvent (int severityString, String _module, String _message) {
		SimpleDateFormat DEFAULT_DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		System.out.println(DEFAULT_DATE_FORMAT.format(Calendar.getInstance().getTime()) + " | " + severityString + " | " + _module + " | " + _message);
	}
}
