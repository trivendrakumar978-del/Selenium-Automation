package learning;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Microsoft_Edge_Testing {
    public static void main(String[] args) {
        // Set the path to EdgeDriver
        System.setProperty("Webdriver.edge.driver", "C:\\Users\\devpr\\Downloads\\msedgedriver.exe");

        // Create EdgeDriver instance
        WebDriver driver = new EdgeDriver();

        // Open a website
        driver.get("https://rahulshettyacademy.com");

        // Print title
        System.out.println("Title: " + driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        // Close the browser
        driver.quit();
    }
}
