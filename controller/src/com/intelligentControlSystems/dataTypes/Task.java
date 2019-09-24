package com.intelligentControlSystems.dataTypes;

import java.util.Calendar;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

import com.intelligentControlSystems.Controller;
import com.intelligentControlSystems.helperFunctions.Logger;

@XmlRootElement
public class Task{
	int ID;
	int zoneID = 999;
	String zoneDescription = "";
	int status = 999;
	String statusText = "";
	Boolean highPriority = false;
	int runTime = 0;
	Calendar dateStarted = defaultCalendar();
	Calendar dateToEnd = defaultCalendar();
	Calendar forcedEndDate = defaultCalendar();
	
	@XmlAttribute
	public void setID(int _ID){
		if (_ID < 999999){
			ID = _ID;
		} else {
			Logger.logEvent(Codes.LOGLEVEL_WARNING, "TaskDef.setID", "Invalid task id :" + _ID + ". ID must be 0-9999999");
		}
	}
	public int getID(){
		return ID;
	}
	
	@XmlElement (name="Status")
	public void setStatus(int _status){
		status = _status;
		statusText = Codes.getTextByID(_status);
	}
	public int getStatus(){
		return status;
	}
	
	@XmlElement (name="StatusText")
	public void setStatusText(String _statusText){
		statusText = _statusText;
	}
	public String getStatusText(){
		return statusText;
	}
	
	@XmlElement (name="ZoneID")
	public void setZoneID(int _zoneID){
		zoneID = _zoneID;
		zoneDescription = Controller.zoneList.getZoneByID(_zoneID).description;
	}
	
	public int getZoneID(){
		return zoneID;
	}

	@XmlElement (name="zoneDescription")
	public void setZoneDescription(String _zoneDescription){
		zoneDescription = _zoneDescription;
	}
	public String getZoneDescription(){
		return zoneDescription;
	}
	
	@XmlElement (name="HighPriority")
	public void setHighPriority(Boolean _highPriority){
		highPriority = _highPriority;
	}
	public Boolean getHighPriority(){
		return highPriority;
	}

	@XmlElement (name="RunTime")
	public void setRunTime(int _runTime){
		runTime = _runTime;
	}
	public int getRunTime(){
		return runTime;
	}
	
	@XmlElement (name="StartDate")
	public void setDateStarted(Calendar _dateStarted){
		dateStarted = _dateStarted;
	}
	public Calendar getDateStarted(){
		return dateStarted;
	}
	
	@XmlElement (name="DateToEnd")
	public void setDateToEnd(Calendar _dateToEnd){
		dateToEnd = _dateToEnd;
	}
	public Calendar getDateToEnd(){
		return dateToEnd;
	}
	
	@XmlElement (name="ForcedEndDate")
	public void setForcedEndDate(Calendar _forcedEndDate){
		forcedEndDate = _forcedEndDate;
	}
	public Calendar getForcedEndDate(){
		return forcedEndDate;
	}
	
	private Calendar defaultCalendar(){
		Calendar tempCal = Calendar.getInstance();
		tempCal.setTimeInMillis(0);
		return tempCal;
	}
}
