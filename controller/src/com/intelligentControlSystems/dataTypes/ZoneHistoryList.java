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
public class ZoneHistoryList{
	private ArrayList<ZoneHistory> zoneHistoryArray;
	private String fileName = "";
	
	@XmlElement 
	public synchronized void initialize(String _fileName){
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "ZoneHistoryList.Init", "Initializing ZoneHistory List");
		// SafeGaurd to prevent initializing twice
		if (fileName.isEmpty()){
			try {
				File file = new File(_fileName);
				if (file.canRead()){
					Logger.logEvent(Codes.LOGLEVEL_FINEST, "ZoneHistoryList.Init", _fileName + ": found, reading file");
					JAXBContext jaxbContext;
					jaxbContext = JAXBContext.newInstance(ZoneHistoryList.class);
					Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
					ZoneHistoryList tempList = (ZoneHistoryList) unmarshaller.unmarshal(file);
					zoneHistoryArray = tempList.zoneHistoryArray;
				} else {
					Logger.logEvent(Codes.LOGLEVEL_FINEST, "UsageList.Init", _fileName + ": not found");
				}
				if (zoneHistoryArray == null){
					zoneHistoryArray = new ArrayList<ZoneHistory>();
				}
			} catch (JAXBException e) {
				e.printStackTrace();
			}
			fileName = _fileName;
		}
	}
	
	public double getAmoutForDateRange (int _zoneID, Calendar _startDate, Calendar _endDate){
		double amount = 0;
		for (ZoneHistory zoneHistory : zoneHistoryArray){
			if (zoneHistory.getDate().after(_startDate) && zoneHistory.getDate().before(_endDate) && zoneHistory.getZoneID() == _zoneID){
				if (zoneHistory.getAmt() > 0){
					amount = amount + zoneHistory.getAmt();
				}
			}
		}
		return amount;
	}
	
	public int getRuntimeForDateRange (int _zoneID, Calendar _startDate, Calendar _endDate){
		int runTime = 0;
		for (ZoneHistory zoneHistory : zoneHistoryArray){
			if (zoneHistory.getDate().after(_startDate) && zoneHistory.getDate().before(_endDate) && zoneHistory.getZoneID() == _zoneID){
				if (zoneHistory.getRunTime()>0){
					runTime = runTime + zoneHistory.getRunTime();
				}
			}
		}
		return runTime;
	}

	public synchronized void addEvent(ZoneHistory _zoneHistory){
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "ZoneHistoryList.addEvent", "Event added to zone history." );
		zoneHistoryArray.add(_zoneHistory);
		writeToDisk();
	}
	
	private void writeToDisk(){ 
		// If this is the result of the initialize, filename will not be set, so skip it....
		if (!fileName.isEmpty()){
			Logger.logEvent(Codes.LOGLEVEL_FINEST, "ZoneHistoryList.writing", "Saving to file:" + fileName);
			try {
				File file = new File(fileName);
				JAXBContext JaxbContext;
				JaxbContext = JAXBContext.newInstance(ZoneHistoryList.class);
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
