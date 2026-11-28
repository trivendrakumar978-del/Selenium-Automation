package learning;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FileUpload_using_sendkeys {
    public static void main(String[] args) {
        // Set the path to chromedriver
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open the page with file upload
        driver.get("https://the-internet.herokuapp.com/upload");

        // Locate the <input type="file"> element
        WebElement uploadInput = driver.findElement(By.id("file-upload"));

        // Give the absolute path of the file
        String filePath = "C:\\Users\\devpr\\OneDrive\\Pictures\\Screenshots 1\\13.08.2025_17.22.35_REC.png";
        uploadInput.sendKeys(filePath);



        // Click the upload button
        driver.findElement(By.id("file-submit")).click();

        // Optional: Verify upload
        String uploadedFileName = driver.findElement(By.id("uploaded-files")).getText();
        System.out.println("Uploaded File: " + uploadedFileName);

        driver.quit();
    }
}
