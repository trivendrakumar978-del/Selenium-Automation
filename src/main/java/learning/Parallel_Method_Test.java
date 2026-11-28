package learning;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Parallel_Method_Test {
	@Test
public void verifyTitle()
{
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.get("https://www.saucedemo.com/");
Assert.assertEquals(driver.getTitle(), "Swag Labs");	
//driver.quit();
	
}
	
		@Test
	public void verifylogo()
	{
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.saucedemo.com/");
	WebElement logo=driver.findElement(By.xpath("//div[@class='login_logo']"));
Assert.assertTrue(logo.isDisplayed());	
//driver.quit();
}
}