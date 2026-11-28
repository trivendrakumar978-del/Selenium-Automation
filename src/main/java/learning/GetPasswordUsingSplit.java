package learning;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class GetPasswordUsingSplit {

    public static void main(String[] args) throws InterruptedException {

      // Set the path to chromedriver.exe
    	System.setProperty("webdriver.chrome.driver", "C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        // Launch browser
       WebDriver driver = new ChromeDriver();
   	
    	
                                       //IN FIREFOX DRIVER //
    	
    	
//        System.setProperty("Webdriver.gecko.driver", "C:\\Users\\devpr\\Downloads\\geckodriver-v0.36.0-win64\\geckodriver.exe");
//        ;
//
//                // Create an instance of FirefoxDriver (opens Firefox browser)
//                WebDriver driver = new FirefoxDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
         String pass =  getPassword(driver);
         System.out.println(pass);
        // Navigate to the website
      driver.get("https://rahulshettyacademy.com/locatorspractice/");

       
        // Perform login
//        String password="rahulshettyacademy";
        driver.findElement(By.id("inputUsername")).sendKeys("rahul");
        driver.findElement(By.name("inputPassword")).sendKeys(pass);
        driver.findElement(By.className("signInBtn")).click();

        // Print confirmation message
        Thread.sleep(2000);
        String message = driver.findElement(By.tagName("p")).getText();
        System.out.println("Login message: " + message);

        // Logout
        driver.findElement(By.cssSelector(".logout-btn")).click();
        driver.quit();
        

    }

     // Method that gets and returns the password using split()
    public static String getPassword(WebDriver driver) throws InterruptedException {
   
    	 driver.get("https://rahulshettyacademy.com/locatorspractice/");
    	Thread.sleep(1000);
       driver.findElement(By.linkText("Forgot your password?")).click();
        Thread.sleep(2000);
        driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
        Thread.sleep(2000);
        String message = driver.findElement(By.cssSelector("form p")).getText(); // e.g. "Please use temporary password 'rahulshettyacademy' to Login."
        String password = message.split("'")[1]; // Extract the word between single quotes
        return password;
   }
}
