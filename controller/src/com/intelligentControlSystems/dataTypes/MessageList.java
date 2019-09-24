package com.intelligentControlSystems.dataTypes;

import java.util.ArrayList;
import java.util.Calendar;
import javax.xml.bind.annotation.XmlRootElement;

import com.intelligentControlSystems.helperFunctions.Logger;

import javax.xml.bind.annotation.XmlElement;

@XmlRootElement
public class MessageList {
	private ArrayList<Message> messageArray ;
	
	@XmlElement (name="message")
	public synchronized void setMessageHistoryList(ArrayList<Message> _messageArray){
		messageArray = _messageArray;
	}
	
	public synchronized ArrayList<Message> getMessageHistoryList(){
		return messageArray;
	}
	
	public synchronized void initialize(){
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "MessageList.Init", "Initializing email message history.");
		messageArray = new ArrayList<Message>();
		return;
	}

	public synchronized void clear(){
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "MessageList.Init", "Purging message history.");
		messageArray.clear();;
		return;
	}
	
	public synchronized void addMessage(String _messageText){
		Message message = new Message();
		message.setDate(Calendar.getInstance());
		message.setMessageText(_messageText);
		messageArray.add(message);
	}
}
