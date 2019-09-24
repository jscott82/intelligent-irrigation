package com.intelligentControlSystems.dataTypes;
import java.util.Calendar;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlRootElement;

import com.intelligentControlSystems.Controller;

@XmlRootElement
public class ZoneHistory{
	Calendar date = (Calendar) Controller.currentDate.clone();
	int ZoneID = -99;
	int runTime = -99;
	double amount = -99;
	
	@XmlAttribute
	public Calendar getDate() {
		return date;
	}
	public void setDate(Calendar date) {
		this.date = date;
	}
	public int getZoneID() {
		return ZoneID;
	}
	public void setZoneID(int zoneID) {
		ZoneID = zoneID;
	}
	public int getRunTime() {
		return runTime;
	}
	public void setRunTime(int runTime) {
		this.runTime = runTime;
	}
	public double getAmt() {
		return amount;
	}
	public void setAmt(double _amount) {
		this.amount = _amount;
	}
}
