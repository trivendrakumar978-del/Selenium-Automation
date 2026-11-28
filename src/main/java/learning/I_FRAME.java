package learning;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class I_FRAME {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		Logger logger = LogManager.getLogger(I_FRAME.class);
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();

//To find numbers of iframe present in webpage
		System.out.println(driver.findElements(By.tagName("frame")).size());
//Switch to first frame by its src attribute
		driver.switchTo().frame(0);
		logger.info("frame1");

		// Switch to frame_2 directly by locator
		driver.switchTo().frame("mytext2");
		logger.info("frame3");
		// Type into text box inside frame_2
		driver.findElement(By.name("mytext2")).sendKeys("Hello Frame 2");

		// Go back to main page
		driver.switchTo().defaultContent();

		driver.close();
	}

}
