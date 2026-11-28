package learning;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Assert_AssertEquals {

	
public static void main(String[] args) throws InterruptedException          {
	String name="rahul";
			
// Set the correct path to chromedriver.exe
System.setProperty("webdriver.chrome.driver", "C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
 // Create an instance of ChromeDriver
WebDriver driver = new ChromeDriver();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	        driver.get("https://rahulshettyacademy.com/locatorspractice/");
	       // driver.findElement(By.xpath("//button[normalize-space()='Go to Login']")).click();
	        driver.findElement(By.xpath("//input[@id='inputUsername']")).sendKeys(name);
	        driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("rahulshettyacademy");
	        driver.findElement(By.xpath("//button[normalize-space()='Sign In']")).click();
	        driver.manage().window().maximize();
	       // System.out.println( driver.findElement(By.xpath("//p[normalize-space()='You are  successfully logged in.']")).getText());
	       // OR
	        Thread.sleep(1000);
	      
	   
	      System.out.println( driver.findElement(By.tagName("p")).getText()); 
	      Assert.assertEquals(driver.findElement(By.tagName("p")).getText(), "You are successfully logged in.");
	      Thread.sleep(1000);
	      Assert.assertEquals(driver.findElement(By.tagName("h2")).getText(),  "Hello " + name+",");
	      //OR
	    //  Assert.assertEquals(driver.findElement(By.cssSelector("div[class='login-container'] h2")).getText(), "Hello " + name+",");
	   
	
	        Thread.sleep(1000);
	        
	        
	        driver.findElement(By.cssSelector(".logout-btn")).click();

	       
	        Thread.sleep(2000);
	        driver.quit();
	}

}
