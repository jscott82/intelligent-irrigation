package com.intelligentControlSystems.dataTypes;

import java.util.Calendar;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Measurements {
	Calendar updateDate = Calendar.getInstance();
	int current = 0;
	int flow = 0;

	
	@XmlAttribute
	public void setUpdateDate(Calendar _updateDate){
		updateDate = _updateDate;
	}
	public Calendar getUpdateDate(){
		return updateDate;
	}
		
	@XmlElement (name="Current")
	public void setCurrent(int _current){
		current = _current;
	}
	public int getCurrent(){
		return current;
	}
	
	@XmlElement (name="Flow")
	public void setFlow(int _flow){
		flow = _flow;
	}
	public int getFlow(){
		return flow;
	}
}
