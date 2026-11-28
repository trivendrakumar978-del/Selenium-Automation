package learning;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Java_ScriptExecutor1 {

    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();

        driver.get("https://www.w3schools.com/");


        // Typecast WebDriver to JavascriptExecutor
        JavascriptExecutor j = (JavascriptExecutor) driver;

        // Scroll Down 12 times
        int i;
        for(i=0;i<12;i++) {
        j.executeScript("window.scrollBy(0,50);");
        Thread.sleep(1000);
        }

        // Scroll Up 10 times
        for(i=0;i<10;i++) {
        j.executeScript("window.scrollBy(0,-50);");
        Thread.sleep(1000);
        }
        Thread.sleep(5000);
        // Optional: close browser
        driver.quit();
    }
}
