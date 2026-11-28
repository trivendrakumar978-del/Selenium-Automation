package learning;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Chrome_Testing {
    public static void main(String[] args) {
        // Set the correct path to chromedriver.exe
       // System.setProperty("webdriver.chrome.driver", "C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
WebDriverManager.chromedriver().setup();
        // Create an instance of ChromeDriver
        WebDriver driver = new ChromeDriver();

        // Open a website
        driver.get("https://www.google.com");
        String title=driver.getTitle();

        // Print page title
        System.out.println("Page Title: " + title);

      
        // Close browser
        driver.quit();  // or use driver.close();
    }
}
