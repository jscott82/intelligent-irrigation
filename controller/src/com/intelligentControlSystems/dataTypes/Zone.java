package com.intelligentControlSystems.dataTypes;

import java.util.Calendar;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

import com.intelligentControlSystems.helperFunctions.Logger;

@XmlRootElement
public class Zone {
	int zoneID;
	String description = "Default Zone Description";
	boolean enabled = false;
	int gpioNum = 999;
	double deliveryRate = 0; //Inches per hour
	int maxTime = 0;
	int soakTime = 0;
	int fillTime = 0;
	int sensorID = 999;
	int windSpeedLimit = 0 ;
	int tempLimit = 212;
	int flowRate = 0;
	int valveCurrent = 0;
	Calendar lastActionDate = defaultCalendar();
	int lastRunAmount = 0;
	boolean lastAction = false;
	
	@XmlAttribute
	public void setID(int _zoneID){
		if (_zoneID < 999999){
			zoneID = _zoneID;
		} else {
			Logger.logEvent(Codes.LOGLEVEL_WARNING, "zoneDef.setID", "Invalid zone id :" + _zoneID + ". Zone ID must be 0-9999999");
		}
	}
	public int getID(){
		return zoneID;
	}
		
	@XmlElement (name="Description")
	public void setDescription(String _description){
		description = _description;
	}
	public String getDescription(){
		return description;
	}
	
	@XmlElement (name="Enabled")
	public void setEnabled(Boolean _enabled){
		enabled = _enabled;
	}
	public Boolean getEnabled(){
		return enabled;
	}
	
	@XmlElement (name="GPIONumber")
	public void setGpioNum(int _gpioNum){
		gpioNum = _gpioNum;
	}
	public int getGpioNum(){
		return gpioNum;
	}
	
	@XmlElement (name="DeliveryRate")
	public double getDeliveryRate() {
		return deliveryRate;
	}
	public void setDeliveryRate(double deliveryRate) {
		this.deliveryRate = deliveryRate;
	}
	
	@XmlElement (name="MaxTime")
	public void setMaxTime(int _maxTime){
		maxTime = _maxTime;
	}
	public int getMaxTime(){
		return maxTime;
	}
	
	@XmlElement (name="FillTime")
	public void setFillTime(int _fillTime){
		fillTime = _fillTime;
	}
	public int getFillTime(){
		return fillTime;
	}
	
	@XmlElement (name="SoakTime")
	public void setSoakTime(int _soakTime){
		soakTime = _soakTime;
	}
	public int getSoakTime(){
		return soakTime;
	}
	
	@XmlElement (name="SensorID")
	public void setSensorID(int _sensorID){
		sensorID = _sensorID;
	}
	public int getSensorID(){
		return sensorID;
	}
	
	@XmlElement (name="WindSpeedLimit")
	public void setWindSpeedLimit(int _windSpeedLimit){
		windSpeedLimit = _windSpeedLimit;
	}
	public int getWindSpeedLimit(){
		return windSpeedLimit;
	}
	
	@XmlElement (name="TemperatureLimit")
	public void setTempLimit(int _tempLimit){
		tempLimit = _tempLimit;
	}
	public int getTempLimit(){
		return tempLimit;
	}
	
	@XmlElement (name="FlowRate")
	public void setFlowRate(int _flowRate){
		flowRate = _flowRate;
	}
	public int getFlowRate(){
		return flowRate;
	}
	
	@XmlElement (name="ValveCurrent")
	public void setValveCurrent(int _valveCurrent){
		valveCurrent = _valveCurrent;
	}
	public int getValveCurrent(){
		return valveCurrent;
	}
	
	@XmlElement (name="LastActionDate")
	public void setLastActionDate(Calendar _lastActionDate){
		lastActionDate = _lastActionDate;
	}
	public Calendar getLastActionDate(){
		return lastActionDate;
	}

	@XmlElement (name="LastRunAmount")
	public void setLastRunAmount(int _lastRunAmount){
		lastRunAmount = _lastRunAmount;
	}
	public int getLastRunAmount(){
		return lastRunAmount;
	}
	
	@XmlElement (name="LastAction")
	public void setLastAction(boolean _lastAction){
		lastAction = _lastAction;
	}
	public boolean getLastAction(){
		return lastAction;
	}
	
	private Calendar defaultCalendar(){
		Calendar tempCal = Calendar.getInstance();
		tempCal.setTimeInMillis(0);
		return tempCal;
	}
	


}
