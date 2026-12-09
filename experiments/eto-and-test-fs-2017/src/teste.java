
public class teste {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		calculate (false, 16.1, 6.2,64,86,20,40,35,675,187);
	}
	public static void calculate(boolean metric, double n, double windSpeed, double Tmin, double Tmax, double RHmin, double RHmax , double latitude, double elevation , double day){
		// Convert to Metric
		if (!metric){
			windSpeed = windSpeed * 1.609344;
			Tmin = (Tmin - 32) * .5556;
			Tmax = (Tmax - 32) * .5556;
			elevation = elevation * 0.3048;
		}
		System.out.println("Metric:" + metric + " n:" + n + " windspeed:" +  windSpeed + " Tmin:" + Tmin + " Tmax:" + Tmax +" RHmin:" + RHmin + " RHmax:" + RHmax + " latitude:" + latitude + " elevation:" + elevation + " day:" +  day);
	}
}
