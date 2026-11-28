package learning;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import java.io.File;
import org.apache.commons.io.FileUtils;

public class ScreenShot_Element {
    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.ilovepdf.com/pdf_to_word");

        // Locate element
        WebElement logo = driver.findElement(By.xpath("//a[@id='pickfiles']"));

        // Take element screenshot
        File src = logo.getScreenshotAs(OutputType.FILE);
        File des=new File("C:\\Users\\devpr\\eclipse-workspace\\SeleniumLearning\\ScreenShots\\ScreenShot_Element.png");
        FileUtils.copyFile(src, des);

        driver.quit();
    }
}
