package learning;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Currency_New_Method {

    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver","C:/Users/devpr/Downloads/chromedriver-win64/chromedriver-win64/chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        // Locate the dropdown
        WebElement currencyDropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));

        // Use Select to handle dropdown
        Select dropdown = new Select(currencyDropdown);

        // Get all options in the dropdown
        List<WebElement> options = dropdown.getOptions();

        // Print total number of options
        System.out.println("Total currency options: " + options.size());

        // Loop using traditional for loop with index
        for (int i = 0; i < options.size(); i++) {
            String currency = options.get(i).getText();
            System.out.println("Currency " + i + ": " + currency);

            // Select INR if found
            if (currency.equalsIgnoreCase("INR")) {
                options.get(i).click();
                System.out.println("Selected: " + currency);
                break;
            }
        }

        // Check if dropdown allows multiple selection
        if (dropdown.isMultiple()) {
            System.out.println("Dropdown allows multiple selection.");
        } else {
            System.out.println("Dropdown does NOT allow multiple selection.");
        }

        driver.quit(); 
    }
}


