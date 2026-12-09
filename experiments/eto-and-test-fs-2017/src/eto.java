
public class eto {
	public static void main(String[] args) {
		System.out.println(calcETO());
	}
	
	public static double calcETO(){
		
		double n = 16.1; // Hours of full sunshine (hours) 
		double windSpeed = 10; // Windspeed (km/h)
		double Tminf = 18; // Min Temp for the day
		double Tmaxf = 30; // Max Temp for the day
		double RHmin = 20; // Min Relative Humidity 
		double RHmax = 40; // Max Relative Humidity
		double latitude = 35; // Latitude
		double elevation = 206; // Elevation
		double day = 187; // Day of the year
		
		// Step 1: Mean daily temperature
		double Tmin = Tminf;  
		double Tmax = Tmaxf;  
		double Tmean = (Tmax + Tmin) /2;
		System.out.println("Tmean=" + Tmean);
		
		// Step 2: Mean daily solar radiation (Rs)

		// Step 3: Wind speed (u2)
		double u2 = windSpeed * (4.87/(Math.log(67.8 * 10 - 5.42))) * 1000 / 60 / 60;
		System.out.println("u2=" + u2);
		
		// Step 4: Slope of saturation vapor pressure curve ({delta})
		double delta = 4098*(0.6108 * Math.exp((17.27 * Tmean)/(Tmean + 237.3))) / Math.pow(Tmean + 237.3,2);
		System.out.println("delta=" + delta);
		
		// Step 5: Atmospheric Pressure (P)
		double P = 101.3 * Math.pow((293 - 0.0065 * elevation) / 293, 5.26);
		System.out.println("P=" + P);
		
		// Step 6: Psychrometric constant ({gamma})
		double gamma = .000665 * P;
		System.out.println("gamma=" + gamma);
		
		// Step 7: Delta Term (DT) (auxiliary calculation for Radiation Term)
		// To Do - Revisit this calc
		double DT = 1 + 0.34 * u2;
		System.out.println("DT=" + DT);

		// Step 8: Psi Term (PT) (auxiliary calculation for Wind Term)
		// To Do - Revisit this calc
		double PT = delta/(delta + gamma * DT);
		double PT1 = gamma / (delta + gamma * DT);
		System.out.println("PT=" + PT);

		// Step 9: Temperature Term (TT) (auxiliary calculation for Wind Term)
		double TT = 900 / (Tmean + 273) * u2;
		System.out.println("TT=" + TT);
		
		// Step 10: Mean saturation vapor pressure derived from air temperature(es)
		double EStmax = 0.6108 * Math.exp((17.27 * Tmax) / (Tmax + 237.3));
		double EStmin = 0.6108 * Math.exp((17.27 * Tmin) / (Tmin + 237.3));
		double es = (EStmax + EStmin) / 2;
		System.out.println("es=" + es);

		// Step 11: Actual vapor pressure (ea) derived from relative humidity
		double ea = ((EStmin * RHmax/100) + (EStmax * RHmin/100))/2;
		double VPdef = es - ea;
		System.out.println("VPdef=" + VPdef);

		// Step 12: The inverse relative distance Earth-Sun (dr) and solar declination (d)
		double dr = 1 + 0.033 * Math.cos((2 * Math.PI / 365) * day);
		double d = 0.409 * Math.sin(2 * Math.PI * day/365 - 1.39);
		System.out.println("dr=" + dr);
		System.out.println("d=" + d);

		//Step 13: Conversion of latitude ({phi}) in degrees to radians
		// TO Do: Revist this calc
		double phi = (Math.PI/180) * latitude;
		System.out.println("phi=" + phi);

		// Step 14: Sunset hour angle ({omega}s)
		double Ws = Math.acos(-Math.tan(phi) * Math.tan(d));
		System.out.println("Ws=" + Ws);
		
		// Hours of daylight
		double N = (24 / Math.PI) * Ws;
		System.out.println("N=" + N);

		// Step 15: Extraterrestrial radiation (Ra)
		double Ra =(24 * 60 / Math.PI) * 0.082 * dr * (Ws * Math.sin(phi) * Math.sin(d) + Math.cos(phi) * Math.cos(d) * Math.sin(Ws));
		System.out.println("Ra=" + Ra);
		
		// Step 16: Clear sky solar radiation (Rso)
		double Rso = (0.75 + elevation * .00002) * Ra;
		System.out.println("Rso=" + Rso);
		
		// ****************************************************************
		// Alternative net solar radiation (Rs)
		// ****************************************************************
		double as = .25;
		double bs = .5;
		double nn = n/N; // % relative sunshire duration (part of the day with full sun)
		double Rs = (as + bs * nn) * Ra;
		System.out.println("Rs=" + Rs);
		
		//Net Solar radiation (Rns)
		double Rns = (1-.23) * Rs;
		System.out.println("Rns=" + Rns);
		
		// Conversions temps to Kelvin
		Tmax = Tmax + 273.16;
		Tmin = Tmin + 273.16;
		
		// Net Longwave radiation Rnl 
		double sbConstant = Math.pow(10, -9) * 4.903;
		double x1 = (Math.pow(294.7, 4) + Math.pow(Tmin, 4)) / 2;
		double x2 = .34 - .14 * Math.sqrt(ea);
		double x3 = (1.35 * (Rs / Rso)) - .35;
		double Rnl = sbConstant * x1 * x2 * x3;
		System.out.println("Rnl=" + Rnl);
		// ****************************************************************
		
		// ****************************************************************
		// Original net solar radiation (Rs)
		// ****************************************************************
		// Step 17: Net solar or net shortwave radiation (Rns)
		/*
		double Rss = n/Rso;
		double Rns = .77 * n;
		System.out.println("Rns=" + Rns);
		
		// Step 18: Net outgoing long wave solar radiation (Rnl)
		double temp4 =(0.000000004903 * Math.pow(Tmax + 273.16, 4) + 0.000000004903 * Math.pow(Tmin + 273.16, 4)) / 2;
		double eas = (0.34 - 0.14 * Math.sqrt(ea));
		double rssx = (1.35 * Rss - 0.35);
		double Rnl = rssx * eas * temp4;
		System.out.println("Rnl=" + Rnl);
		*/
		// ****************************************************************
		
		// Step 19: Net radiation (Rn)
		double Rn = Rns - Rnl;
		double evaporation = .408 * Rn;
		//System.out.println("Rn=" + Rn);
		
		// Final Step: Overall ETo equation
		return ((evaporation * PT) + (PT1 * TT * VPdef));
		//return ((PT) + (PT1 * TT * VPdef));
	}
}
