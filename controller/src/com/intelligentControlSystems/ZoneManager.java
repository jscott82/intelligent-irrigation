package com.intelligentControlSystems;

import java.util.Calendar;
import java.util.Properties;

import com.intelligentControlSystems.dataTypes.Codes;
import com.intelligentControlSystems.dataTypes.Measurements;
import com.intelligentControlSystems.dataTypes.WeatherList;
import com.intelligentControlSystems.dataTypes.Zone;
import com.intelligentControlSystems.dataTypes.ZoneHistory;
import com.intelligentControlSystems.dataTypes.ZoneList;
import com.intelligentControlSystems.helperFunctions.LCD;
import com.intelligentControlSystems.helperFunctions.Logger;

public class ZoneManager {
	private final static Properties systemProperties = Controller.systemProperties;

	private static final Boolean csEnabled = Boolean.valueOf(systemProperties.getProperty("cs.enabled").trim());
	private static final double csFloorMv = Double.valueOf(systemProperties.getProperty("cs.floorMv").trim());
	private static final double csGain = Double.valueOf(systemProperties.getProperty("cs.gain").trim());
	private static final int currentAbsoluteLimit = Integer.valueOf(systemProperties.getProperty("currentLimit").trim());
	//private static final double currentTolerance = Double.valueOf(systemProperties.getProperty("currentTolerance").trim())/ 100;

	private static final int flowLimit = Integer.valueOf(systemProperties.getProperty("flowLimit").trim());
	private static final double flowTolerance = Double.valueOf(systemProperties.getProperty("flowTolerance").trim())/ 100;
	private static final double kFactor = Double.valueOf(systemProperties.getProperty("fs.kFactor").trim());
	private static final Boolean fsEnabled = Boolean.valueOf(systemProperties.getProperty("fs.enabled").trim());
	
	private static ZoneList _zoneList = Controller.zoneList;
	
	private static final Boolean wxEnabled = Boolean.valueOf(systemProperties.getProperty("wx.enableForecast").trim());
	private static WeatherList _weatherDetail = Controller.weatherDetail;

	private static int activeCount = 0;
	public static int currentCalculated = 0;
	public static int flowCalculated = 0;
	private static Measurements _measurements = Controller.measurements;
	
	private static Boolean jniPending  = false;
	private static int pulseWidth = 0;
	
	public static int startZone(int _zoneID) {
		Zone zone = _zoneList.getZoneByID(_zoneID);
		if (zone == null){
			Logger.logEvent(Codes.LOGLEVEL_WARNING, "ZoneManager.StartZone", "Zone not found zoneID=" + _zoneID + ".");
			return Codes.ZONE_INVALID_ZONEID ;
		}

		// Check that zone is enabled
		if (!zone.getEnabled()){
			Logger.logEvent(Codes.LOGLEVEL_WARNING, "ZoneManager.Enabled", "Zone is disabled zoneID=" + _zoneID + ".");
			return Codes.ZONE_NOT_ENABLED;
		}

		// Check if the zone is already running
		if (zone.getLastAction() == true){
			Logger.logEvent(Codes.LOGLEVEL_FINER, "ZoneManager.CheckAlreadyRunning", "Zone:" + _zoneID + " is already running.");
			return Codes.ZONE_ALREADY_RUNNING;
		}
		
		// Check that we have enough current capacity
		int requiredCurrent = zone.getValveCurrent();
		if (requiredCurrent + _measurements.getCurrent() > currentAbsoluteLimit){
			Logger.logEvent(Codes.LOGLEVEL_FINE, "ZoneManager.CheckCurrent", "Not enough current availble to start zone. zoneID=" + _zoneID + " currentRequired=" + requiredCurrent + "ma, currentAvailible:" +  (currentAbsoluteLimit - _measurements.getCurrent()) + "ma. Skipping zone.");
			return Codes.ZONE_INSUFFICIENT_CURRENT_CAPACITY;
		}

		// Check that we have enough flow capacity
		int flowRequired = zone.getFlowRate();
		//if (flowRequired + _measurements.getFlow() > flowLimit){
		//if (flowRequired > 0 &&  _measurements.getFlow() > 0){ // Origonal design, check for actuals
		if (flowRequired > 0 &&  flowCalculated > 0){	
			//Logger.logEvent(Codes.LOGLEVEL_FINE, "ZoneManager.CheckFlow", "Not enough flow availble to start zone. zoneID=" + _zoneID + " flowRequired=" + flowRequired + "gph, flowAvailible:" +  (flowLimit - _measurements.getFlow()) + "gpm. Skipping zone.");
			Logger.logEvent(Codes.LOGLEVEL_FINE, "ZoneManager.CheckFlow", "Cannot start zone, another zone is already running. zoneID=" + _zoneID + " flowRequired=" + flowRequired + "gph, Already sensing a flow of"  +  _measurements.getFlow() + "gpm. Skipping zone.");
			return Codes.ZONE_INSUFFICIENT_FLOW_CAPACITY;
		}
	
		// Check weather parameters
		if (wxEnabled){
			// Check windspeed limit
			int weatherIndex = _weatherDetail.getIndexForDate((Calendar) Controller.currentDate.clone());
			if (weatherIndex != -99){
				int currentWindSpeed = _weatherDetail.getForecastByIndex(weatherIndex).getWindSpeed();
				if ( currentWindSpeed > zone.getWindSpeedLimit() && currentWindSpeed >-99){
					Logger.logEvent(Codes.LOGLEVEL_CONFIG, "ZoneManager.CheckWindspeed", "Windspeed too high to start zone. zoneID=" + _zoneID + " limt=" + zone.getWindSpeedLimit() + "mph, actual=" + currentWindSpeed + "knts. Skipping zone.");
					return Codes.ZONE_WINDSPEED_TOO_HIGH;
				}
		
				// 	Check temperature limit
				int currentTemperature = _weatherDetail.getForecastByIndex(weatherIndex).getTemperature();
				if (currentTemperature < zone.getTempLimit() && currentTemperature > -99){
					Logger.logEvent(Codes.LOGLEVEL_CONFIG, "ZoneManager.CheckTemp", "Temperature too low to start zone. zoneID=" + _zoneID + " limit=" + zone.getTempLimit() + "deg, actual=" + currentTemperature + "deg. Skipping zone.");
					return Codes.ZONE_TEMP_TOO_LOW;
				}
			}
		}
		//Check soaktime..  if last run was 100% of allowed time, enforce soaktime
		double soakCompleteTime = zone.getLastActionDate().getTimeInMillis();
		soakCompleteTime = soakCompleteTime + (zone.getSoakTime() * 1000 * 60);
		if (zone.getLastRunAmount() >= zone.getMaxTime() && Controller.currentDate.getTimeInMillis() < soakCompleteTime){
			Logger.logEvent(Codes.LOGLEVEL_FINE, "ZoneManager.CheckSoakTime", "Waiting for soaktime to expire. zoneID=" + _zoneID + " soakTime=" + zone.getSoakTime()+ "min, lastRun=" + Codes.DEFAULT_DATE_FORMAT.format(zone.getLastActionDate().getTime()) + ". Skipping zone.");
		}

		// update expected flow and current and Turn it on
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "ZoneManager.StartZone", "Zone=" + _zoneID + ", Starting");
		flowCalculated = flowCalculated + zone.getFlowRate();
		currentCalculated = currentCalculated + zone.getValveCurrent();
		zone.setLastAction(true);
		setPortState (zone.getGpioNum(), true);

		// Wait for pipes to fill then check system status
		Logger.logEvent(Codes.LOGLEVEL_FINER, "ZoneManager.Wait", "Waiting for pipes to fill. fillTime=" + zone.getFillTime() +"sec.");
		try {
			Thread.sleep(zone.getFillTime()  * 1000);
			int status = updateSystemStatus();
			// If this generated a critical error, turn the zone back off
			if ( status > 99){
				Logger.logEvent(Codes.LOGLEVEL_WARNING, "ZoneManager.CheckStart", "Zone failed to start sucessfully. Turning it back off.");
				setPortState (zone.getGpioNum(), false);
				flowCalculated = flowCalculated - zone.getFlowRate();
				currentCalculated = currentCalculated - zone.getValveCurrent();
				zone.setLastAction(false);
				return status;
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		// Update last run data
		zone.setLastRunAmount(0);
		zone.setLastActionDate((Calendar) Controller.currentDate.clone());
		zone.setLastAction(true);
		int zoneIndex = _zoneList.getIndexForID(_zoneID);
		_zoneList.updateZone(zoneIndex, zone);
		return Codes.ZONE_RUNNING;
	}

	public static int stopZone(int _zoneID) {
		Zone zone = _zoneList.getZoneByID(_zoneID);
		if (zone == null){
			Logger.logEvent(Codes.LOGLEVEL_WARNING, "ZoneManager.StopZone", "Zone not found zoneID=" + _zoneID + ".");
			return Codes.ZONE_INVALID_ZONEID;
		}
		
		// Check if the zone is already stopped
		if (zone.getLastAction() == false){
			Logger.logEvent(Codes.LOGLEVEL_FINER, "ZoneManager.CheckAlreadyStopped", "Zone:" + _zoneID + " is already stopped");
			return Codes.ZONE_ALREADY_STOPPED;
		}
		
		// Update last run data
		if (zone.getLastAction()){  //lastAction true=run, false=stop
			double runTime = Controller.currentDate.getTimeInMillis() - zone.getLastActionDate().getTimeInMillis();
			runTime = runTime / (1000 * 60);
			zone.setLastRunAmount((int) runTime);
			zone.setLastActionDate((Calendar) Controller.currentDate);
			zone.setLastAction(false);
			int zoneIndex = _zoneList.getIndexForID(_zoneID);
			_zoneList.updateZone(zoneIndex, zone);
			//Update ZoneHistory
			ZoneHistory zh = new ZoneHistory();
			zh.setZoneID(_zoneID);
			zh.setRunTime((int) runTime);
			zh.setDate((Calendar) Controller.currentDate);
		}

		setPortState(zone.getGpioNum(), false);
		// Check that flow has stopped
		Logger.logEvent(Codes.LOGLEVEL_FINER, "ZoneManager.Wait", "Waiting 2 sec for flow to stop.");
		try {
			Thread.sleep(2000);
			int status = updateSystemStatus();
			// If this generated a critical error, "jiggle the valve" 
			if ( status > 99){
				Logger.logEvent(Codes.LOGLEVEL_WARNING, "ZoneManager.CheckStart", "Zone failed to stop sucessfully. Turning on and off again.");
				setPortState (zone.getGpioNum(), true);
				Thread.sleep(500);
				setPortState (zone.getGpioNum(), false);
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "ZoneManager.StopZone", "Zone=" + _zoneID + ", Stopped");
		flowCalculated = flowCalculated - zone.getFlowRate();
		currentCalculated = currentCalculated - zone.getValveCurrent();
		return Codes.SUCCESS;
	}
	
	private static void setPortState (int _portNum, Boolean _state){
		if (_state){
			activeCount++;
			HardwareManager.updatePort(Integer.toString(_portNum), "1");
		} else {
			activeCount--;
			HardwareManager.updatePort(Integer.toString(_portNum), "0");
		}
		
		if (activeCount > 0){
			LCD.setWateringIndicator(true);
		} else {
			LCD.setWateringIndicator(false);
		}
	}
	
	public static int updateSystemStatus() {
		Logger.logEvent(Codes.LOGLEVEL_FINER, "ZoneManager.SystemStatus", "Checking system status.");

		// Go get actual values and update system state
		getActuals();
		
		//int currentActual = _runtimeMetrics.getCurrent();
		//int iT = (int) Math.round(currentCalculated * currentTolerance);
		//int currentLowLimit = currentCalculated - iT;
		//int currentHighLimit = currentCalculated + iT;
/*
		if (currentCalculated == 0 && currentActual > 0) {
			Logger.logEvent(Codes.LOGLEVEL_SEVERE, "ZoneManager.SystemStatus", "All zones are supposed to be 'off' but a current is being sensed, check output relay. Expected:" + currentCalculated + "ma, Measured:" + currentActual + "ma");
			return Codes.STATUS_CURRENT_ZERO_ERROR;
			// 	TODO Something is wrong
		}

		if (currentActual > currentAbsoluteLimit) {
			Logger.logEvent(Codes.LOGLEVEL_SEVERE, "ZoneManager.SystemStatus", "System Current Has Exceeded the system maximum. Configured max:" + currentAbsoluteLimit + "ma, Measured:" + currentActual + "ma.");
			return Codes.STATUS_CURRENT_MAX_EXCEEDED;
			// 	TODO Something is wrong
		}
		
		if (currentActual < currentLowLimit ) {
			Logger.logEvent(Codes.LOGLEVEL_WARNING, "ZoneManager.SystemStatus", "System current is lower than expected, possibly an open valve circuit. Expected:" + currentLowLimit + "ma, Measured:" + currentActual + "ma");
			return Codes.STATUS_CURRENT_TOO_LOW;
			// TODO Valve is not responding
		}
		
		if (currentActual > currentHighLimit) {
			Logger.logEvent(Codes.LOGLEVEL_WARNING, "ZoneManager.SystemStatus", "System current is higher than expected, possibly a shorted valve. Expected:" + currentHighLimit + "ma, Measured:" + currentActual + "ma.");
			return Codes.STATUS_CURRENT_TOO_HIGH;
			// TODO Valve is shorted
		}
*/
		// check flow rates
		int flowActual = _measurements.getFlow();
		int fT = (int) Math.round(flowCalculated * flowTolerance);
		int flowLowLimit = flowCalculated - fT ;
		int flowHighLimit = flowCalculated + fT;

		if (flowCalculated == 0 && flowActual > 0) {
			Logger.logEvent(Codes.LOGLEVEL_SEVERE, "ZoneManager.SystemStatus", "All zones are supposed to be 'off' but a flow is being sensed, this should never happen. Expected:" + flowCalculated + "gph, Measured:" + flowActual + "gph.");
			return Codes.STATUS_FLOW_ZERO_ERROR;
			// 	TODO Something is wrong
		}
		
		if (flowActual < flowLowLimit ) {
			Logger.logEvent(Codes.LOGLEVEL_WARNING, "ZoneManager.SystemStatus", "System flow is lower than expected, possibly a stuck head. Expected:" + flowCalculated + "gph, Measured:" + flowActual + "gph.");
			return Codes.STATUS_FLOW_TOO_LOW;
			// 	TODO Valve is not responding
		}
		
		if (flowActual > flowHighLimit) {
			Logger.logEvent(Codes.LOGLEVEL_WARNING, "ZoneManager.SystemStatus", "System flow is higher than expected, possibly a broken head. Expected:" + flowCalculated + "gph, Measured:" + flowActual + "gph.");
			return Codes.STATUS_FLOW_TOO_HIGH;
			// 	TODO Valve is shorted
		}
		return Codes.SUCCESS;
	}
	
	private static void getActuals(){
		double frequency = 0;
		double flowRate = 0;
		int ma = 0 ;
		
		if (fsEnabled){
			// ensure we dont call the JNI overlapping..  if we do, just return the last pulse width.
			if ( !jniPending ){
				jniPending = true;
				pulseWidth = new pruMemoryJNI().read();
				jniPending = false;
			}
			if (pulseWidth > 0){
				frequency = 1000000 / (pulseWidth * 2);
				flowRate = frequency * kFactor;
				Logger.logEvent(Codes.LOGLEVEL_FINER, "ZoneManager.SystemStatus","Flow.freq:" + frequency + " Flow.FlowRate:" + flowRate);
			} 
		} else {
			for ( Zone zone : _zoneList.getZoneList()){
				if (zone.getLastAction()){
					flowRate = flowRate + zone.getFlowRate();
				}
			}
		}
		_measurements.setFlow((int)flowRate);

		if (csEnabled){
			int raw = HardwareManager.readAnalog("1");
			double v = (raw * (1.8 / 4096));
			double mv = Math.round(v * 1000);
			if (mv < csFloorMv) {
				mv = 0;
			}
			ma = (int) (mv * csGain);
			//System.out.println("cs.mv=" + mv + " Cs.ma=" + ma);
		} else {
			for ( Zone zone1 : _zoneList.getZoneList()){
				if (zone1.getLastAction()){
					ma = ma + zone1.getValveCurrent();
				}
			}
		}
		_measurements.setCurrent(ma);
		_measurements.setUpdateDate((Calendar) Controller.currentDate.clone());
	}
}
