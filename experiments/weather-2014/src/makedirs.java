import java.io.File;


public class makedirs {

	public static void main(String[] args) {
		new File("C:\\sys\\class\\gpio\\test").mkdir();
		for (int i=0;i<100;i++){
			String s = "C:\\sys\\class\\gpio\\gpio" + String.valueOf(i);
			new File(s).mkdir();
		}
	}

}
