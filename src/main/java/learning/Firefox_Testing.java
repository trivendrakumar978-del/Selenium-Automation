package learning;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Firefox_Testing {
    public static void main(String[] args) throws InterruptedException {
        // Set the path to your FirefoxDriver executable
    	System.setProperty("Webdriver.gecko.driver", "C:\\Users\\devpr\\Downloads\\geckodriver-v0.36.0-win64\\geckodriver.exe");
;

        // Create an instance of FirefoxDriver (opens Firefox browser)
        WebDriver driver = new FirefoxDriver();

        // Open a website
        driver.get("https://rahulshettyacademy.com");
       // driver.manage().window().maximize();
        driver.getTitle();
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        //Thread.sleep(5000);
        // Optional: close the browser after some delay or test completion
         driver.close();
         //driver.quit();
    }
}