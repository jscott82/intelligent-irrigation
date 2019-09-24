package com.intelligentControlSystems.dataTypes;
	import java.util.Calendar;

	import javax.xml.bind.annotation.XmlAttribute;
	import javax.xml.bind.annotation.XmlElement;
	import javax.xml.bind.annotation.XmlRootElement;


	@XmlRootElement
	public class Weather {
		Calendar updateDate = Calendar.getInstance();
		String source = "";
		Calendar dateHour = (Calendar) Codes.defaultDate().clone();
		int dewPoint = -99;    // ea = Mean hourly vapor pressure (kPa) 
		int relativeHumidity = -99; // RH = Mean hourly relative humidity (%) 
		int cloudCover = -99;     // Rn = Mean hourly net radiation (Wm-2) 
		int temperature = -99;      // T = Mean hourly air temperature (Celsius) 
		int windSpeed = -99;        // U = Mean hourly wind speed at 2 meters (ms-1) 
		int pop = -99;
		double precipitationQTY = -99.0;
		
		@XmlAttribute
		public void setUpdateDate(Calendar _updateDate){
			updateDate = _updateDate;
		}
		public Calendar getUpdateDate(){
			return updateDate;
		}
				
		@XmlElement (name="Source")
		public void setSource(String _source){
			source = _source;
		}
		public String getSource(){
			return source;
		}
		
		@XmlElement (name="DateHour")
		public void setDateHour(Calendar _dateHour){
			dateHour = _dateHour;
		}
		public Calendar getDateHour(){
			return dateHour;
		}
		
		@XmlElement (name="DewPoint")
		public void setDewPoint(int _dewPoint){
			dewPoint = _dewPoint;
		}
		public int getDewPoint(){
			return dewPoint;
		}
		
		@XmlElement (name="RelativeHumidity")
		public void setRelativeHumidity(int _rh){
			relativeHumidity = _rh;
		}
		public int getRelativeHumidity(){
			return relativeHumidity;
		}

		@XmlElement (name="CloudCover")
		public void setCloudCover(int _cloudCover){
			cloudCover = _cloudCover;
		}
		public int getCloudCover(){
			return cloudCover;
		}

		@XmlElement (name="Temperature")
		public void setTemperature(int _t){
			temperature = _t;
		}
		public int getTemperature(){
			return temperature;
		}
	
		@XmlElement (name="WindSpeed")
		public void setWindSpeed(int _ws){
			windSpeed = _ws;
		}
		public int getWindSpeed(){
			return windSpeed;
		}

		@XmlElement (name="POP")
		public void setPOP(int _pop){
			pop = _pop;
		}
		public int getPOP(){
			return pop;
		}

		@XmlElement (name="PrecipitationQTY")
		public void setPrecipitationQTY(double _precipitationQTY){
			precipitationQTY = _precipitationQTY;
		}
		public double getPrecipitationQTY(){
			return precipitationQTY;
		}
}