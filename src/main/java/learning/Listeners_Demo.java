package learning;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;



public class Listeners_Demo {
	@Test
	public void loginverification()
	{
	WebDriverManager.chromedriver().setup();
	WebDriver driver =new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.findElement(By.cssSelector("input[placeholder='Username']")).sendKeys("Admin");
	driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	//verify webpage title
	Assert.assertEquals(driver.getTitle(),"OrangeHRM");
	
			
}
	@Test
	public void testfail()
	{
		System.out.println("failed test case.");
		Assert.assertTrue(false);
		
		
		 
	}
	@Test
	public void testSkipped()
	{
		System.out.println("Skipped test case.");
		throw new SkipException("skip exception throw...");
	}	
}