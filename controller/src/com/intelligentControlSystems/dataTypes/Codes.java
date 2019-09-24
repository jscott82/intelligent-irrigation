package com.intelligentControlSystems.dataTypes;

import java.text.SimpleDateFormat;
import java.util.Calendar;

public class Codes {

	public static final int LOGLEVEL_FINEST = 0;
	public static final int LOGLEVEL_FINER = 10;
	public static final int LOGLEVEL_FINE = 20;
	public static int LOGLEVEL_CONFIG = 30;
	public static final int LOGLEVEL_INFO = 40;
	public static final int LOGLEVEL_WARNING = 50;
	public static final int LOGLEVEL_SEVERE = 60;

	public static final int SUCCESS = 0;

	public static final int STATUS_CURRENT_TOO_LOW = 10;
	public static final int STATUS_CURRENT_ZERO_ERROR = 100;
	public static final int STATUS_CURRENT_MAX_EXCEEDED = 101;
	public static final int STATUS_CURRENT_TOO_HIGH = 102;
	public static final int STATUS_FLOW_TOO_LOW = 15;
	public static final int STATUS_FLOW_ZERO_ERROR = 150;
	public static final int STATUS_FLOW_MAX_EXCEEDED = 151;
	public static final int STATUS_FLOW_TOO_HIGH = 152;


	public static final int TASK_FORCED_END = 202;
	public static final int TASK_CANCELED = 203;
	public static final int TASK_CANCELING = 204;
	public static final int TASK_FAILED = 214;
	public static final int TASK_INVALID_TASKID = 215;
	public static final int TASK_PAUSED = 220;
	public static final int TASK_PENDING = 230;
	public static final int TASK_STARTING = 240;
	public static final int TASK_EXECUTING = 250;

	
	public static final int ZONE_RUNNING = 0;
	// Normal error, keep trying
	public static final int ZONE_INSUFFICIENT_CURRENT_CAPACITY = 30;
	public static final int ZONE_INSUFFICIENT_FLOW_CAPACITY = 31;
	public static final int ZONE_SOAKTIME_IN_EFFECT = 32;
	public static final int ZONE_ALREADY_RUNNING = 33;
	public static final int ZONE_ALREADY_STOPPED = 34;
	// Critical error, stop trying
	public static final int ZONE_NOT_ENABLED = 300;
	public static final int ZONE_WINDSPEED_TOO_HIGH = 301;
	public static final int ZONE_TEMP_TOO_LOW = 302;
	public static final int ZONE_INVALID_ZONEID = 303;
	public static final int ZONE_FAILED_TO_STOP = 304;
	
	public static final int JOB_TYPE_FIXED = 400;
	public static final int JOB_TYPE_AUTOMATED = 500;
	public static final int JOB_PRIORITY_HIGH = 999;
	
	public static final int SCHEDULE_INVALID_SCHEDULEID = 600;
	
	public static final	SimpleDateFormat DEFAULT_DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	public static final	SimpleDateFormat DAYONLY_DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");
	
	public static Calendar defaultDate(){
		Calendar x = Calendar.getInstance();
		x.setTimeInMillis(1388552400000l) ; //1388552400000l = 2014/01/01
		return x;
	}
	
	public static String getTextByID(int _id){
		switch (_id) {
		case SUCCESS:
			return("Success");
		case STATUS_CURRENT_TOO_LOW:
			return("CURRENT_TOO_LOW");
		case STATUS_CURRENT_ZERO_ERROR:
			return("CURRENT_ZERO");
		case STATUS_CURRENT_MAX_EXCEEDED:
			return("CURRENT_MAX_EXCEEDED");
		case STATUS_CURRENT_TOO_HIGH:
			return("CURRENT_TOO_HIGH");
		case STATUS_FLOW_TOO_LOW:
			return("FLOW_TOO_LOW");
		case STATUS_FLOW_ZERO_ERROR:
			return("FLOW_ZERO_ERROR");
		case STATUS_FLOW_MAX_EXCEEDED:
			return("FLOW_MAX_EXCEEDED");
		case STATUS_FLOW_TOO_HIGH:
			return("FLOW_TOO_HIGH");
		case TASK_EXECUTING:
			return("Running");
		case TASK_STARTING:
			return("Starting");
		case TASK_PAUSED:
			return("Paused");
		case TASK_PENDING:
			return("Pending");
		case TASK_FAILED:
			return("Failed");
		case TASK_FORCED_END:
			return("Forced_End");
		case TASK_CANCELED:
			return("Canceled");
		case TASK_CANCELING:
			return("CANCELING");
		case TASK_INVALID_TASKID:
			return ("TASK_INVALID_TASKID");
		case ZONE_INSUFFICIENT_CURRENT_CAPACITY:
			return("INSUFFICIENT_CURRENT_CAPACITY");
		case ZONE_INSUFFICIENT_FLOW_CAPACITY:
			return("INSUFFICIENT_FLOW_CAPACITY");
		case ZONE_SOAKTIME_IN_EFFECT:
			return("Soaking");
		case ZONE_ALREADY_STOPPED:
			return("ALREADY_STOPPED");
		case ZONE_ALREADY_RUNNING:
			return("ALREADY_RUNNING");
		case ZONE_NOT_ENABLED:
			return("NOT_ENABLED");
		case ZONE_WINDSPEED_TOO_HIGH:
			return("WINDSPEED");
		case ZONE_TEMP_TOO_LOW:
			return("TEMP");
		case ZONE_INVALID_ZONEID:
			return("INVALID_ZONEID");
		case JOB_TYPE_FIXED:
			return("JOB_TYPE_FIXED");
		case JOB_PRIORITY_HIGH:
			return("JOB_PRIORITY_HIGH");
		case SCHEDULE_INVALID_SCHEDULEID:
			return("SCHEDULE_INVALID_SCHEDULEID");
		default:
			return "Undefined";
		}
	}
	
	public static String getJSONforID(int _id){
		return "{\"Code\":" + _id + ",\"Text\":\"" + getTextByID(_id) +"\"}" ;
	}
	
}
