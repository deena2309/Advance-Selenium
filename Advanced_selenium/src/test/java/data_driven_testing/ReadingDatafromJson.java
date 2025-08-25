package data_driven_testing;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadingDatafromJson {

	public static void main(String[] args) throws IOException, ParseException
	{
		FileReader fir = new FileReader("./src\\test\\resources\\commondate1.json");
		JSONParser jsonparse = new JSONParser();
		Object javaobj = jsonparse.parse(fir);
		
		//convert java object into json object(downcasting)
		JSONObject obj = (JSONObject)javaobj;
		
		//read data using get()
		String BROWSER = obj.get("browser").toString();
		System.out.println(BROWSER);
	}

}
