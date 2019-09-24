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
public class ScheduleList{
	private ArrayList<Schedule> scheduleArray;
	private String fileName = "";
	
	
	@XmlElement (name="Schedule")
	public synchronized void setList(ArrayList<Schedule> _scheduleArray){
		scheduleArray = _scheduleArray;
		writeToDisk();
	}
	
	public synchronized ArrayList<Schedule> getList(){
		return scheduleArray;
	}
	
	public synchronized void initialize(String _fileName){
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "ScheduleList.Init", "Initializing Schedule List");
		// SafeGaurd to prevent initializing twice
		if (fileName.isEmpty()){
			try {
				File file = new File(_fileName);
				if (file.canRead()){
					Logger.logEvent(Codes.LOGLEVEL_FINEST, "ScheduleList.Init", "Schedule file found, reading file:" + _fileName);
					JAXBContext jaxbContext;
					jaxbContext = JAXBContext.newInstance(ScheduleList.class);
					Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
					ScheduleList tempList = (ScheduleList) unmarshaller.unmarshal(file);
					scheduleArray = tempList.getList();
				} else {
					Logger.logEvent(Codes.LOGLEVEL_FINEST, "ScheduleList.Init", _fileName + ": not found");
				}
				if (scheduleArray == null){
					scheduleArray = new ArrayList<Schedule>();
				}
			} catch (JAXBException e) {
				e.printStackTrace();
			}
			fileName = _fileName;
		}
	}

	public synchronized Schedule getScheduleByIndex(int _index){
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "ScheduleList.Get", "Getting schedule, index=" + _index);
		return scheduleArray.get(_index);
	}
	
	public synchronized Schedule getScheduleByID(int _ID){
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "ScheduleList.Get", "Getting schedule, ID=" + _ID);
		Schedule sched = new Schedule();
		for (int i=0; i < scheduleArray.size(); i++){
			sched = scheduleArray.get(i);
			if (sched.getID() == _ID){
				return sched;
			}
		}
		Logger.logEvent(Codes.LOGLEVEL_WARNING, "ScheduleList.GetScheduleByID", "ID not found. scheduleID=" + _ID);
		return null;
	}

	public synchronized void addSchedule(Schedule _sched){
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "ScheduleList.Add", "Adding schedule, ID=" + _sched.getID());
		scheduleArray.add(_sched);
		writeToDisk();
	}
	
	public synchronized void updateSchedule(int _index, Schedule _schedule){
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "ScheduleList.Update", "Updating schedule. Index=" + _index);
		scheduleArray.set(_index, _schedule);
		writeToDisk();
	}

	public synchronized void removeSchedule(int _index){
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "ScheduleList.Remove", "Removing schedule. Index=" + _index);
		scheduleArray.remove(_index);
		writeToDisk();
	}

	private void writeToDisk(){ 
		// If this is the result of the initialize, filename will not be set, so skip it....
		if (!fileName.isEmpty()){
			Logger.logEvent(Codes.LOGLEVEL_FINEST, "ScheduleList.Writing", "Saving to file:" + fileName);
			try {
				File file = new File(fileName);
				JAXBContext JaxbContext;
				JaxbContext = JAXBContext.newInstance(ScheduleList.class);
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
