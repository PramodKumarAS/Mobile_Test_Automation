package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.cdimascio.dotenv.Dotenv;

public class ConfigReader {

	public static JsonNode getDataFromJson(String fileName) throws IOException {
		ObjectMapper mapper = new ObjectMapper();
		JsonNode data = mapper.readTree(new File("src/test/resources/testdata/" + fileName));
		
		return data;
	}
	
	public static Properties getDataFromProperties(String fileName) throws IOException {
		Properties properties = new Properties();
		FileInputStream is = new FileInputStream(new File("src/test/resources/config/" + fileName));
		properties.load(is);
		
		return properties;
	}
	
	public static String get(String key) {
        // 1. Maven / JVM: -DUDID=...		
		String value = System.getProperty(key);
		
		//2.CI/OS/IDE Env variables
		if(value==null || value.isBlank()) {
			value = System.getenv(key);
		}
		
		//3.Local .env fallback 
		if(value==null || value.isBlank()) {
			value = Dotenv.load().get(key);
		}
		
		if(value==null || value.isBlank()) {
			throw new IllegalStateException("Missing required configuaration : "+key);
		}
		
		return value;
	}
}
