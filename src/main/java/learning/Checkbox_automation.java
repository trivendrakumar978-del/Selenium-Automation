package learning;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkbox_automation {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		System.out.println(driver.findElement(By.cssSelector(" #ctl00_mainContent_chk_friendsandfamily")).isSelected());
driver.findElement(By.cssSelector(" #ctl00_mainContent_chk_friendsandfamily")).click();
System.out.println(driver.findElement(By.cssSelector(" #ctl00_mainContent_chk_friendsandfamily")).isSelected());
System.out.println(driver.findElements(By.cssSelector("input[type='checkbox']")).size());
driver.quit();
	}
	
}
