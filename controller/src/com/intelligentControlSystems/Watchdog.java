package com.intelligentControlSystems;

//import java.util.Calendar;
import java.util.Calendar;

import com.intelligentControlSystems.dataTypes.Codes;
import com.intelligentControlSystems.helperFunctions.Logger;

public class Watchdog implements Runnable {
		
	@Override
	public void run() {
		int timeout = 60000; //1 minute
		while(true){
			if( Calendar.getInstance().getTimeInMillis() - Controller.currentDate.getTimeInMillis() > timeout ){
				Logger.logEvent(Codes.LOGLEVEL_SEVERE, "WatchDog", "Runtime Metrics have not been updated.  It appears the taskmanager has hung.  Please check the logs and restart");
			}
			try {
				Thread.sleep(59000);
			} catch (InterruptedException e) {
				e.printStackTrace();
				System.exit(1);
			}
		}
	}
}
