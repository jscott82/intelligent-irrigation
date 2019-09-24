package com.intelligentControlSystems.helperFunctions;

import java.util.Calendar;
import java.util.Properties;

import com.intelligentControlSystems.Controller;
import com.intelligentControlSystems.dataTypes.Codes;
import com.luckycatlabs.sunrisesunset.SunriseSunsetCalculator;
import com.luckycatlabs.sunrisesunset.dto.Location;

public class DateHelpers {
	// The difference between two dates in days, ignoring the time portion. 
	public static int dayDiff(Calendar _date1, Calendar _date2){
		int d1 = _date1.get(Calendar.YEAR) * 365 + _date1.get(Calendar.DAY_OF_YEAR); 
		int d2 = _date2.get(Calendar.YEAR) * 365 + _date2.get(Calendar.DAY_OF_YEAR);
		return (d2 - d1);
	}
	
	public static void UpdateSunrise (){
		Properties systemProperties = Controller.systemProperties;
		String latitude = systemProperties.getProperty("Latitude");
		String longitude = systemProperties.getProperty("Longitude");
		String timeZone = systemProperties.getProperty("TimeZone");
		// **************************************************
		// 	Initialize sunrise and sunset
		// **************************************************
		System.out.println("lat:" + latitude);
		System.out.println("long:" + longitude);
		Location location = new Location(latitude, longitude);
		SunriseSunsetCalculator calculator = new SunriseSunsetCalculator(location, timeZone);
		Calendar tempCal =	(Calendar) Controller.currentDate.clone();
		Controller.sunrise = calculator.getOfficialSunriseCalendarForDate(tempCal);
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "TaskManager.initialize sunrise/sunset", "Sunrise:" + Codes.DEFAULT_DATE_FORMAT.format(Controller.sunrise.getTime()));
		Controller.sunset = calculator.getOfficialSunsetCalendarForDate(tempCal);
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "TaskManager.initialize sunrise/sunset", "Sunset:" + Codes.DEFAULT_DATE_FORMAT.format(Controller.sunset.getTime()));
		tempCal.add(Calendar.DATE, 1);
		Controller.sunrise_tomorrow = calculator.getOfficialSunriseCalendarForDate(tempCal);
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "TaskManager.initialize sunrise/sunset", "Tomorrows Sunrise:" + Codes.DEFAULT_DATE_FORMAT.format(Controller.sunrise_tomorrow.getTime()));
		Controller.sunset_tomorrow = calculator.getOfficialSunsetCalendarForDate(tempCal);
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "TaskManager.initialize sunrise/sunset", "Tomorrows Sunset:" + Codes.DEFAULT_DATE_FORMAT.format(Controller.sunset_tomorrow.getTime()));
	}
}
