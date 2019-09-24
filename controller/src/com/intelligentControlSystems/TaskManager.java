package com.intelligentControlSystems;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Calendar;
import java.util.Properties;

import com.intelligentControlSystems.dataTypes.Codes;
import com.intelligentControlSystems.dataTypes.Task;
import com.intelligentControlSystems.dataTypes.TaskList;
import com.intelligentControlSystems.helperFunctions.DateHelpers;
import com.intelligentControlSystems.helperFunctions.LCD;
import com.intelligentControlSystems.helperFunctions.Logger;

public class TaskManager implements Runnable {
	private final static Properties systemProperties = Controller.systemProperties;
	private static final int taskPurgeInterval = Integer.valueOf(systemProperties.getProperty("taskPurgeInterval").trim());
	private TaskList _taskList = Controller.taskList;
	private static Boolean shutdown = Controller.shutdown;
	private static Boolean pauseAll = false;

	public static void pauseAllTasks(Boolean _state) {
		pauseAll = _state;
	}
	
	@Override
	public void run() {
		int refreshInterval = 1000; // how fast to loop
		try {
			Logger.logEvent(Codes.LOGLEVEL_CONFIG, "TaskManager.Run", "TaskManager thread has started");
			LCD.setDate(Controller.currentDate.getTime());
			
			// **************************************************
			// See if there are any outstanding/incomplete tasks from a previous unexpected shutdown
			// **************************************************
			Task task = new Task();
			int staleTaskCount = _taskList.getList().size();
			for (int i=0; i<staleTaskCount; i++){
				task = _taskList.getTaskByIndex(i);
				if (task.getStatus() == Codes.TASK_EXECUTING) {
					Logger.logEvent(Codes.LOGLEVEL_CONFIG, "TaskManager.Run", "Stale task found, rescheduling it.");
					pauseTask (i, Codes.TASK_FAILED);
				}
			}

			// ***********************************
			// * Initialize Sunrise/Sunset 
			// ***********************************
			DateHelpers.UpdateSunrise();
			
			// ***********************************
			// * Update Weather Forecast
			// ***********************************
			WeatherDetail.callNOAA();
			WeatherSummary.update();
			
			// **************************************************
			// Check to see if we have an stale daily water use file
			// **************************************************
			RandomAccessFile memoryMappedFile = new RandomAccessFile("dailygalused.tmp", "rw");
			MappedByteBuffer buffer;
			buffer = memoryMappedFile.getChannel().map( FileChannel.MapMode.READ_WRITE, 0, 12); // 4 bytes for Int then 8 bytes for Long 
			//buffer.putInt(0, 2147483647);
			//Calendar x = Calendar.getInstance();
			//x.roll(Calendar.DAY_OF_YEAR, -2);
			//buffer.putLong(4, x.getTimeInMillis() );
			//buffer.force();
			int milliGalUsed = buffer.getInt(0);
			Long lastWaterUseFileUpdate = buffer.getLong(4);
			//  If this is an aged entry we need to catch up the usageArray adding an entry for each day missed
			Calendar lastWaterUseUpdate = (Calendar) Controller.currentDate.clone() ;
			if (lastWaterUseFileUpdate > Codes.defaultDate().getTimeInMillis()){
				lastWaterUseUpdate.setTimeInMillis(lastWaterUseFileUpdate);
			}
			for (int i = DateHelpers.dayDiff(lastWaterUseUpdate, Controller.currentDate); i>=1; i--){
				Controller.flowList.addUsage((milliGalUsed / 1000), Codes.DAYONLY_DATE_FORMAT.format(lastWaterUseUpdate.getTime()));
				lastWaterUseUpdate.roll(Calendar.DAY_OF_YEAR, 1);
				milliGalUsed = 0;
			}
			
			// **************************************************************************
			// Start Running, iteratively loop over the tasklist looking for new entries.
			//
			// Pending task will look like this
			// zoneID = [zone id]
			// exclusive = [run this exclusively?]
			// mustEndTime = [execution windows endTime]
			// status = "Pending"
			// runTime = [requested runtime sec]
			// startTime = null
			// endTime = null
			//
			// Running task will look like this
			// zoneID = [zone id]
			// exclusive = [run this exclusively?]
			// mustEndTime = [execution window endTime]
			// status = "Executing"
			// runTime = [completed runtime sec]
			// startTime = [Time Started]
			// endTime = [Time to end]

			// **************************************************************************

			while (!shutdown) {
				Controller.currentDate.setTime(Calendar.getInstance().getTime());
				
				// ***********************************
				// * Pause if needed
				// ***********************************
				if (pauseAll){
					Thread.sleep(1000);
					break;
				}
				
				task = new Task();
				
       			// ***********************************
				// * Update System Status 
				// ***********************************
				Logger.logEvent(Codes.LOGLEVEL_FINER, "TaskManager.checkStatus", "Checking System status.");
				ZoneManager.updateSystemStatus();
				
				
				// ***********************************
				// At Midnight update environment parms
				// ***********************************
				if (DateHelpers.dayDiff( Controller.sunrise, Controller.currentDate) > 0 ){
					Logger.logEvent(Codes.LOGLEVEL_CONFIG, "TaskManager.DayChange", "");

					// ***********************************
					// * Update Daily water Usage
					// ***********************************
					Logger.logEvent(Codes.LOGLEVEL_CONFIG, "TaskManager.updateWaterUsage", "Usage for today was:" + milliGalUsed/1000);
					Calendar yesterday = (Calendar) Controller.currentDate.clone();
					lastWaterUseUpdate =  (Calendar) yesterday.clone();
					yesterday.add(Calendar.DAY_OF_YEAR, -1);
					Controller.flowList.addUsage(milliGalUsed / 1000, Codes.DAYONLY_DATE_FORMAT.format(yesterday.getTime()));
					milliGalUsed = 0;

					DateHelpers.UpdateSunrise();
					WeatherDetail.callNOAA();
					WeatherSummary.update();
				}

				// ***********************************
				// * Update Cumlative Flow Counter 
				// ***********************************
				// flow is gpm, we need to convert to gps * seconds since last refresh 
				// since I want to keep this as an int first multiply by 1000
				int z  = ((Controller.measurements.getFlow() * 1000) / 60) * (refreshInterval/1000); 
				milliGalUsed  = milliGalUsed + z;
				Logger.logEvent(Codes.LOGLEVEL_FINEST, "TaskManager.update flow", "miliGalUsed:" + milliGalUsed);
				buffer.putLong(0, milliGalUsed);
				buffer.putLong(4, Controller.currentDate.getTimeInMillis());
				buffer.force();
					
				// ***********************************
				// * Flag any high priority jobs in queue
				// ***********************************
				Boolean highPriorityTaskExists = false;
				
				for (int p = 0; p < _taskList.getList().size(); p++) {
					if (_taskList.getTaskByIndex(p).getHighPriority()){
						highPriorityTaskExists = true;
						break;
					}
				}
				
				// ***********************************
				// * Loop through the task list 
				// ***********************************
				int activeTaskCount = 0;
				long maxSecRemaining = 0;
				String LCDMessage = "";
				for (int i = 0; i < _taskList.getList().size() ; i++) {
					task = _taskList.getTaskByIndex(i);
					// Check task by its current state
					//  ***************************************************
					switch (task.getStatus()){
						case Codes.TASK_EXECUTING:
							long runTime = (Controller.currentDate.getTimeInMillis() - task.getDateStarted().getTimeInMillis())/1000;
							// Generate parms for the LCD
							activeTaskCount++;
							int secRemaining = (int) ((task.getDateToEnd().getTimeInMillis() - System.currentTimeMillis())/1000);
							if (secRemaining > maxSecRemaining){
								maxSecRemaining = secRemaining;
							}
							String timeRemaining = "";
							if (maxSecRemaining > 60){
								timeRemaining = Integer.toString((int) (maxSecRemaining / 60)) + "min.";
							} else {
								timeRemaining = Integer.toString((int) (maxSecRemaining)) + "sec.";
							}
							if (activeTaskCount == 1){
								LCDMessage = "Zone " + task.getZoneID() + " - " + timeRemaining;
							} else if (activeTaskCount > 1){
								LCDMessage = activeTaskCount + " Zones - " + timeRemaining;
							}
							// ***
							task.setRunTime((int) runTime);
							_taskList.updateTask(i, task);
							
							// 	Is it time to end it because its time is up?
							if (Controller.currentDate.after(task.getDateToEnd())) {
								endTask(i, Codes.SUCCESS);
								break;
							}
							
							// Is it time to end it because its execution window has expired?
							if (Controller.currentDate.after(task.getForcedEndDate())) {
								endTask(i, Codes.TASK_FORCED_END);
								break;
							}
							
							// If there is a high priority task in queue and this is not it.. Pause this one so the other can run
							if (highPriorityTaskExists && !task.getHighPriority()){
								Logger.logEvent(Codes.LOGLEVEL_CONFIG, "TaskManager.PauseTask", "Zone:" + task.getZoneID() + ", Task paused so a higher priority task can run");
								pauseTask(i, Codes.TASK_PAUSED);
								ZoneManager.stopZone(task.getZoneID());
							}
							break;
							
						case Codes.TASK_CANCELING:
							endTask(i, Codes.TASK_CANCELED);
							break;
							
						case Codes.TASK_PENDING: 
						case Codes.TASK_PAUSED:
							// Cancel because a stop all request was received?
							//if (Controller.endAllTasks ){
							//	task.setStatus(Codes.TASK_CANCELED);;
							//	_taskList.updateTask(i, task);
							//	break;
							//}
							
							// First see if this a priority task or if there are no other priority tasks in queue
							if (task.getHighPriority() || !highPriorityTaskExists){
								//Lets try to start it and see what happens (startZone will tell us if it can't start)
								Logger.logEvent(Codes.LOGLEVEL_FINER, "TaskManager.StartingZone", "Attempting to start zone. taskID:" + task.getID() + " zone:" + task.getZoneID());
								int zoneStatus = ZoneManager.startZone(task.getZoneID());
							
								// If it actually started, update the task with the run parameters
								if (zoneStatus == Codes.ZONE_RUNNING) {
									Logger.logEvent(Codes.LOGLEVEL_FINER, "TaskManager.StartTask", "Zone=" + task.getZoneID() + ", Started");
									Calendar endTime = (Calendar) Controller.currentDate.clone();
									endTime.add(Calendar.SECOND, task.getRunTime());
									if (endTime.after(task.getForcedEndDate())){
										endTime=(Calendar) task.getForcedEndDate().clone();
									}
									task.setStatus(Codes.TASK_EXECUTING);
									task.setRunTime(0);
									task.setDateStarted((Calendar) Controller.currentDate.clone());
									task.setDateToEnd(endTime);
									_taskList.updateTask(i, task);
								}
								
								// If it failed, close out the task...   cleanup will occur on the next loop	
								if (zoneStatus >= Codes.ZONE_NOT_ENABLED) {
									Logger.logEvent(Codes.LOGLEVEL_WARNING, "TaskManager.ZoneFailed", "Zone:" + task.getZoneID() + ", Failed to start with error:" + zoneStatus);
									task.setStatus(zoneStatus);
									task.setRunTime(0);
									task.setDateStarted((Calendar) Controller.currentDate.clone());
									task.setDateToEnd((Calendar) Controller.currentDate.clone());
									_taskList.updateTask(i, task);
								}
							}
							break;
						
						default:
							Calendar purgeThreshold = (Calendar)task.getDateToEnd().clone();
							purgeThreshold.add(Calendar.MINUTE, taskPurgeInterval);
							if (Controller.currentDate.after(purgeThreshold)){
								Logger.logEvent(Codes.LOGLEVEL_CONFIG, "TaskManager.cleanUp", "Cleanup tasklist removing taskID=" + task.getID());
								_taskList.removeTask(i);
								i--;
								break;
							}
					}
				}

				// Update the LCD Message & Date
				LCD.setSecondLine(LCDMessage);
				LCD.setDate(Controller.currentDate.getTime());
				
				// Run the scheduler
				Logger.logEvent(Codes.LOGLEVEL_FINER, "TaskManager.runScheduler", "Starting the scheduler.");
				Scheduler.run();

				//Sleep
				Thread.sleep(refreshInterval);
			}
			memoryMappedFile.close();
		} catch (InterruptedException v) {
			Logger.logEvent(0, "TaskManager", "Task Manager thread interupted:" + v);
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	}

	public void endTask (int _taskIndex, int reasonCode){
		Task task = _taskList.getTaskByIndex(_taskIndex);
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "TaskManager.endTask", "Zone=" + task.getZoneID() + ", Completed. Status=" + reasonCode);
		task.setStatus(reasonCode);
		task.setDateToEnd((Calendar) Controller.currentDate.clone());
		_taskList.updateTask(_taskIndex, task);
		ZoneManager.stopZone(task.getZoneID());
		
	}
	
	private void pauseTask (int _taskIndex, int reasonCode){
		Task task = _taskList.getTaskByIndex(_taskIndex);
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "TaskManager.pauseTask", "Zone=" + task.getZoneID() + ", Paused. Status=" + reasonCode);
		// close out the existing task
		task.setStatus(reasonCode);
		_taskList.updateTask(_taskIndex, task);
		
		// Create a new task to finish where the previous left off
		long remainingTime = (task.getDateToEnd().getTimeInMillis() - task.getDateStarted().getTimeInMillis()) / 1000;
		remainingTime = remainingTime - task.getRunTime();
		Task newTask = new Task();
		newTask.setZoneID(task.getZoneID());
		newTask.setHighPriority(task.getHighPriority());;
		newTask.setForcedEndDate(task.getForcedEndDate());
		newTask.setStatus(Codes.TASK_PENDING);
		newTask.setRunTime((int) remainingTime);
		_taskList.addTask(newTask);
	}
}
