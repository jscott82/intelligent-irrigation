package com.intelligentControlSystems.dataTypes;

import java.util.Calendar;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

import com.intelligentControlSystems.helperFunctions.Logger;

@XmlRootElement
public class Schedule {
	int ID;
	Boolean enabled = false;
	String description = "Default Schedule";
	String startTime = "00:00";
	String forcedEndTime = "00:00";
	String allowedDays = "_______";
	Calendar lastRunDate = defaultCalendar();
	int jobID[] = {999};
	
	@XmlAttribute
	public void setID(int _ID){
		if (_ID < 999999){
			ID = _ID;
		} else {
			Logger.logEvent(Codes.LOGLEVEL_WARNING, "ScheduleDef.setID", "Invalide Schedule id :" + _ID + ". ID must be 0-9999999");
		}
	}
	public int getID(){
		return ID;
	}
	
	@XmlElement (name="Enabled")
	public void setEnabled(Boolean _enabled){
		enabled = _enabled;
	}
	public Boolean getEnabled(){
		return enabled;
	}
	 
	@XmlElement (name="Description")
	public void setDescription(String _description){
		description = _description;
	}
	public String getDescription(){
		return description;
	}
	
	@XmlElement (name="StartTime")
	public void setStartTime(String _startTime){
		startTime = _startTime;
	}
	public String getStartTime(){
		return startTime;
	}

	@XmlElement (name="ForcedEndTime")
	public void setForcedEndTime(String _forcedEndTime){
		forcedEndTime = _forcedEndTime;
	}
	public String getForcedEndTime(){
		return forcedEndTime;
	}

	@XmlElement (name="AllowedDays")
	public void setAllowedDays(String _allowedDays){
		allowedDays = _allowedDays;
	}
	public String getAllowedDays(){
		return allowedDays;
	}

	@XmlElement (name="Job")
	public void setJobList(int _jobID[]){
		jobID = _jobID;
	}
	public int[] getJobList(){
		return jobID;
	}
	
	@XmlElement (name="LastRunDate")
	public void setLastRunDate(Calendar _lastRunDate){
		lastRunDate = _lastRunDate;
	}
	public Calendar getLastRunDate(){
		return lastRunDate;
	}

	private Calendar defaultCalendar(){
		Calendar tempCal = Calendar.getInstance();
		tempCal.setTimeInMillis(0);
		return tempCal;
	}
}
