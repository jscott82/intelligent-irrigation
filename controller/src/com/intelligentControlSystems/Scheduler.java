package com.intelligentControlSystems;

import java.util.Calendar;

import com.intelligentControlSystems.dataTypes.Codes;
import com.intelligentControlSystems.dataTypes.Schedule;
import com.intelligentControlSystems.dataTypes.ScheduleList;
import com.intelligentControlSystems.helperFunctions.DateHelpers;
import com.intelligentControlSystems.helperFunctions.Logger;

/**
 * Scheduler is launched by TaskManager every loop
 * Scheduler loops through ScheduleList looking for schedules that are ready to be submitted to 
 * TaskBuilder to kickoff and run 
 *
 */
public class Scheduler {
	private static ScheduleList _scheduleList = Controller.scheduleList;	
	
	public static void run() {
		Schedule schedule = new Schedule();
		int scheduleCount = _scheduleList.getList().size();
		Logger.logEvent(Codes.LOGLEVEL_FINER, "Scheduler.Run", "Checking schedules. scheduleCount=" + scheduleCount);
		for (int i = 0; i < scheduleCount ; i++){
			schedule = _scheduleList.getScheduleByIndex(i);
			Logger.logEvent(Codes.LOGLEVEL_FINER, "Scheduler.Run", "Opening schedule.  ScheduleID=" + schedule.getID());

			//Check if this schedule is enabled
			if (!schedule.getEnabled()){
				Logger.logEvent(Codes.LOGLEVEL_FINER, "Scheduler.Run", "Enabled:" + schedule.getEnabled());
				continue;
			} else {
				Logger.logEvent(Codes.LOGLEVEL_FINER, "Scheduler.Run", "Enabled:" + schedule.getEnabled());
			}
			
			//Check if today is one of the allowed days
			int dayNum = Controller.currentDate.get(Calendar.DAY_OF_WEEK);
			char dayFlag = schedule.getAllowedDays().charAt(dayNum -1 );
			if (dayFlag != 'x'){
				Logger.logEvent(Codes.LOGLEVEL_FINER, "Scheduler.Run", "Schedule is not enabled for today. allowedDays:" + schedule.getAllowedDays());
				continue;
			} else {
				Logger.logEvent(Codes.LOGLEVEL_FINER, "Scheduler.Run", "Schedule is enabled for today. allowedDays:" + schedule.getAllowedDays());
			}

			// Check if it is time to run
			Calendar startDate = convertTimeToDate(schedule.getStartTime(), false);
			if (Controller.currentDate.before(startDate)){
				Logger.logEvent(Codes.LOGLEVEL_FINER, "Scheduler.Run", "Waiting for start time. StartDate:" + Codes.DEFAULT_DATE_FORMAT.format(startDate.getTime()));
				continue;
			} else {
				Logger.logEvent(Codes.LOGLEVEL_FINER, "Scheduler.Run", "Time to start. StartDate:" + Codes.DEFAULT_DATE_FORMAT.format(startDate.getTime()));
			}

			//Check if this schedule has already run on this calendar date
			if (DateHelpers.dayDiff(Controller.currentDate, schedule.getLastRunDate()) == 0){
				Logger.logEvent(Codes.LOGLEVEL_FINER, "Scheduler.Run", "Schedule has already run today. lastRundate:" + Codes.DEFAULT_DATE_FORMAT.format(schedule.getLastRunDate().getTime()));
				continue;
			} else {
				Logger.logEvent(Codes.LOGLEVEL_FINER, "Scheduler.Run", "Schedule has not run today. lastRundate:" + Codes.DEFAULT_DATE_FORMAT.format(schedule.getLastRunDate().getTime()));
			}

			// Set forced end date
			Calendar forcedEndDate = convertTimeToDate(schedule.getForcedEndTime(), false);
			if (forcedEndDate.before(startDate)){
				Logger.logEvent(Codes.LOGLEVEL_CONFIG, "Scheduler.Run", "Schedule:" + schedule.getID() + " forcedEndDate is earlier than startDate, setting date to tomorrow");
				forcedEndDate = convertTimeToDate(schedule.getForcedEndTime(), true);
			}

			//Check that we are not already past forced endtime
			if (Controller.currentDate.after(forcedEndDate)){
				Logger.logEvent(Codes.LOGLEVEL_FINER, "Scheduler.Run", "Schedule forcedEndTime has already passed for today. forcedEndTime:" +  Codes.DEFAULT_DATE_FORMAT.format(forcedEndDate.getTime()));
				continue;
			} else {
				Logger.logEvent(Codes.LOGLEVEL_FINER, "Scheduler.Run", "Schedule forcedEndTime has not passed for today. forcedEndTime:" +  Codes.DEFAULT_DATE_FORMAT.format(forcedEndDate.getTime()));
			}
				
			//If we made it this far, run each job in the schedule
			Logger.logEvent(Codes.LOGLEVEL_CONFIG, "Scheduler.Run", "Activating schedule=" + schedule.getID());
			schedule.setLastRunDate((Calendar)Controller.currentDate.clone());
			_scheduleList.updateSchedule(i, schedule);
			TaskBuilder.runJobsFromSchedule(schedule.getID(), forcedEndDate);
		}
	}
	
	private static Calendar convertTimeToDate (String _timeString, Boolean _tomorrow){
		int delimPosition = _timeString.indexOf(':');
		int hour = 00;
		int min = 00;
		Calendar tempCal = (Calendar) Controller.currentDate.clone();
		
		_timeString = _timeString.toUpperCase().trim();
		//  Account for sunrise or sun set + an offset in minutes ie: sunrise +1 or sunset -3
		if (_timeString.startsWith("SUNRISE")){
			if (_tomorrow){
				tempCal = (Calendar) Controller.sunrise_tomorrow.clone();
			}else{
				tempCal = (Calendar) Controller.sunrise.clone();
			}
			// now account for the offset if there is one
			if (_timeString.length() > 7){
				String offset = _timeString.substring(7).trim();
				tempCal.add(Calendar.MINUTE, safeParseInt(offset));
			}
			Logger.logEvent(Codes.LOGLEVEL_FINER, "ConvertTimeToDate", "Sunrise set at:" + Codes.DEFAULT_DATE_FORMAT.format(tempCal.getTime()) );
			return tempCal;
		}

		if (_timeString.startsWith("SUNSET")){
			if (_tomorrow){
				tempCal = (Calendar) Controller.sunset_tomorrow.clone();
			} else {
				tempCal = (Calendar) Controller.sunset.clone();
			}
			// now account for the offset if there is one
			if (_timeString.length() > 6){
				String offset = _timeString.substring(6).trim();
				tempCal.add(Calendar.MINUTE, safeParseInt(offset));
			}
			Logger.logEvent(Codes.LOGLEVEL_FINER, "Scheduler.ConvertTimeToDate", "Sunset set at:" + Codes.DEFAULT_DATE_FORMAT.format(tempCal.getTime()) );
			return tempCal;
		}

		// If not those special cases, return a calendar with time specified in the schedule
		if (delimPosition > 0){
			hour = safeParseInt(_timeString.substring(0, delimPosition));
			min = safeParseInt(_timeString.substring(delimPosition + 1));
		} else {
			Logger.logEvent(Codes.LOGLEVEL_WARNING, "Scheduler.ConvertTimeToDate", "TimeString is invalid, defaulting to 00:00");
		}
		if (_tomorrow){
			tempCal.add(Calendar.DATE, 1);
		}
		tempCal.set(Calendar.HOUR_OF_DAY, hour);
		tempCal.set(Calendar.MINUTE, min);
		tempCal.set(Calendar.SECOND, 0);
		tempCal.set(Calendar.MILLISECOND, 0);
		return tempCal;
	}
	
	public static Integer safeParseInt(String _integerAsString) {
		try {
			return Integer.parseInt(_integerAsString);
		  } catch (NumberFormatException e) {
			  Logger.logEvent(Codes.LOGLEVEL_SEVERE,"Scheduler.ConvertTimeToDate", "Error parsing string:" + _integerAsString);
			  return 0;
		  }
	}
}
