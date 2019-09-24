package com.intelligentControlSystems;

import java.util.Calendar;

import com.intelligentControlSystems.dataTypes.Codes;
import com.intelligentControlSystems.dataTypes.Weather;
import com.intelligentControlSystems.dataTypes.WeatherList;
import com.intelligentControlSystems.helperFunctions.Logger;

public class WeatherSummary {
	static WeatherList _weatherSummary = Controller.weatherSummary;
	static WeatherList _weatherDetail = Controller.weatherDetail;
	
	public static void update() {
		// Iterate through the hourly weatherDetail.  If an entry for the day already exists, update it... If not create a new one.
		Calendar previousDay = (Calendar) Codes.defaultDate().clone();
		Weather dailyForecast = new Weather();
		int hourCount = 0;
		for (Weather hourlyForecast : _weatherDetail.getList()){
			if (previousDay.equals(normalizeDay(hourlyForecast.getDateHour()))){
				//Continuation of the same day
				hourCount++;
				if (hourlyForecast.getCloudCover() > dailyForecast.getCloudCover()){
					dailyForecast.setCloudCover(hourlyForecast.getCloudCover());
				}
				if (hourlyForecast.getDewPoint() > dailyForecast.getDewPoint()){;
					dailyForecast.setDewPoint(hourlyForecast.getDewPoint());
				}
				if (hourlyForecast.getPOP() > dailyForecast.getPOP()){
					dailyForecast.setPOP(hourlyForecast.getPOP());
				}
				if (hourlyForecast.getPrecipitationQTY() > -99){
					dailyForecast.setPrecipitationQTY(dailyForecast.getPrecipitationQTY() + hourlyForecast.getPrecipitationQTY() );
				}
				if (hourlyForecast.getRelativeHumidity() > dailyForecast.getRelativeHumidity()){
					dailyForecast.setRelativeHumidity(hourlyForecast.getRelativeHumidity());
				}
				if (hourlyForecast.getTemperature() > dailyForecast.getTemperature()){
					dailyForecast.setTemperature(hourlyForecast.getTemperature());
				}
				if (hourlyForecast.getWindSpeed() > dailyForecast.getWindSpeed()){
					dailyForecast.setWindSpeed(hourlyForecast.getWindSpeed());
				}
			} else {
				//Save the previous day.  First make sure we had at least 20 hours recorded for the day
				if (hourCount > 20){
					Logger.logEvent(Codes.LOGLEVEL_FINE, "WeatherSummary.update", hourCount + " hours logged for " + Codes.DAYONLY_DATE_FORMAT.format(previousDay.getTime()));
					// See if we already have an entry for this day... If we do, overwrite it
					int dayIndex = _weatherSummary.getIndexForDate(previousDay);
					if (dayIndex == -99) {
						_weatherSummary.appendForecast(dailyForecast);
					} else {
						_weatherSummary.updateForecast(dayIndex, dailyForecast);
					}
				} else {
					//Not enough hours recorded, so discard the partial day
					Logger.logEvent(Codes.LOGLEVEL_FINE, "WeatherSummary.update", "Only " + hourCount + " hours logged for " + Codes.DAYONLY_DATE_FORMAT.format(previousDay.getTime()) + "discarding.");
				}
				
				// Start a new day
				hourCount = 0;
				Logger.logEvent(Codes.LOGLEVEL_FINE, "WeatherSummary.update", "Starting a new day for: " + Codes.DAYONLY_DATE_FORMAT.format(previousDay.getTime()));
				dailyForecast = new Weather();
				dailyForecast.setDateHour(normalizeDay(hourlyForecast.getDateHour()));
				dailyForecast.setCloudCover(hourlyForecast.getCloudCover());
				dailyForecast.setDewPoint(hourlyForecast.getDewPoint());
				dailyForecast.setPOP(hourlyForecast.getPOP());
				dailyForecast.setPrecipitationQTY(hourlyForecast.getPrecipitationQTY() );
				dailyForecast.setRelativeHumidity(hourlyForecast.getRelativeHumidity());
				dailyForecast.setTemperature(hourlyForecast.getTemperature());
				dailyForecast.setWindSpeed(hourlyForecast.getWindSpeed());
				previousDay = normalizeDay(hourlyForecast.getDateHour());
			}
		}
		_weatherSummary.writeToDisk();
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "WeatherSummary.update", "Weather Summary Update is complete");
	}
	
	private static Calendar normalizeDay (Calendar _cal){
		Calendar normalizedDay = (Calendar) _cal.clone();
		normalizedDay.set(Calendar.HOUR_OF_DAY, 23);
		normalizedDay.set(Calendar.MINUTE, 59);
		normalizedDay.set(Calendar.SECOND, 59);
		normalizedDay.set(Calendar.MILLISECOND, 00);
		return normalizedDay;
	}
}
