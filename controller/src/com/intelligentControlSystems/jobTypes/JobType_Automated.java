package com.intelligentControlSystems.jobTypes;

import java.util.Calendar;

import com.intelligentControlSystems.Controller;
import com.intelligentControlSystems.dataTypes.Codes;
import com.intelligentControlSystems.dataTypes.Job;
import com.intelligentControlSystems.helperFunctions.Logger;
import com.intelligentControlSystems.helperFunctions.eto;

//@ 
/**
 * @author jeff.scott
 * Returns the recommend runtime 
 * Looks at actual weather since the last watering and the predicted water until the next scheduled run 
 */
public class JobType_Automated {
	public static int calcRuntime(Job _job, int _daysSince, int _daysUntil, int _daysPerWeek){
		Calendar previousRunDate = (Calendar) Controller.currentDate.clone();
		Calendar nextRunDate = (Calendar) Controller.currentDate.clone();
		previousRunDate.add(Calendar.DAY_OF_YEAR, - _daysSince);
		nextRunDate.add(Calendar.DAY_OF_YEAR, _daysUntil);

		// Get the zone history since the last scheduled run
		//double zoneAmount = zoneHistoryList.getAmoutForDateRange(_job.getZoneID(), startTime, Controller.currentDate);
		//Logger.logEvent(Codes.LOGLEVEL_CONFIG, "JobType_Automated.calcRuntime", "Retrieving zoneHistory.  zoneAmount:" + zoneAmount + " between " + Codes.DAYONLY_DATE_FORMAT.format(startTime.getTime()) + " amd " + Codes.DAYONLY_DATE_FORMAT.format(endTime.getTime()));
		
		// Calc the desired amount for this run
		double weeklyInches =  _job.getWeeklyInches();
		if (weeklyInches == 0){
			Logger.logEvent(Codes.LOGLEVEL_WARNING, "JobType_Automated.calcRuntime", "Error in job:" + _job.getID() + " WeeklyInches is:" + weeklyInches);
			return 0;
		}
		if (_daysPerWeek < 1 || _daysPerWeek > 7 ){
			Logger.logEvent(Codes.LOGLEVEL_WARNING, "JobType_Automated.calcRuntime", "Error in job:" + _job.getID() + " _daysPerWeek is:" + _daysPerWeek);
			return 0;
		}
		// Scale for ETO
		eto eto = new eto();
		//double x = eto.c;
		
		double desiredAmount = weeklyInches / _daysPerWeek;
		
		//Get the predicted amount that the last run calculated
		double previouslyPredictedAmount = _job.getLastPrediction();
		
		// Get the actual amount since the last run
		double previousActualAmount = Controller.weatherSummary.getPrecipForDateRange(previousRunDate, Controller.currentDate);
		
		// Get the predicted weather from now until the next scheduled run
		double predictedWeatherAmount = Controller.weatherSummary.getPrecipForDateRange(Controller.currentDate, nextRunDate);
		
		 // Calc amount in inches
		double qty = (previouslyPredictedAmount - previousActualAmount) + (desiredAmount) - predictedWeatherAmount;
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "JobType_Automated.calcRuntime", "IrrigationQTY:" + qty + " = (previouslyPredictedAmount:" + previouslyPredictedAmount + " - previousActualAmount:" + previousActualAmount + ") + (desiredAmount:" + desiredAmount + " * ETo:" + eto + ") - predictedWeatherAmount:" + predictedWeatherAmount);
		
		// Convert to minutes
		double inPerHour = Controller.zoneList.getZoneByID(_job.getZoneID()).getDeliveryRate(); 
		if (inPerHour == 0){
			Logger.logEvent(Codes.LOGLEVEL_WARNING, "JobType_Automated.calcRuntime", "Error in zone:" + _job.getZoneID() + " DeliveryRate is:" + inPerHour);
			return 0;
		}
		return (int) ((qty/inPerHour) * 60);
	}
}
