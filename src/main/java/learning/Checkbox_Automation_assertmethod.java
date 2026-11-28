package learning;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Checkbox_Automation_assertmethod {

	public static void main(String[] args) {
		
			System.setProperty("webdriver.chrome.driver", "C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			WebDriver driver = new ChromeDriver();

			driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			Assert.assertFalse(driver.findElement(By.cssSelector(" #ctl00_mainContent_chk_friendsandfamily")).isSelected());
			
			driver.findElement(By.cssSelector(" #ctl00_mainContent_chk_friendsandfamily")).click();
	Assert.assertTrue(driver.findElement(By.cssSelector(" #ctl00_mainContent_chk_friendsandfamily")).isSelected());
	Assert.assertEquals(driver.findElements(By.cssSelector("input[type='checkbox']")).size(), 6);
	driver.quit();

	}

}
