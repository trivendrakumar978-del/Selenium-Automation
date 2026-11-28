package demoBlaze.Utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class readPropertiesFile {

	Properties properties;
	String path = "C:\\Users\\devpr\\eclipse-workspace\\SeleniumLearning\\Configuration\\config.properties";

	public readPropertiesFile() {
		properties = new Properties();
		try {
			FileInputStream fis = new FileInputStream(path);
			properties.load(fis);
		} catch (IOException e) {
			e.printStackTrace();
			throw new RuntimeException("Failed to load properties file.");
		}
	}

	public String getBaseUrl() {
		String value = properties.getProperty("baseUrl");
		if (value != null)
			return value;
		else
			throw new RuntimeException("baseUrl not specified in config file.");
	}

	public String getBrowser() {
		String value = properties.getProperty("browser");
		if (value != null)
			return value;
		else
			throw new RuntimeException("browser not specified in config file.");
	}

	public String getusername() {
		String username = properties.getProperty("username");
		if (username != null)
			return username;
		else
			throw new RuntimeException("username not specified in config file.");
	}

	public String getPassword() {
		String password = properties.getProperty("password");
		if (password != null)
			return password;
		else
			throw new RuntimeException("password not specified in config file.");
	}
}
