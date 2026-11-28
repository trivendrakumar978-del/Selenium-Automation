package learning;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators_testing {

	public static void main(String[] args) {
		
		// Set the correct path to chromedriver.exe
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        // Create an instance of ChromeDriver
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        // Open a website
        driver.get("https://rahulshettyacademy.com/locatorspractice/");
        //print website title:
        System.out.println("page Title:"+  driver.getTitle());
        driver.findElement(By.id("inputUsername")).sendKeys("rahulshetty");
        driver.findElement(By.name("inputPassword")).sendKeys("rahulselenium");
        driver.findElement(By.className("signInBtn")).click();
        //find login errors:
      String loginMessage =(driver.findElement(By.cssSelector("p.error")).getText());
      //print login message:
       System.out.println("Error:" + loginMessage);
        // Print page title
        //System.out.println("Page Title: " + driver.getTitle());

        // Close browser
        //driver.quit();  // or use driver.close();
    }


	}


