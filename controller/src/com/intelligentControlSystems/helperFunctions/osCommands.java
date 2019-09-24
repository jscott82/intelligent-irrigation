package com.intelligentControlSystems.helperFunctions;

import java.io.BufferedReader;
import java.io.InputStreamReader;

import com.intelligentControlSystems.dataTypes.Codes;

public class osCommands {
	public static String tailLog() {
		StringBuffer output = new StringBuffer();
		Process p;
		try {
			p = Runtime.getRuntime().exec("tail -100 catalina.out");
			p.waitFor();
			BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));
            String line = "";
			while ((line = reader.readLine()) != null) {
				output.append(line + "\n");
			}
		} catch (Exception e) {
			Logger.logEvent(Codes.LOGLEVEL_WARNING, "osCommands.tailLog", "'tail -100 catalina.out' failed" );
		}
		return output.toString();
	}
}
