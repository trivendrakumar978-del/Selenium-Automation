package learning;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FileUploadUsing_RobotClass {
    public static void main(String[] args) throws AWTException, InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.ilovepdf.com/pdf_to_word"); // Example site with custom upload

        // Click the upload button (opens OS file dialog)
        driver.findElement(By.xpath("//span[text()='Select PDF file']")).click();

        // Absolute file path (must be correct and exist)
        String filePath = "C:\\Users\\devpr\\OneDrive\\Pictures\\Screenshots 1\\13.08.2025_17.22.35_REC.png";

        // Copy the file path to clipboard
        StringSelection selection = new StringSelection(filePath);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

        // Use Robot to paste path and press Enter
        Robot robot = new Robot();

        // Small delay so dialog is ready
        Thread.sleep(2000);

        // Press CTRL+V
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);

        // Press Enter
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);

        Thread.sleep(3000); // wait to see effect
        driver.quit();
    }
}
