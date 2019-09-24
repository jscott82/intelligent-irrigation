package com.intelligentControlSystems.dataTypes;

import java.io.File;
import java.util.ArrayList;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import javax.xml.bind.annotation.XmlRootElement;

import com.intelligentControlSystems.helperFunctions.Logger;

import javax.xml.bind.annotation.XmlElement;

@XmlRootElement
public class ZoneList{
	private ArrayList<Zone> zoneArray;
	private String fileName = "";
	
	@XmlElement (name="Zone")
	public synchronized void setZoneList(ArrayList<Zone> _zoneArray){
		zoneArray = _zoneArray;
		writeToDisk();
	}
	
	public ArrayList<Zone> getZoneList(){
		return zoneArray;
	}

	public synchronized void initialize(String _fileName){
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "ZoneList.Init", "Initializing Zone List");
		// SafeGaurd to prevent initializing twice
		if (fileName.isEmpty()){
			try {
				File file = new File(_fileName);
				if (file.canRead()){
					Logger.logEvent(Codes.LOGLEVEL_FINEST, "ZoneList.Init", _fileName + ", found, reading file");
					JAXBContext jaxbContext;
					jaxbContext = JAXBContext.newInstance(ZoneList.class);
					Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
					ZoneList tempList = (ZoneList) unmarshaller.unmarshal(file);
					zoneArray = tempList.getZoneList();
				} else {
					Logger.logEvent(Codes.LOGLEVEL_WARNING, "ZoneList.Init", _fileName + ", not found");
				}
				if (zoneArray == null){
					zoneArray = new ArrayList<Zone>();
				}
			} catch (JAXBException e) {
				e.printStackTrace();
			}
			fileName = _fileName;
		}
		// Reset all all zone States
		for (Zone zone : zoneArray){
			zone.setLastAction(false);
		}
		
	}

	public synchronized Zone getZoneByIndex (int _index){
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "ZoneList.GetByIndex", "Getting zone, zoneIndex=" + _index);
		return zoneArray.get(_index);
	}
	
	public synchronized Zone getZoneByID (int _ID){
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "ZoneList.GetByID", "Getting zone, zoneID=" + _ID);
		Zone zone = new Zone();
		for (int i=0; i < zoneArray.size(); i++){
			zone = zoneArray.get(i);
			if (zone.getID() == _ID){
				return zone;
			}
		}
		Logger.logEvent(Codes.LOGLEVEL_WARNING, "ZoneList.GetByID", "ID not found. zoneID=" + _ID);
		return null;
	}
	
	public synchronized int getIndexForID (int _ID){
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "ZoneList.GetIndexForID", "Getting zoneindex for zoneID=" + _ID);
		Zone zone = new Zone();
		for (int i=0; i < zoneArray.size(); i++){
			zone = zoneArray.get(i);
			if (zone.getID() == _ID){
				return i;
			}
		}
		Logger.logEvent(Codes.LOGLEVEL_WARNING, "ZoneList.GetIndexForID", "ID not found. zoneID=" + _ID);
		return 1000000;
	}
	
	public synchronized int createZone(){
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "ZoneList.Create", "Creating an empty zone.");
		int newID = getMaxID() + 100;
		Zone newZone = new Zone();
		newZone.setID(newID);
		zoneArray.add(newZone);
		writeToDisk();
		return newID;
	}
	
	public synchronized void updateZone(int _index, Zone _zone){
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "ZoneList.Update", "Updating zone. zoneIndex=" + _index);
		zoneArray.set(_index, _zone);
		writeToDisk();
	}

	public synchronized void removeZone(int _index){
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "ZoneList.Remove", "Remove zone. zoneIndex=" + _index);
		zoneArray.remove(_index);
		writeToDisk();
	}

	private int getMaxID(){
		int maxID = 0;
		for (Zone zone : zoneArray){
			if (zone.getID() > maxID){
				maxID = zone.getID();
			}
		}
		return maxID;
	}
	private void writeToDisk(){ 
		// Write to disk, If this is the result of the initialize, filename will not be set, so skip it....
		if (!fileName.isEmpty()){
			Logger.logEvent(Codes.LOGLEVEL_FINEST, "ZoneList.Set", "Saving to file:" + fileName);
			try {
				File file = new File(fileName);
				JAXBContext JaxbContext;
				JaxbContext = JAXBContext.newInstance(ZoneList.class);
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
