package com.intelligentControlSystems.helperFunctions;

import com.intelligentControlSystems.Controller;

public class InitializeWeatherParameters {
	String etoN = Controller.systemProperties.getProperty("eto.default.n");
	String etoWs = Controller.systemProperties.getProperty("eto.default.windspeed");
	String etoTMin = Controller.systemProperties.getProperty("eto.default.Tmin");
	String etoTMax = Controller.systemProperties.getProperty("eto.default.Tmax");
	String etoRHMin = Controller.systemProperties.getProperty("eto.default.RHmin");
	String etorRHMx = Controller.systemProperties.getProperty("eto.default.RHmax");
	String etoDay = Controller.systemProperties.getProperty("eto.default.day");
	String latitude = Controller.systemProperties.getProperty("Latitude");
	String longitude = Controller.systemProperties.getProperty("Longitude");
	String elevation = Controller.systemProperties.getProperty("Elevation");
	final String timeZone = Controller.systemProperties.getProperty("TimeZone");
}
