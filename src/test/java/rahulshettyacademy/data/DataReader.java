package rahulshettyacademy.data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataReader {
	
	public List<HashMap<String,String>> getJsonDataToMap() throws IOException {
		
		//reading the json to string 
		String jsonContent = FileUtils.readFileToString(new File (System.getProperty("user.dir")+"\\src\\test\\java\\rahulshettyacademy\\data\\PurchaseOrder.json"), StandardCharsets.UTF_8);
		
		//Convert string to HashMap (Jackson Databind - new dependency: added it from the mvnrepo website into pom.xml
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>(){});
		return data;
		
		//data stores {map, map1 } --> basically create HashMaps based on the number of indexes --> and put all the HashMaps in list and give it back
		
	}

}
