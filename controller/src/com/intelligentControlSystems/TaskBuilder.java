package com.intelligentControlSystems;
import java.util.Calendar;

import com.intelligentControlSystems.dataTypes.Codes;
import com.intelligentControlSystems.dataTypes.Job;
import com.intelligentControlSystems.dataTypes.JobList;
import com.intelligentControlSystems.dataTypes.Schedule;
import com.intelligentControlSystems.dataTypes.ScheduleList;
import com.intelligentControlSystems.dataTypes.Task;
import com.intelligentControlSystems.dataTypes.TaskList;
import com.intelligentControlSystems.helperFunctions.Logger;
import com.intelligentControlSystems.jobTypes.JobType_Automated;

/**
 * TaskBuilder is launched by Scheduler when it find schedulers that are ready to launch
 * TaskBuilder iterates though all jobs in a schedule and submits them to taskManager
 *
 */
public class TaskBuilder {
	private static ScheduleList _scheduleList = Controller.scheduleList;
	private static JobList _jobList = Controller.jobList;
	private static TaskList _taskList = Controller.taskList;

	public static void runJobsFromSchedule(int _scheduleID, Calendar _forcedEndDate){
		Schedule schedule = _scheduleList.getScheduleByID(_scheduleID);
		// Find out how many days in a week this schedule runs (its needed for the automated scheduler)
		for (int jobID : schedule.getJobList()){
			Logger.logEvent(Codes.LOGLEVEL_FINER, "TaskBuilder.Run", "Calculating runtime for jobID=" + jobID);

			Job job = _jobList.getJobByID(jobID);
			if (job == null){
				Logger.logEvent(Codes.LOGLEVEL_WARNING, "TaskBuilder.Run", "Job not found jobID=" + jobID + ". Skipping job.");
				return;
			}
			int runTime = 0;

			switch (job.getJobType()){
			case Codes.JOB_TYPE_FIXED : 
					runTime = job.getRunTime();
					Logger.logEvent(Codes.LOGLEVEL_FINER, "TaskBuilder.Run", "Calulated fixed runtime. runtime=" + runTime);
					break;
				case Codes.JOB_TYPE_AUTOMATED :
					// Interval to previous scheduled run
					int daysSince = getNextInterval(schedule.getAllowedDays(), true);
					// Interval to next scheduled run
					int daysUntil = getNextInterval(schedule.getAllowedDays(), false);
					// Number of days the schedule will run per week
					int daysPerWeek = countDays(schedule.getAllowedDays());
					runTime = JobType_Automated.calcRuntime(job, daysSince, daysUntil, daysPerWeek );
					Logger.logEvent(Codes.LOGLEVEL_CONFIG, "TaskBuilder.Run", "Calulating automated runtime. runtime=" + runTime);
					break;
				default : 
					Logger.logEvent(Codes.LOGLEVEL_WARNING, "TaskBuilder.Run", "Invalid jobType defined in jobID=" + jobID + ". Skipping job.");
			}
		
			if (runTime > 0){
				// 	Create the task and append it to the running tasklist
				Logger.logEvent(Codes.LOGLEVEL_CONFIG, "TaskBuilder.Run", "Adding task to the task queue for jobID=" + job.getID() + ". runTime=" + runTime + " min." );

				Task task = new Task();
				task.setID(0);
				task.setForcedEndDate(_forcedEndDate);
				task.setRunTime(runTime * 60);
				task.setStatus(Codes.TASK_PENDING);
				task.setZoneID(job.getZoneID());
				task.setHighPriority(job.getHighPriority());
				_taskList.addTask(task);
			}
		}
	}
	private static int getNextInterval(String _allowedDays, boolean forward){
		// Find current day.. charAt is 0 based, DAYOFWEEK is 1 based
		int todayDay = Controller.currentDate.get(Calendar.DAY_OF_WEEK) -1;
		int interval = 0;
		int testDay = todayDay;
		while (true){
			interval ++;
			if (forward){
				testDay ++;
			} else {
				testDay --;
			}
			// Wrap around top
			if (testDay == -1){
				testDay = 6;
			}
			// Wrap around bottom
			if (testDay == 7){
				testDay = 0;
			}

			char dayFlag = _allowedDays.charAt(testDay);
			if (dayFlag == 'x'){
				break;
			}
			
			//Just in case
			if (interval > 7 || interval < 0){break;};
		}
		return interval;
	}
	
	private static int countDays (String _allowedDays){
		int occurrences = 0;
		for(char c : _allowedDays.toCharArray()){
			if(c == 'x'){
				occurrences++;
			}
		}
		return occurrences;
	}
}
