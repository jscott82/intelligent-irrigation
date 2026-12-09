import java.text.SimpleDateFormat;
import java.util.Calendar;

public class CGHCVB {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		SimpleDateFormat DAYONLY_DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");
		
		Calendar td = Calendar.getInstance();
		td.set(Calendar.MONTH, 0);
		td.set(Calendar.DAY_OF_MONTH,10);
		td.add(Calendar.DAY_OF_YEAR, -10);
		System.out.println(DAYONLY_DATE_FORMAT.format(td.getTime()));
	}

}
