package com.intelligentControlSystems;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Calendar;
import java.util.Properties;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.intelligentControlSystems.dataTypes.Codes;
import com.intelligentControlSystems.dataTypes.ControllerConfig;
import com.intelligentControlSystems.dataTypes.FlowList;
import com.intelligentControlSystems.dataTypes.JobList;
import com.intelligentControlSystems.dataTypes.Measurements;
import com.intelligentControlSystems.dataTypes.MessageList;
import com.intelligentControlSystems.dataTypes.ScheduleList;
import com.intelligentControlSystems.dataTypes.Task;
import com.intelligentControlSystems.dataTypes.TaskList;
import com.intelligentControlSystems.dataTypes.WeatherList;
import com.intelligentControlSystems.dataTypes.Zone;
import com.intelligentControlSystems.dataTypes.ZoneHistoryList;
import com.intelligentControlSystems.dataTypes.ZoneList;
import com.intelligentControlSystems.helperFunctions.CalibrateZones;
import com.intelligentControlSystems.helperFunctions.LCD;
import com.intelligentControlSystems.helperFunctions.Logger;
import com.intelligentControlSystems.helperFunctions.osCommands;

@WebServlet(urlPatterns = { "/controller" }, loadOnStartup = 1)
public class Controller extends HttpServlet {
	public static Properties systemProperties = new Properties();

	public static MessageList messageHistory;
	public static ZoneList zoneList;
	public static ZoneHistoryList zoneHistoryList;
	public static JobList jobList;
	public static ScheduleList scheduleList;
	public static TaskList taskList;
	public static WeatherList weatherDetail;
	public static WeatherList weatherSummary;
	public static FlowList flowList;
	public static ControllerConfig controllerConfig;
	
	public static double etoN = 0;
	public static double etoWs = 0;
	public static double etoTMin = 0;
	public static double etoTMax = 0;
	public static double etoRHMin = 0;
	public static double etorRHMx = 0;
	public static double etoDay = 0;
	public static double latitude = 0;
	public static double longitude = 0;
	public static double elevation = 0;
	
	final String timeZone = Controller.systemProperties.getProperty("TimeZone");
	
	public static Calendar sunrise = Calendar.getInstance(); // taskmanager will update this once per day
	public static Calendar sunset = Calendar.getInstance(); // taskmanager will update this once per day
	public static Calendar sunrise_tomorrow = Calendar.getInstance(); // taskmanager will update this once per day
	public static Calendar sunset_tomorrow = Calendar.getInstance(); // taskmanager will update this once per day
	public static double etoDefault = 0;
	
	public static Measurements measurements;

	public static boolean LCDActiveFlag = false;
	public static boolean LCDErrorFlag = false;
	public static String LCDMessage = "";

	private static final long serialVersionUID = 1L;

	public static boolean shutdown = false;
	public static Calendar currentDate = Calendar.getInstance();

	/**
	 * @see Controller#init(ServletConfig)
	 */
	@Override
	public void init(ServletConfig config) throws ServletException {
		try {
			systemProperties.load(new FileInputStream("ControllerConfig.properties"));
		} catch (IOException e) {
			e.printStackTrace();
			System.exit(1);
		}
		controllerConfig = new ControllerConfig();
		controllerConfig.setCurrentLimit(Integer.valueOf(systemProperties.getProperty("currentLimit").trim()));
		controllerConfig.setFlowLimit(Integer.valueOf(systemProperties.getProperty("flowLimit").trim()));

		// ******************************
		// Initialize the hardware GPIO
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "Controller.Initialize", "Controller Starting Version: 2.00.00");
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "Controller.Initialize", "Initializing Hardware GPIO");
		HardwareManager.initialize();
		LCD.initializeDisplay();

		messageHistory = new MessageList();
		messageHistory.initialize();

		zoneList = new ZoneList();
		String zoneFile = systemProperties.getProperty("zoneList");
		if (zoneFile == null) {
			Logger.logEvent(Codes.LOGLEVEL_SEVERE, "Controller.Initialize", "File definition for 'zoneList', not found in ControllerConfig.properties");
			System.exit(1);
		}
		zoneList.initialize(zoneFile);

		zoneHistoryList = new ZoneHistoryList();
		String zoneHistoryFile = systemProperties.getProperty("zoneHistoryList");
		if (zoneHistoryFile == null) {
			Logger.logEvent(Codes.LOGLEVEL_SEVERE, "Controller.Initialize", "File definition for 'zoneHistoryList', not found in ControllerConfig.properties");
			System.exit(1);
		}
		zoneHistoryList.initialize(zoneHistoryFile);

		
		jobList = new JobList();
		String jobFile = systemProperties.getProperty("jobList");
		if (jobFile == null) {
			Logger.logEvent(Codes.LOGLEVEL_SEVERE, "Controller.Initialize",	"File definition for 'jobList', not found in ControllerConfig.properties");
			System.exit(1);
		}
		jobList.initialize(jobFile);

		scheduleList = new ScheduleList();
		String scheduleFile = systemProperties.getProperty("scheduleList");
		if (scheduleFile == null) {
			Logger.logEvent(Codes.LOGLEVEL_SEVERE, "Controller.Initialize", "File definition for 'scheduleList', not found in ControllerConfig.properties");
			System.exit(1);
		}
		scheduleList.initialize(scheduleFile);

		taskList = new TaskList();
		String taskFile = systemProperties.getProperty("taskList");
		if (taskFile == null) {
			Logger.logEvent(Codes.LOGLEVEL_SEVERE, "Controller.Initialize", "File definition for 'taskList', not found in ControllerConfig.properties");
			System.exit(1);
		}
		taskList.initialize(taskFile);

		weatherDetail = new WeatherList();
		String weatherDetailFile = systemProperties.getProperty("weatherDetail");
		if (weatherDetailFile == null) {
			Logger.logEvent(Codes.LOGLEVEL_SEVERE, "Controller.Initialize", "File definition for 'weatherDetail', not found in ControllerConfig.properties");
			System.exit(1);
		}
		weatherDetail.initialize(weatherDetailFile);

		weatherSummary = new WeatherList();
		String weatherSummaryFile = systemProperties.getProperty("weatherSummary");
		if (weatherSummaryFile == null) {
			Logger.logEvent(Codes.LOGLEVEL_SEVERE, "Controller.Initialize", "File definition for 'weatherSummary', not found in ControllerConfig.properties");
			System.exit(1);
		}
		weatherSummary.initialize(weatherSummaryFile);

		// Load Default Weather Properties


		
		flowList = new FlowList();
		String flowFile  = systemProperties.getProperty("flowList");
		if (flowFile  == null) {
			Logger.logEvent(Codes.LOGLEVEL_SEVERE, "Controller.Initialize", "File definition for 'flowList', not found in ControllerConfig.properties");
			System.exit(1);
		}
		flowList.initialize(flowFile);
		
		measurements = new Measurements();

		// ******************************
		// Ensure the clock is up to date
		Calendar now = Calendar.getInstance();
		if (now.before(Codes.defaultDate())) {
			Logger.logEvent(Codes.LOGLEVEL_SEVERE, "Controller.Initialize", "Clock does appear to be set correctly.  Exiting");
			System.exit(1);
		}

		// Load the PRU C library
		if (Boolean.valueOf(systemProperties.getProperty("fs.enabled").trim())){
			System.loadLibrary("pru_pulse_width");
		}

		TaskManager taskManager = new TaskManager();
		Thread taskManagerThread = new Thread(taskManager);
		taskManagerThread.start();

		Watchdog watchdog = new Watchdog();
		Thread watchdogThread = new Thread(watchdog);
		watchdogThread.start();
	}

	@Override
	public void destroy() {
		// TODO Auto-generated method stub
		shutdown = true;
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("application/json");
		response.setHeader("Access-Control-Allow-Origin", "*");
		response.setHeader("Cache-Control", "no-cache");
		PrintWriter out = response.getWriter();
		String reqAction = request.getParameter("action");
		if (reqAction == null) {
			return;
		}

		ObjectMapper mapper = new ObjectMapper();
		int exitCode = 0;

		switch (reqAction) {
		case "getTaskList":
			out.println(mapper.writeValueAsString(taskList));
			break;

		case "getZoneList":
			out.println(mapper.writeValueAsString(zoneList));
			break;

		case "getWeatherDetail":
			out.println(mapper.writeValueAsString(weatherDetail));
			break;
		
		case "getWeatherSummary":
			out.println(mapper.writeValueAsString(weatherSummary));
			break;
		
		case "getScheduleList":
			out.println(mapper.writeValueAsString(scheduleList));
			break;

		case "getJobList":
			out.println(mapper.writeValueAsString(jobList));
			break;
			
		case "getflowList":
			out.println(mapper.writeValueAsString(flowList));
			break;
			
		//case "getMeasurements":
		case "getMetrics":
			out.println(mapper.writeValueAsString(measurements));
			break;
		
		case "getControllerConfig":
			out.println(mapper.writeValueAsString(controllerConfig));
			break;
			
		case "getCode":
			out.println(mapper.writeValueAsString(jobList));
			break;
			
		case "getLog":
			out.println(osCommands.tailLog());
			break;
			
		case "cancelTask":
			String taskID = request.getParameter("taskID");
			Logger.logEvent(Codes.LOGLEVEL_CONFIG, "Controller.cancelTask", "Canceling task:" + taskID);
			int iTaskID = validateID(taskID);
			if (iTaskID > 0) {
				int taskIndex = taskList.getTaskIndexByID(iTaskID);
				Task task = taskList.getTaskByIndex(taskIndex);
				task.setStatus(Codes.TASK_CANCELING);
				taskList.updateTask(taskIndex, task);
				out.print(Codes.getJSONforID(Codes.SUCCESS));
			} else {
				out.print(Codes.getJSONforID(Codes.TASK_INVALID_TASKID));
			}
			break;

		case "startZone":
			String zoneID = request.getParameter("zoneID");
			Logger.logEvent(Codes.LOGLEVEL_CONFIG, "Controller.StartZone", "Starting Zone:" + zoneID);
			int iZoneID = validateID(zoneID);
			if (iZoneID > 0) {
				exitCode = ZoneManager.startZone(iZoneID);
				out.print(Codes.getJSONforID(exitCode));
			} else {
				out.print(Codes.getJSONforID(Codes.ZONE_INVALID_ZONEID));
			}
			break;

		case "stopZone":
			String zoneID2 = request.getParameter("zoneID");
			Logger.logEvent(Codes.LOGLEVEL_CONFIG, "Controller.StopZone", "Stopping Zone:" + zoneID2);
			int iZoneID2 = validateID(zoneID2);
			if (iZoneID2 > 0) {
				exitCode = ZoneManager.stopZone(iZoneID2);
				out.print(Codes.getJSONforID(exitCode));
			} else {
				out.print(Codes.getJSONforID(Codes.ZONE_INVALID_ZONEID));
			}
			break;

		case "forceSchedule":
			String scheduleID = request.getParameter("scheduleID");
			Logger.logEvent(Codes.LOGLEVEL_CONFIG, "Controller.ForceRunSchedule", "Running Schedule:" + scheduleID);
			int iScheduleID = validateID(scheduleID);
			if (iScheduleID > 0) {
				Calendar forcedEndDate = Calendar.getInstance();
				forcedEndDate.roll(Calendar.DATE, 1);
				TaskBuilder.runJobsFromSchedule(iScheduleID, forcedEndDate);
				out.print(Codes.getJSONforID(Codes.SUCCESS));
			} else {
				out.print(Codes.getJSONforID(Codes.SCHEDULE_INVALID_SCHEDULEID));
			}
			break;
			
		case "toggleEnableSchedule":
			String scheduleID2 = request.getParameter("scheduleID");
			Logger.logEvent(Codes.LOGLEVEL_CONFIG, "Controller.ToggleSCheduleEnable", "ScheduleID:" + scheduleID2);
			int iScheduleID2 = validateID(scheduleID2);
			if (iScheduleID2 > 0) {
				scheduleList.getScheduleByID(iScheduleID2)
						.setEnabled(!scheduleList.getScheduleByID(iScheduleID2).getEnabled());
				out.print(Codes.getJSONforID(Codes.SUCCESS));
			} else {
				out.print(Codes.getJSONforID(Codes.SCHEDULE_INVALID_SCHEDULEID));
			}
			break;
			
		case "calibrate":
			CalibrateZones.calibrate();
			break;
			
		default:
			Logger.logEvent(Codes.LOGLEVEL_CONFIG, "Controller.DoGet", "Unknown Request recieved:'" +  reqAction + "'" );
		}
		out.close();
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("application/xml");
		response.setHeader("Access-Control-Allow-Origin", "*");
		response.setHeader("Cache-Control", "no-cache");

		PrintWriter out = response.getWriter();

		String reqAction = request.getParameter("action");
		if (reqAction == null) {
			return;
		}
		try {
			JAXBContext jaxbContext;
			switch (reqAction) {
			case "updateZone":
				Logger.logEvent(Codes.LOGLEVEL_CONFIG, "Controller.updateZone", "Updating Zone");
				jaxbContext = JAXBContext.newInstance(Zone.class);
				Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
				Zone zone = (Zone) unmarshaller.unmarshal(request.getInputStream());
				int zoneIndex = zoneList.getIndexForID(zone.getID());
				if (zoneIndex < 999999) {
					zoneList.updateZone(zoneIndex, zone);
					out.print("Success");
				} else {
					Logger.logEvent(Codes.LOGLEVEL_CONFIG, "Controller.updateZone",
							"Error: Failed to update zone:" + zone.getID() + ". Error:" + zoneIndex);
					out.print("Error: Failed to update zone:" + zone.getID() + ". Error:" + zoneIndex);
				}
				break;

			case "createZone":
				Logger.logEvent(Codes.LOGLEVEL_CONFIG, "Controller.createZone", "Creating default Zone");
				int newID = zoneList.createZone();
				out.print(newID);
				break;

			case "deleteZone":
				Logger.logEvent(Codes.LOGLEVEL_CONFIG, "Controller.deleteZone", "Deleting Zone");
				String sZoneID = request.getParameter("zoneID");
				if (sZoneID == null) {
					Logger.logEvent(Codes.LOGLEVEL_CONFIG, "Controller.deleteZone", "Error: ZoneID is null.");
					out.print("Error: ZoneID is null.");
					break;
				}
				int zoneID = Integer.valueOf(sZoneID);
				if (zoneID == 0 || zoneID > 999999) {
					Logger.logEvent(Codes.LOGLEVEL_CONFIG, "Controller.deleteZone",
							"Error: Invalid ZoneID specfied. zoneID:" + sZoneID);
					out.print("Error: Invalid ZoneID specfied.");
					break;
				}
				int zoneIndex1 = zoneList.getIndexForID(zoneID);
				if (zoneIndex1 < 999999) {
					zoneList.removeZone(zoneIndex1);
					out.print("Success");
				} else {
					Logger.logEvent(Codes.LOGLEVEL_CONFIG, "Controller.DeleteZone",
							"Error: Zone does not exist zone:" + zoneID);
					out.print("Error: Zone does not exist zone:" + zoneID);
				}
				break;
			}
		} catch (JAXBException e) {
			e.printStackTrace();
		}
		out.close();
	}

	private int validateID(String _ID) {
		if (_ID == null) {
			Logger.logEvent(Codes.LOGLEVEL_WARNING, "Controller.ValidateID", "Error!, ID is null");
			return 0;
		}
		int iID = Integer.valueOf(_ID);
		if (iID == 0 || iID > 999999) {
			Logger.logEvent(Codes.LOGLEVEL_WARNING, "Controller.ValidateID", "Error!, ID is invalid");
			return 0;
		}
		return iID;
	}

}
