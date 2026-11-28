package learning;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
public class Windowhandles {

	public static void main(String[] args) {
		 System.setProperty("webdriver.chrome.driver",
	                "C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

	        WebDriver driver = new ChromeDriver();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	        Logger logger =LogManager.getLogger(Windowhandles.class);
driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");

logger.info("webPage Url opened successfully");

logger.info("Title of web Page:  "+driver.getTitle());
WebElement button1=driver.findElement(By.id("newWindowBtn"));
Actions a=new Actions(driver);
a.moveToElement(button1).click().perform();
String newWindowId1=driver.getWindowHandle();
System.out.println("new window Id1:"+newWindowId1);
WebElement button3=driver.findElement(By.id("newWindowsBtn"));
a.moveToElement(button3).click().perform();
String newWindowId3=driver.getWindowHandle();
System.out.println("new window Id3:"+newWindowId3);
//logger info();



	}

}
