package com.intelligentControlSystems.helperFunctions;

import com.intelligentControlSystems.dataTypes.Codes;

public class eto {
	/**
	 * Calculate reference Evapotranspiration (ETo) using FAO Penman-Monteith method.
	 * 		http://www.fao.org/docrep/X0490E/x0490e08.htm
	 * 		http://edis.ifas.ufl.edu/pdffiles/ae/ae45900.pdf
	 * Where:
	 * units = Metric (default) or English
	 * n = Hours of full sunshine (hours) [16.1]
	 * windSpeed = Windspeed (km/h or mph) [10]
	 * Tmin = Min Temp for the day (Deg C or Deg F) [18]
	 * Tmax = Max Temp for the day (Deg C or Deg F) [30]
	 * RHmin = Min Relative Humidity (%) [20]
	 * RHmax = Max Relative Humidity (%) [40]
	 * latitude = Latitude (Decimal Degrees) [35]
	 * elevation Elevation (m or ft) [206]
	 * day = Day of the year (1-365) [187]
	 * [7.65]
	 */
	public double calculate(boolean metric, double n, double windSpeed, double Tmin, double Tmax, double RHmin, double RHmax , double latitude, double elevation , double day){
		// Convert to Metric if original units were metric
		if (!metric){
			windSpeed = windSpeed * 1.609344;
			Tmin = (Tmin - 32) * .5556;
			Tmax = (Tmax - 32) * .5556;
			elevation = elevation * 0.3048;
		}
		Logger.logEvent(Codes.LOGLEVEL_FINER, "eto.calculate", "Metric:" + metric + " n:" + n + " windspeed:" +  windSpeed + " Tmin:" + Tmin + " Tmax:" + Tmax +" RHmin:" + RHmin + " RHmax:" + RHmax + " latitude:" + latitude + " elevation:" + elevation + " day:" +  day);
		
		// Step 1: Mean daily temperature
			double Tmean = (Tmax + Tmin) /2;
			Logger.logEvent(Codes.LOGLEVEL_FINER, "eto.calculate", "Tmean=" + Tmean);
			
			// Step 2: Mean daily solar radiation (Rs)

			// Step 3: Wind speed (u2)
			double u2 = windSpeed * (4.87/(Math.log(67.8 * 10 - 5.42))) * 1000 / 60 / 60;
			Logger.logEvent(Codes.LOGLEVEL_FINER, "eto.calculate", "u2=" + u2);
			
			// Step 4: Slope of saturation vapor pressure curve ({delta})
			double delta = 4098*(0.6108 * Math.exp((17.27 * Tmean)/(Tmean + 237.3))) / Math.pow(Tmean + 237.3,2);
			Logger.logEvent(Codes.LOGLEVEL_FINER, "eto.calculate", "delta=" + delta);
			
			// Step 5: Atmospheric Pressure (P)
			double P = 101.3 * Math.pow((293 - 0.0065 * elevation) / 293, 5.26);
			Logger.logEvent(Codes.LOGLEVEL_FINER, "eto.calculate", "P=" + P);
			
			// Step 6: Psychrometric constant ({gamma})
			double gamma = .000665 * P;
			Logger.logEvent(Codes.LOGLEVEL_FINER, "eto.calculate", "gamma=" + gamma);
			
			// Step 7: Delta Term (DT) (auxiliary calculation for Radiation Term)
			// To Do - Revisit this calc
			double DT = 1 + 0.34 * u2;
			Logger.logEvent(Codes.LOGLEVEL_FINER, "eto.calculate", "DT=" + DT);

			// Step 8: Psi Term (PT) (auxiliary calculation for Wind Term)
			// To Do - Revisit this calc
			double PT = delta/(delta + gamma * DT);
			double PT1 = gamma / (delta + gamma * DT);
			Logger.logEvent(Codes.LOGLEVEL_FINER, "eto.calculate", "PT=" + PT);

			// Step 9: Temperature Term (TT) (auxiliary calculation for Wind Term)
			double TT = 900 / (Tmean + 273) * u2;
			Logger.logEvent(Codes.LOGLEVEL_FINER, "eto.calculate", "TT=" + TT);
			
			// Step 10: Mean saturation vapor pressure derived from air temperature(es)
			double EStmax = 0.6108 * Math.exp((17.27 * Tmax) / (Tmax + 237.3));
			double EStmin = 0.6108 * Math.exp((17.27 * Tmin) / (Tmin + 237.3));
			double es = (EStmax + EStmin) / 2;
			Logger.logEvent(Codes.LOGLEVEL_FINER, "eto.calculate", "es=" + es);

			// Step 11: Actual vapor pressure (ea) derived from relative humidity
			double ea = ((EStmin * RHmax/100) + (EStmax * RHmin/100))/2;
			double VPdef = es - ea;
			Logger.logEvent(Codes.LOGLEVEL_FINER, "eto.calculate", "VPdef=" + VPdef);

			// Step 12: The inverse relative distance Earth-Sun (dr) and solar declination (d)
			double dr = 1 + 0.033 * Math.cos((2 * Math.PI / 365) * day);
			double d = 0.409 * Math.sin(2 * Math.PI * day/365 - 1.39);
			Logger.logEvent(Codes.LOGLEVEL_FINER, "eto.calculate", "dr=" + dr);
			Logger.logEvent(Codes.LOGLEVEL_FINER, "eto.calculate", "d=" + d);

			//Step 13: Conversion of latitude ({phi}) in degrees to radians
			// TO Do: Revist this calc
			double phi = (Math.PI/180) * latitude;
			Logger.logEvent(Codes.LOGLEVEL_FINER, "eto.calculate", "phi=" + phi);

			// Step 14: Sunset hour angle ({omega}s)
			double Ws = Math.acos(-Math.tan(phi) * Math.tan(d));
			Logger.logEvent(Codes.LOGLEVEL_FINER, "eto.calculate", "Ws=" + Ws);
			
			// Hours of daylight
			double N = (24 / Math.PI) * Ws;
			Logger.logEvent(Codes.LOGLEVEL_FINER, "eto.calculate", "N=" + N);

			// Step 15: Extraterrestrial radiation (Ra)
			double Ra =(24 * 60 / Math.PI) * 0.082 * dr * (Ws * Math.sin(phi) * Math.sin(d) + Math.cos(phi) * Math.cos(d) * Math.sin(Ws));
			Logger.logEvent(Codes.LOGLEVEL_FINER, "eto.calculate", "Ra=" + Ra);
			
			// Step 16: Clear sky solar radiation (Rso)
			double Rso = (0.75 + elevation * .00002) * Ra;
			Logger.logEvent(Codes.LOGLEVEL_FINER, "eto.calculate", "Rso=" + Rso);
			
			// ****************************************************************
			// Alternative net solar radiation (Rs)
			// ****************************************************************
			double as = .25;
			double bs = .5;
			double nn = n/N; // % relative sunshire duration (part of the day with full sun)
			double Rs = (as + bs * nn) * Ra;
			Logger.logEvent(Codes.LOGLEVEL_FINER, "eto.calculate", "Rs=" + Rs);
			
			//Net Solar radiation (Rns)
			double Rns = (1-.23) * Rs;
			Logger.logEvent(Codes.LOGLEVEL_FINER, "eto.calculate", "Rns=" + Rns);
			
			// Conversions temps to Kelvin
			Tmax = Tmax + 273.16;
			Tmin = Tmin + 273.16;
			
			// Net Longwave radiation Rnl 
			double sbConstant = Math.pow(10, -9) * 4.903;
			double x1 = (Math.pow(294.7, 4) + Math.pow(Tmin, 4)) / 2;
			double x2 = .34 - .14 * Math.sqrt(ea);
			double x3 = (1.35 * (Rs / Rso)) - .35;
			double Rnl = sbConstant * x1 * x2 * x3;
			Logger.logEvent(Codes.LOGLEVEL_FINER, "eto.calculate", "Rnl=" + Rnl);
			// ****************************************************************
			
			// ****************************************************************
			// Original net solar radiation (Rs)
			// ****************************************************************
			// Step 17: Net solar or net shortwave radiation (Rns)
			/*
			double Rss = n/Rso;
			double Rns = .77 * n;
			Logger.logEvent(Codes.LOGLEVEL_FINER, "eto.calculate", "Rns=" + Rns);
			
			// Step 18: Net outgoing long wave solar radiation (Rnl)
			double temp4 =(0.000000004903 * Math.pow(Tmax + 273.16, 4) + 0.000000004903 * Math.pow(Tmin + 273.16, 4)) / 2;
			double eas = (0.34 - 0.14 * Math.sqrt(ea));
			double rssx = (1.35 * Rss - 0.35);
			double Rnl = rssx * eas * temp4;
			Logger.logEvent(Codes.LOGLEVEL_FINER, "eto.calculate", "Rnl=" + Rnl);
			*/
			// ****************************************************************
			
			// Step 19: Net radiation (Rn)
			double Rn = Rns - Rnl;
			double evaporation = .408 * Rn;
			//Logger.logEvent(Codes.LOGLEVEL_FINER, "eto.calculate", "Rn=" + Rn);
			
			// Final Step: Overall ETo equation
			return ((evaporation * PT) + (PT1 * TT * VPdef));
			//return ((PT) + (PT1 * TT * VPdef));
		}
}
