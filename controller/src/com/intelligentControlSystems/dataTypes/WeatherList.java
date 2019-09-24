package com.intelligentControlSystems.dataTypes;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import javax.xml.bind.annotation.XmlRootElement;

import com.intelligentControlSystems.helperFunctions.Logger;

import javax.xml.bind.annotation.XmlElement;

@XmlRootElement
public class WeatherList{
	private ArrayList<Weather>forecastArray;
	private String fileName = "";
	
	@XmlElement (name="Forecast")
	public synchronized void setList(ArrayList<Weather> _fa){
		forecastArray = _fa;
		//writeToDisk();
	}

	public ArrayList<Weather> getList(){
		return forecastArray;
	}

	public synchronized void initialize(String _fileName){
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "WeatherList.Init", "Initializing Forecast List");
		// SafeGaurd to prevent initializing twice
		if (fileName.isEmpty()){
			try {
				File file = new File(_fileName);
				// Check if the file is empty bytes... Not sure why this is happening but seeing it be 0 bytes.
				if (file.length() < 10){
					Logger.logEvent(Codes.LOGLEVEL_SEVERE, "WeatherList.Init", _fileName + ", exists, but is empty.  Deleting the file");
					file.delete();
				}
				if (file.canRead()){
					Logger.logEvent(Codes.LOGLEVEL_CONFIG, "WeatherList.Init", _fileName + ", found, reading file");
					JAXBContext jaxbContext;
					jaxbContext = JAXBContext.newInstance(WeatherList.class);
					Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
					WeatherList tempList = (WeatherList) unmarshaller.unmarshal(file);
					forecastArray = tempList.getList();
				} else {
					Logger.logEvent(Codes.LOGLEVEL_WARNING, "WeatherList.Init", _fileName + ", not found");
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
	
	public synchronized void clear(){
		forecastArray.clear();
	}
	
	public synchronized Weather getForecastByIndex (int _index){
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "WeatherList.GetByIndex", "Getting forecast, Index=" + _index);
		return forecastArray.get(_index);
	}
	
	public double getPrecipForDateRange (Calendar _startDate, Calendar _endDate){
		double amount = 0;
		for (Weather forecast : forecastArray){
			if (forecast.getDateHour().after(_startDate) && forecast.getDateHour().before(_endDate)){
				if (forecast.getPrecipitationQTY()>0){
					amount = amount + forecast.getPrecipitationQTY();
				}
			}
		}
		return amount;
	}
	
	public synchronized int getIndexForDate (Calendar _fd){
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "WeatherList.GetIndexForDate", "Getting Index for ID=" + _fd.getTime());
		Weather forecast = new Weather();
		for (int i=0; i < forecastArray.size(); i++){
			forecast = forecastArray.get(i);
			//System.out.println(_fd);
			if (forecast.getDateHour().compareTo(_fd)==0){
				return i;
			}
		}
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "WeatherList.GetIndexForDate", "Date not found:" + _fd.getTime());
		return -99;
	}
	
	public synchronized void appendForecast(Weather _forecast){
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "WeatherList.Create", "Adding a forecast.");
		forecastArray.add(_forecast);
		//writeToDisk();
	}
	
	public synchronized void updateForecast(int _index, Weather _forecast){
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "WeatherList.Update", "Updating forecast. Index=" + _index);
		_forecast.setUpdateDate(Calendar.getInstance());
		forecastArray.set(_index, _forecast);
		//writeToDisk();
	}

	public void writeToDisk(){ 
		// Write to disk, If this is the result of the initialize, filename will not be set, so skip it....
		if (!fileName.isEmpty()){
			Logger.logEvent(Codes.LOGLEVEL_FINEST, "WeatherList.Set", "Saving to file:" + fileName);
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
}
