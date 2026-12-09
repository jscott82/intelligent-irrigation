import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
public class MakeFS {
	public static void main(String[] args) {
		//copied from hardware manager
		String analogBaseDir = "c:/sys/bus/iio/devices/iio.device0";
		String[] inPortList = { 
				"46" // tbd | P8.16 | gpio1[14]
		};
		String[] outPortList = { 
				"66", // NC
				"27", // zone1
				"65", // zone2
				"22", // zone3
				"61", // zone4
				"66", // GND
				"86", // zone5
				"88", // zone6
				"87", // zone7
				"89", // zone8
				"66", // GND
				"10", // zone9
				"11", // zone10
				"9", // zone_11
				"81", // zone_12
				"66", // GND
				"8", // zone_13
				"80", // zone_14
				"78", // zone_15
				"79", // zone_16
				"66", // GND
				"76", // zone_17
				"77", // zone_18
				"74", // zone_19
				"75", // zone_20
				"66", // GND
				"72", // zone_21
				"73", // zone_22
				"70", // zone_23
				"71", // zone_24
				"47", // lcd(internal)
				"26", // lcd(internal)
				"23", // lcd(internal)
				"44", // lcd(internal)
				"45", // lcd(internal)
				"68", // lcd(internal)
				"69", // TBD
				"67", // TBD
				"66" // TBD
		};

		// c:\\sys\\class\\gpio\\gpio74\value
		for (String oport: outPortList){
			CreateDir("c:/sys/class/gpio/gpio" + oport);
			String value = "0";
			String direction="out";
	        try {
	        	Files.write(Paths.get("C:/sys/class/gpio/gpio" + oport + "/value"), value.getBytes());
	        	Files.write(Paths.get("C:/sys/class/gpio/gpio" + oport + "/direction"), direction.getBytes());
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		for (String iport: inPortList){
			CreateDir("c:/sys/class/gpio/gpio" + iport);
			String ivalue = "21";
			String idirection="in";
	        try {
	        	Files.write(Paths.get("C:/sys/class/gpio/gpio" + iport + "/value"), ivalue.getBytes());
	        	Files.write(Paths.get("C:/sys/class/gpio/gpio" + iport + "/direction"), idirection.getBytes());
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		
		//"c:/sys/bus/iio/devices/iio:device0";
		CreateDir(analogBaseDir);
		for (int x=0; x<8; x++){
			String avalue="1024";
			try {
				Files.write(Paths.get(analogBaseDir + "/in_voltage" + x + "_raw"), avalue.getBytes());
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
	
	public static void CreateDir(String dirString) {
		File dir = new File(dirString);
		dir.setWritable(true); 
		boolean isDirectoryCreated = dir.mkdirs();
		if(isDirectoryCreated){
			System.out.println("Created:" + dirString);
		}
	}
}
