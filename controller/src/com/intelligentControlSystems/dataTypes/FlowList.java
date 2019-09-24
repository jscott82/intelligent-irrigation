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
public class FlowList{
	private ArrayList<Flow> usageArray;
	private String fileName = "";
	
	
	@XmlElement (name="Usage")
	public synchronized void setList(ArrayList<Flow> _useArray){
		usageArray = _useArray;
		writeToDisk();
	}
		
	public synchronized ArrayList<Flow> getList(){
		return usageArray;
	}

	public synchronized void initialize(String _fileName){
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "UsageList.Init", "Initializing Usage List");
		// SafeGaurd to prevent initializing twice
		if (fileName.isEmpty()){
			try {
				File file = new File(_fileName);
				if (file.canRead()){
					Logger.logEvent(Codes.LOGLEVEL_FINEST, "UsageList.Init", _fileName + ": found, reading file");
					JAXBContext jaxbContext;
					jaxbContext = JAXBContext.newInstance(FlowList.class);
					Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
					FlowList tempList = (FlowList) unmarshaller.unmarshal(file);
					usageArray = tempList.getList();
				} else {
					Logger.logEvent(Codes.LOGLEVEL_FINEST, "UsageList.Init", _fileName + ": not found");
				}
				if (usageArray == null){
					usageArray = new ArrayList<Flow>();
				}
			} catch (JAXBException e) {
				e.printStackTrace();
			}
			fileName = _fileName;
		}
	}

	public synchronized int getGalUsedForDate (Calendar _calendar){
		String _date = Codes.DAYONLY_DATE_FORMAT.format(_calendar.getTime());
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "UsageList.GetUsageForDate", "Getting usage for:" + _date);
		Flow usage = new Flow();
		for (int i=0; i < usageArray.size(); i++){
			usage = usageArray.get(i);
			if (usage.getDate().equals(_date)){
				return usage.getgalUsed();
			}
		}
		Logger.logEvent(Codes.LOGLEVEL_WARNING, "UsageList.GetByDate", "Date not found. taskID=" + _date);
		return 0;
	}
	
	public synchronized void addUsage(int _galUsed, String _date){
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "UsageList.addUsage", "Usage added.  Gal=" + _galUsed);
		Flow usage  = new Flow();
		usage.setgalUsed(_galUsed);
		usage.setDate(_date);
		usageArray.add(usage);
		writeToDisk();

	}
	
	private void writeToDisk(){ 
		// If this is the result of the initialize, filename will not be set, so skip it....
		if (!fileName.isEmpty()){
			Logger.logEvent(Codes.LOGLEVEL_FINEST, "UsageList.writing", "Saving to file:" + fileName);
			try {
				File file = new File(fileName);
				JAXBContext JaxbContext;
				JaxbContext = JAXBContext.newInstance(FlowList.class);
				Marshaller marshaller = JaxbContext.createMarshaller();
				marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
				marshaller.marshal(this, file);
				//marshaller.marshal(this, System.out);
			} catch (JAXBException e) {
				e.printStackTrace();
			}
		}
	}
}
