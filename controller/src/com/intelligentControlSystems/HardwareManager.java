package com.intelligentControlSystems;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import com.intelligentControlSystems.dataTypes.Codes;
import com.intelligentControlSystems.helperFunctions.Logger;

public class HardwareManager {
	static final String gpioBaseDir = "/sys/class/gpio";
	static final String analogBaseDir = "/sys/bus/iio/devices/iio:device0";
	
	public static void updatePort(String _portNum, String _value) {
		try {
			Path portPath = Paths.get(gpioBaseDir + "/gpio" + _portNum + "/value");
			Files.write(portPath, _value.getBytes());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static void initialize() {
		String[] outPortList = { 
				"66", // NC
				"27", // zone1
				"65", // zone2
				"22", // zone3
				"61", // zone4
				"66", // GND
				"86", // zone5
				"88", // zone6
				"87", // zone7
				"89", // zone8
				"66", // GND
				"10", // zone9
				"11", // zone10
				"9", // zone_11
				"81", // zone_12
				"66", // GND
				"8", // zone_13
				"80", // zone_14
				"78", // zone_15
				"79", // zone_16
				"66", // GND
				"76", // zone_17
				"77", // zone_18
				"74", // zone_19
				"75", // zone_20
				"66", // GND
				"72", // zone_21
				"73", // zone_22
				"70", // zone_23
				"71", // zone_24
				"47", // lcd(internal)
				"26", // lcd(internal)
				"23", // lcd(internal)
				"44", // lcd(internal)
				"45", // lcd(internal)
				"68", // lcd(internal)
				"69", // TBD
				"67", // TBD
				"66" // TBD
		};

		String[] inPortList = { 
				"46" // tbd | P8.16 | gpio1[14]
		};
		
		setupPorts (outPortList, "out");
		setupPorts (inPortList, "in");
		
	}
	public static void setupPorts(String[] _portList, String _direction) {
		try {
			for (String port : _portList) {
				String portBaseDir = gpioBaseDir + "/gpio" + port;
				Path directionPath = Paths.get(portBaseDir + "/direction");
				// See if we need to initialize the port structure
				if (!Files.exists(directionPath)) {
					Path exportPath = Paths.get(gpioBaseDir + "/export");
					Files.write(exportPath, port.getBytes());
				}
				
				// Set the appropriate direction
				Files.write(directionPath, _direction.getBytes());
				
				// Ensure the direction was set correctly
				String directionConfirm = Files.readAllLines(directionPath,	Charset.defaultCharset()).get(0);
				if (!directionConfirm.equals(_direction)) {
					Logger.logEvent(Codes.LOGLEVEL_SEVERE, "HardwareManager.Initilaize", " Error - Failed to set direction:" + _direction + " for port:" + port);
				}
				
				// Force all outputs off
				if (_direction.equalsIgnoreCase("out") ) {
					Path valuePath = Paths.get(portBaseDir + "/value");
					String x = "0";
					Files.write(valuePath, x.getBytes() );
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static int readAnalog(String _analogPort){
		Logger.logEvent(Codes.LOGLEVEL_FINER, "HardwareManager.readAnalog", "Reading value for analogPort:" + _analogPort);
		int  iValue = 0;
		try {
			String portString = "in_voltage" + _analogPort + "_raw";
			Path portPath = Paths.get(analogBaseDir + "/" + portString);
			String sValue = Files.readAllLines(portPath, Charset.defaultCharset()).get(0);
			iValue = Integer.parseInt(sValue);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return iValue;
	}
}
