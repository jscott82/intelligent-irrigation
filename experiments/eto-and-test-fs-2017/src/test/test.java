package test;

import java.util.Calendar;

import com.intelligentControlSystems.Controller;

public class test {

	public static void main(String[] args) {
		                                                   //smtwtfs
		System.out.println("Interval : " + getNextInterval ("xx_____", true));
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
}
