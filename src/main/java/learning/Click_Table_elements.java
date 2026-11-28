package learning;

import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Click_Table_elements {

    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-save-password-bubble");
        options.setExperimentalOption("prefs", Map.of(
                "credentials_enable_service", false,
                "profile.password_manager_enabled", false
        ));

        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://bpaqa.synthesis.energy/synthesis/cmd.openseal");
        Thread.sleep(5000);

        driver.findElement(By.id("UserCtrl")).sendKeys("adminuser");
        driver.findElement(By.id("PwdCtrl")).sendKeys("entess@01");
        driver.findElement(By.id("btnLogin")).click();

        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            WebElement passwordPopupOk = shortWait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[normalize-space()='OK']")));
            passwordPopupOk.click();
            System.out.println("Password manager popup dismissed.");
        } catch (Exception e) {
            System.out.println("No password manager popup appeared.");
        }

        System.out.println("Logged in. Page title: " + driver.getTitle());

        // ✅ Navigate to Inventory Request Inbox
        WebElement inventoryTab = wait.until(ExpectedConditions.elementToBeClickable(
                By.linkText("Inventory Request Inbox")));
        inventoryTab.click();

        // ✅ Wait for the dropdown to appear on the new page
        WebElement systemDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.name("system")));
        Select systemSelect = new Select(systemDropdown);
        systemSelect.selectByVisibleText("10 - TK - TK Line");

        // ✅ Fill Customer Request #
        WebElement customerRequestInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("TransNumberCtrl")));
        customerRequestInput.clear();
        customerRequestInput.sendKeys("2207251439");

        // ✅ Click Search
        WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@id='SearchSubmitCtrl']")));
     // Click Search button
        searchButton.click();

        // Wait for results table to appear and have rows (except maybe header)
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table[@id='tableId_1000']//tr[td]")));

        // Now wait specifically for your matching row
        WebElement matchingRow = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//th[normalize-space()='CustomerRequest #']")));

        System.out.println("Found matching row, clicking icon...");

        // Click the icon in second column
        WebElement icon = matchingRow.findElement(By.xpath("//a[normalize-space()='2207251439']"));
        icon.click();

        System.out.println("Inventory request icon clicked.");
Thread.sleep(5000);
         driver.close(); // optional
    }
}
