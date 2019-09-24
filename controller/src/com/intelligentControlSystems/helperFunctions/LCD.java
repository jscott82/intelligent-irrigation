package com.intelligentControlSystems.helperFunctions;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.intelligentControlSystems.Controller;
import com.intelligentControlSystems.HardwareManager;
import com.intelligentControlSystems.dataTypes.Codes;

public class LCD {
	static final String d7Port = "44"; // msb
	static final String d6Port = "23"; //
	static final String d5Port = "26"; //
	static final String d4Port = "47"; // lsb
	static final String rsPort = "68"; // 0=Command 1=Data
	static final String cePort = "45"; // Command Enable Port
	
	static Boolean _LCDActiveFlag = Controller.LCDActiveFlag;
	static Boolean _LCDErrorFlag = Controller.LCDErrorFlag;
	static String _LCDMessage = Controller.LCDMessage;
	
	/*
	private static void createCustomCharacters() {
		// set CGRAM Address
		sendByte(0, 0x40);
		// Send each line of the bitmap
		sendByte(1, 0x0e); // Line 0
		sendByte(1, 0x1b); // Line 1
		sendByte(1, 0x11); // Line 2
		sendByte(1, 0x11); // Line 3
		sendByte(1, 0x11); // Line 4
		sendByte(1, 0x11); // Line 5
		sendByte(1, 0x11); // Line 6
		sendByte(1, 0x1f); // Line 7
		// send another command (any other command will do) to end the write....
		sendByte(0, 0x80);
	}
	*/
	public static void initializeDisplay(){
		sendByte(0, 0x33);
		sendByte(0, 0x32);
		sendByte(0, 0x2c); // Setup display parameters - 4 bit, Display lines=2, font = 5x7
		sendByte(0, 0x01); // Clear and home the display
		sendByte(0, 0x0c); // Turn on the display
	}

	public static void setWateringIndicator(boolean _state) {
		_LCDActiveFlag = _state;
		sendByte(0, 0x80); // Set DDRAM address = 1000 0000 = 1000 0000 + 00
		char icon = '*';
		if (!_state) {
			icon = ' ';
		}
		sendByte(1, icon);
	}

	public static void setErrorIndicator(boolean _state) {
		_LCDErrorFlag = _state;
		sendByte(0, 0x81); // 1000 0000 + 01
		char icon = 'E';
		if (!_state) {
			icon = ' ';
		}
		sendByte(1, icon);
	}

	public static void setWSIndicator(boolean _state) {
		sendByte(0, 0x84); // 1000 0000 + 04
		char icon = '*';
		if (!_state) {
			icon = ' ';
		}
		sendByte(1, icon);
	}

	public static void setDate(Date _date) {
		sendByte(0, 0x87); // 1000 000 + 5
		SimpleDateFormat dateFormat = new SimpleDateFormat("EEE HH:mm");
		String dateString = dateFormat.format(_date);
		for (int i = 0; i < 9; i++) {
			sendByte(1, dateString.charAt(i));
		}
	}

	public static void setSecondLine(String _message) {
		_LCDMessage = _message;
		sendByte(0, 0xc0); // 1000 0000 + 40
		String fullLine = String.format("%-40s", _message);
		for (int i = 0; i < 40; i++) { // only the first 16 will display... to
			// see the rest, implement scrolling...
			sendByte(1, fullLine.charAt(i));
		}
	}

	private static void sendByte(int _rs, int _byte) {
		if (_byte > 0xff) {
			Logger.logEvent(Codes.LOGLEVEL_WARNING, "LCD.sendByte", "Value passed:'" + _byte + "' is larger than a byte");
			return;
		}
		if (_rs > 1) {
			Logger.logEvent(Codes.LOGLEVEL_WARNING, "LCD.sendByte", "Valid values for _rs are 1(data) or 0(command).");
			return;
		}
		// Send high nibble first
		sendNibble(_rs, (_byte >> 4));
		sendNibble(_rs, (_byte & 0x0f));
	}

	private static void sendNibble(int _rs, int _nibble) {
		boolean LCDEnable =false;
		if (LCDEnable){
			HardwareManager.updatePort(cePort, "0");
			HardwareManager.updatePort(rsPort, Integer.toString(_rs));
			for (int i = 0; i < 4; i++) {
				int bit = ((_nibble >> i) & 1);
				switch (i) {
				case 0:
					HardwareManager.updatePort(d4Port, Integer.toString(bit));
					break;
				case 1:
					HardwareManager.updatePort(d5Port, Integer.toString(bit));
					break;
				case 2:
					HardwareManager.updatePort(d6Port, Integer.toString(bit));
					break;
				case 3:
					HardwareManager.updatePort(d7Port, Integer.toString(bit));
					break;
				}
			}
			HardwareManager.updatePort(cePort, "1");
		
			/* -------------------
			try {
				Thread.sleep(5);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			 */
			HardwareManager.updatePort(cePort, "0");
		}
	}




}
