package com.intelligentControlSystems.helperFunctions;


import java.util.Calendar;
import java.util.Properties;

import com.intelligentControlSystems.Controller;
import com.intelligentControlSystems.dataTypes.Codes;
import com.intelligentControlSystems.dataTypes.Message;
import com.intelligentControlSystems.dataTypes.MessageList;

public class Logger {
	private final static Properties systemProperties = Controller.systemProperties;
	private final static int consoleThreshold  = Integer.valueOf(systemProperties.getProperty("consoleLogLevel").trim());
	private final static int mailThreshold = Integer.valueOf(systemProperties.getProperty("mailLogLevel").trim());
	private final static int mailResendMin = Integer.valueOf(systemProperties.getProperty("messageResendMinutes").trim());
	private final static int LCDThreshold = Integer.valueOf(systemProperties.getProperty("LCDLogLevel").trim());
	private final static Calendar lastEmailSent = (Calendar) Codes.defaultDate().clone();
	
	public static void logEvent(int _severity, String _module, String _message){
		MessageList messageHistory = Controller.messageHistory;
		String severityString = "000" + String.valueOf(_severity);
		int sevLen = severityString.length();
		severityString = severityString.substring(sevLen-3, sevLen);
		
		// Send message to standard out
		//if ((currentDate.get(Calendar.HOUR_OF_DAY) == 19 && currentDate.get(Calendar.MINUTE) >= 58) && (currentDate.get(Calendar.HOUR_OF_DAY) == 20 && currentDate.get(Calendar.MINUTE) <= 01) || _severity >= consoleThreshold){
		//	System.out.println(Codes.DEFAULT_DATE_FORMAT.format(currentDate.getTime()) + " | " + severityString + " | " + _module + " | " + _message);
		//}
		
		if (_severity >= consoleThreshold){
			System.out.println(Codes.DEFAULT_DATE_FORMAT.format(Controller.currentDate.getTime()) + " | " + severityString + " | " + _module + " | " + _message);
		}
		
		// Email message
		if (_severity >= mailThreshold){
			Calendar testDate = Calendar.getInstance();
			testDate.add(Calendar.MINUTE,(mailResendMin * -1));
			// We don't want to  blast emails...  If this is a new message, go ahead and send it..  if not, store it up and send later.
			//System.out.println("les:" + Codes.DEFAULT_DATE_FORMAT.format(lastEmailSent.getTime()) + " test:" + Codes.DEFAULT_DATE_FORMAT.format(testDate.getTime()));
			if (lastEmailSent.before(testDate)){
				String messageBody = _message;
				for (Message message : messageHistory.getMessageHistoryList()){
					messageBody = "\n" + message;
				}
				SendMail.send(messageBody);
				messageHistory.clear();
				lastEmailSent.setTime(Controller.currentDate.getTime());
			} else {
				messageHistory.addMessage(_message);
			}		
		}
		
		// Update the LCD
		if (_severity >= LCDThreshold){
			LCD.setErrorIndicator(true);
			LCD.setSecondLine(_message);
		}
	}
}
