package com.intelligentControlSystems.dataTypes;

import java.util.Calendar;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Message {
		Calendar dateSent = defaultCalendar();
		String messageText = "Default message text";

		@XmlElement (name="DateMillis")
		public void setDate(Calendar _dateSent){
			dateSent = _dateSent;
		}
		public Calendar getDate(){
			return dateSent;
		}
		
		@XmlElement (name="Message")
		public void setMessageText(String _messageText){
			messageText = _messageText;
		}
		public String getMessageText(){
			return messageText;
		}
		
		private Calendar defaultCalendar(){
			Calendar tempCal = Calendar.getInstance();
			tempCal.setTimeInMillis(0);
			return tempCal;
		}
}
