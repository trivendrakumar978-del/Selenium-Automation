package learning;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

public class Java_ScriptExecutor2 {

    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver",
            "C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();

        // Open the page
        driver.get("https://www.w3schools.com/html/");

        // Wait for the target element
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement targetElement = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Try it Yourself »']")));

        // Scroll to it
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", targetElement);

        // Wait to observe
        Thread.sleep(3000);

        // driver.quit(); // optional, or comment this for debugging
    }
}
