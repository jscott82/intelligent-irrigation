import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlElement;

@XmlRootElement
public class ForecastList{
	private ArrayList<ForecastDef>forecastArray;
	private String fileName = "";
	
	
	@XmlElement (name="Forecast")
	public synchronized void setList(ArrayList<ForecastDef> _fa){
		forecastArray = _fa;
		writeToDisk();
	}

	public ArrayList<ForecastDef> getList(){
		return forecastArray;
	}

	public synchronized void initialize(String _fileName){
		//TODO Logger.logEvent(Codes.LOGLEVEL_INFO, "ForecastList.Init", "Initializing Forecast List");
		// SafeGaurd to prevent initializing twice
		if (fileName.isEmpty()){
			try {
				File file = new File(_fileName);
				if (file.canRead()){
					//TODOLogger.logEvent(Codes.LOGLEVEL_FINE, "ForecastList.Init", _fileName + ", found, reading file");
					JAXBContext jaxbContext;
					jaxbContext = JAXBContext.newInstance(ForecastList.class);
					Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
					ForecastList tempList = (ForecastList) unmarshaller.unmarshal(file);
					forecastArray = tempList.getList();
				} else {
					//TODOLogger.logEvent(Codes.LOGLEVEL_WARNING, "ForecastList.Init", _fileName + ", not found");
				}
				if (forecastArray == null){
					forecastArray = new ArrayList<ForecastDef>();
				}
			} catch (JAXBException e) {
				e.printStackTrace();
			}
			fileName = _fileName;
		}
	}

	public synchronized ForecastDef getForecastByIndex (int _index){
		//TODO Logger.logEvent(Codes.LOGLEVEL_FINEST, "ForecastList.GetByIndex", "Getting forecast, Index=" + _index);
		return forecastArray.get(_index);
	}
	
	public synchronized int getIndexForDate (Calendar _fd){
		//TODO Logger.logEvent(Codes.LOGLEVEL_FINEST, "ForecastList.GetIndexForDate", "Getting Index for ID=" + _fd);
		_fd.set(Calendar.MINUTE, 0);
		_fd.set(Calendar.SECOND, 0);
		_fd.set(Calendar.MILLISECOND,0);
		ForecastDef forecast = new ForecastDef();
		for (int i=0; i < forecastArray.size(); i++){
			forecast = forecastArray.get(i);
			//System.out.println(_fd);
			if (forecast.getDateHour().compareTo(_fd)==0){
				return i;
			}
		}
		//TODO Logger.logEvent(Codes.LOGLEVEL_WARNING, "ForecastList.GetIndexForDate", "Date not found:" + _fd);
		return 999999;
	}
	
	public synchronized boolean createForecast(Calendar _forecastDate){
		//TODO Logger.logEvent(Codes.LOGLEVEL_FINEST, "ForecastList.Create", "Creating an empty forecast.");
		Calendar fd = (Calendar) _forecastDate.clone();
		fd.set(Calendar.MINUTE, 0);
		fd.set(Calendar.SECOND, 0);
		fd.set(Calendar.MILLISECOND,0);
		ForecastDef newForecast = new ForecastDef();
		newForecast.setDateHour(fd);
		forecastArray.add(newForecast);
		writeToDisk();
		return true;
	}
	
	public synchronized void updateForecast(int _index, ForecastDef _forecast){
		//TODO Logger.logEvent(Codes.LOGLEVEL_FINEST, "ForecastList.Update", "Updating forecast. Index=" + _index);
		_forecast.setUpdateDate(Calendar.getInstance());
		writeToDisk();
	}

	public synchronized void removeZone(int _index){
		//TODO Logger.logEvent(Codes.LOGLEVEL_FINEST, "ForecastList.Remove", "Remove forecast. Index=" + _index);
		forecastArray.remove(_index);
		writeToDisk();
	}

	private void writeToDisk(){ 
		// Write to disk, If this is the result of the initialize, filename will not be set, so skip it....
		if (!fileName.isEmpty()){
			//TODO Logger.logEvent(Codes.LOGLEVEL_FINEST, "ForecastList.Set", "Saving to file:" + fileName);
			try {
				File file = new File(fileName);
				JAXBContext JaxbContext;
				JaxbContext = JAXBContext.newInstance(ForecastList.class);
				Marshaller marshaller = JaxbContext.createMarshaller();
				marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
				marshaller.marshal(this, file);
				//	marshaller.marshal(this, System.out);
			} catch (JAXBException e) {
				e.printStackTrace();
			}
		}
	}
}
