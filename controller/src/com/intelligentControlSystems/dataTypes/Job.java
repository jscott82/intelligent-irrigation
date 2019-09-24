package com.intelligentControlSystems.dataTypes;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

import com.intelligentControlSystems.helperFunctions.Logger;

@XmlRootElement
public class Job {
	int ID;
	String description = "Default Job Definition";
	int jobType = 9999;
	int runTime = 0; //Seconds
	double weeklyInches = 0; 
	double lastPrediction = 0;
	int zoneID = 0;
	boolean highPriority = false;
	
	@XmlAttribute
	public void setID(int _ID){
		if (_ID < 999999){
			ID = _ID;
		} else {
			Logger.logEvent(Codes.LOGLEVEL_WARNING, "jobDef.setID", "Invalide job id :" + _ID + ". ID must be 0-9999999");
		}
	}
	public int getID(){
		return ID;
	}
	
	@XmlElement (name="Description")
	public void setDescription(String _description){
		description = _description;
	}
	public String getDescription(){
		return description;
	}

	@XmlElement (name="LastPrediction")
	public void setLastPrediction(double _lp){
		lastPrediction = _lp;
	}
	public double getLastPrediction(){
		return lastPrediction;
	}
	
	@XmlElement (name="WeeklyInches")
	public void setWeeklyInches(double _in){
		weeklyInches = _in;
	}
	public double getWeeklyInches(){
		return weeklyInches;
	}

	@XmlElement (name="JobType")
	public void setJobType(int _jobType){
		jobType = _jobType;
	}
	public int getJobType(){
		return jobType;
	}
	
	@XmlElement (name="RunTime")
	public void setRunTime(int _runTime){
		runTime = _runTime;
	}
	public int getRunTime(){
		return runTime;
	}
	
	@XmlElement (name="ZoneID")
	public void setZoneID(int _zoneID){
		zoneID = _zoneID;
	}
	public int getZoneID(){
		return zoneID;
	}
	
	@XmlElement (name="HighPriority")
	public void setHighPriority(boolean _highPriority){
		highPriority = _highPriority;
	}
	public boolean getHighPriority(){
		return highPriority;
	}
}

