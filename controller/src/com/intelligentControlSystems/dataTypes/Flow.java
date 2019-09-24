package com.intelligentControlSystems.dataTypes;
import java.util.Calendar;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Flow{
	String date = Codes.DAYONLY_DATE_FORMAT.format(Calendar.getInstance().getTime());
	int galUsed = 0;
			
	@XmlAttribute
	public void setDate(String _date){
		date = _date;
	}
	public String getDate(){
		return date;
	}

	public void setgalUsed(int _galUsed){
		galUsed = _galUsed;
	}
	public int getgalUsed(){
		return galUsed;
	}

}
