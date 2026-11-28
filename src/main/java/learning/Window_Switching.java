package learning;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Window_Switching{

    public static void main(String[] args) throws InterruptedException {
    	WebDriverManager.chromedriver().setup();


        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        // Step 1: Open the page
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        // Step 2: Click link that opens a new window
        driver.findElement(By.id("openwindow")).click();

        // Step 3: Get window handles
        Set<String> windows = driver.getWindowHandles(); // [parentWindow, childWindow]
        Iterator<String> it = windows.iterator();//helps to move into each window

        String parentWindow = it.next();
        String childWindow = it.next();

        // Step 4: Switch to child window
        driver.switchTo().window(childWindow);
        System.out.println("Child window title: " + driver.getTitle());

        // You can add more actions on the new window here
        Thread.sleep(2000);

        // Step 5: Switch back to parent window
        driver.switchTo().window(parentWindow);
        System.out.println("Parent window title: " + driver.getTitle());

        driver.quit();
    }
}
