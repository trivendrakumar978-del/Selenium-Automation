package demoBlazeTestCases;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import demoBlaze.Utilities.readPropertiesFile;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass1 {
	// Declare instance variables
	public static WebDriver driver;
	public static Logger logger;
	public static WebDriverWait wait;
	public static String username;
	public static String password;
	public static String url;

	@BeforeClass
	public void setup() {
		// Initialize logger here so it can be used anywhere
		logger = LogManager.getLogger(getClass());

		logger.info("===== Test Setup Started =====");

		readPropertiesFile prop = new readPropertiesFile();
		url = prop.getBaseUrl();
		username = prop.getusername();
		password = prop.getPassword();
		String browser = prop.getBrowser();

		logger.info("Browser from properties file: " + browser);
		logger.info("Base URL from properties file: " + url);
		logger.info("Username from properties file: " + username);

		// Browser selection
		switch (browser.toLowerCase()) {
		case "chrome":
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			logger.info("Chrome browser launched");
			break;
		case "firefox":
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
			logger.info("Firefox browser launched");
			break;
		case "msedge":
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			logger.info("Edge browser launched");
			break;
		default:
			throw new RuntimeException("Browser not supported: " + browser);
		}

		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		driver.get(url);
		logger.info("Navigated to URL: " + url);
String title=driver.getTitle();
logger.info("Page Title is:"+title);

		logger.info("===== Test Setup Completed =====");
	}
	public static boolean anyMatchIgnoreCase(List<String> sourceList, String... targets) {
	    for (String item : sourceList) {
	        for (String target : targets) {
	            if (item.equalsIgnoreCase(target)) {
	                return true;
	            }
	        }
	    }
	    return false;
	}

	
	
	


	public void captureScreenShot(WebDriver driver, String testName) throws IOException {
		TakesScreenshot tk = (TakesScreenshot) driver;
		File source = tk.getScreenshotAs(OutputType.FILE);
		File dest = new File(System.getProperty("user.dir") + "//Screenshots//" + testName + ".png");
		FileUtils.copyFile(source, dest);

	}

	@AfterClass
	public void teardown() {
		logger.info("===== Test Teardown Started =====");
		if (driver != null) {
			driver.quit();
			logger.info("Browser closed successfully");
		}
		logger.info("===== Test Teardown Completed =====");
	}
}
