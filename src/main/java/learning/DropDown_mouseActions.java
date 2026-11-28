package learning;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class DropDown_mouseActions {
    public static void main(String[] args) {
        Logger logger = LogManager.getLogger(DropDown_mouseActions.class);

        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            driver.get("http://www.greenstechnologys.com/");
            logger.info("Navigated to Greens Technology website");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement courses = wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.linkText("COURSES")));

            Actions actions = new Actions(driver);
            actions.moveToElement(courses).perform();
            logger.info("Hovered over 'COURSES' menu");

            WebElement devOpsTraining = wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.xpath("//span[text()='DevOps Training']")));

            actions.click(devOpsTraining).perform();
           System.out.println(driver.getCurrentUrl());
            logger.info("Clicked on 'DevOps Training'");
            
            
            TakesScreenshot tk=(TakesScreenshot)driver;
          File source=  tk.getScreenshotAs(OutputType.FILE);
          File des=new File("C:\\Users\\devpr\\eclipse-workspace\\SeleniumLearning\\ScreenShots\\DropDown.png");
          FileUtils.copyFile(source, des);
          
          

        } catch (Exception e) {
            logger.error("An error occurred during dropdown/mouse actions", e);
        } finally {
            driver.quit();
            logger.info("Browser closed");
        }
    }
}
