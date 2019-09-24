package com.intelligentControlSystems.helperFunctions;

import java.util.Properties;

import com.intelligentControlSystems.Controller;
import com.intelligentControlSystems.HardwareManager;
import com.intelligentControlSystems.TaskManager;
import com.intelligentControlSystems.pruMemoryJNI;
import com.intelligentControlSystems.dataTypes.Codes;
import com.intelligentControlSystems.dataTypes.Zone;
import com.intelligentControlSystems.dataTypes.ZoneList;

public class CalibrateZones {
	private final static Properties systemProperties = Controller.systemProperties;
	private static final double csFloorMv = Double.valueOf(systemProperties.getProperty("cs.floorMv").trim());
	private static final double csGain = Double.valueOf(systemProperties.getProperty("cs.gain").trim());

	private static final double kFactor = Double.valueOf(systemProperties.getProperty("fs.kFactor").trim());
	
	public static boolean calibrate() {
		Logger.logEvent(Codes.LOGLEVEL_WARNING, "CalibrateZones","Calibrate Starting");
		TaskManager.pauseAllTasks(true);
		
		// Loop through each zone
		ZoneList zoneList = Controller.zoneList;
		for ( Zone zone : zoneList.getZoneList()){
			if (!zone.getEnabled()){
				continue;
			}
			HardwareManager.updatePort(String.valueOf(zone.getGpioNum()), "0");
			HardwareManager.updatePort(String.valueOf(zone.getGpioNum()), "1");
			zone.setLastAction(true);
			zoneList.updateZone(zoneList.getIndexForID(zone.getID()), zone);

			//Wait for flow to stabilize.  Look for 3 similar readings
			int[] reading = new int[30];
			int numMatches = 0;
			for (int current=1; current < reading.length; current++){
				reading[current] = (int) getFlow();
				Logger.logEvent(Codes.LOGLEVEL_FINER, "CalibrateZones","Testing Zone:" + zone.getID() + "Flow=" + reading[current]);
				int avg = 0;
				if (current >= 3){
					// If the current reading is within +/- 1, count it as a match
					numMatches=0;
					avg = 0;
					for (int previous=1; previous <= 3 ; previous++){
						if (reading[current] <= reading[current - previous] + 1 &&  reading[current] >= reading[current - previous] - 1){
							avg = avg + reading[current];
							numMatches++;
						}
					}
				}
				if (numMatches >= 3){
					zone.setFillTime(current);
					zone.setFlowRate(avg/3);
					zone.setValveCurrent(getValveCurrent());
					Logger.logEvent(Codes.LOGLEVEL_WARNING, "CalibrateZones","Zone:" + zone.getID() + " FillTime=" + zone.getFillTime() + "s, DeliveryRate=" + zone.getDeliveryRate() + "gpm, ValveCurrent=" + zone.getValveCurrent() + "ma.");
					break;
				}
				try {Thread.sleep(1000);} catch (InterruptedException e) {e.printStackTrace();}
			}
			if (numMatches < 3){
				String values = "";
				for (int x=1; x < reading.length; x++){
					values = values + "," + reading[x]; 
				}
				Logger.logEvent(Codes.LOGLEVEL_SEVERE, "CalibrateZones","Unable to stabelize Zone:" + zone.getID() + " values were:" + values);
			}
			HardwareManager.updatePort(String.valueOf(zone.getGpioNum()), "0");
			zone.setLastAction(false);
			zoneList.updateZone(zoneList.getIndexForID(zone.getID()), zone);
		}
		TaskManager.pauseAllTasks(false);
		Logger.logEvent(Codes.LOGLEVEL_WARNING, "CalibrateZones","Calibrate Complete");
		return true;
	}
	
	public static int getValveCurrent() {
		int raw = HardwareManager.readAnalog("1");
		double v = (raw * (1.8 / 4096));
		double mv = Math.round(v * 1000);
		if (mv < csFloorMv) {
			mv = 0;
		}
		return (int) (mv * csGain);
	}
	
	public static int getFlow() {
		int pulseWidth = new pruMemoryJNI().read();
		double frequency = 0;
		if (pulseWidth > 0){
			frequency = 1000000 / (pulseWidth * 2);
		} 
		return (int) (frequency * kFactor);
	}
}
