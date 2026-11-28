package learning;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Searchby_DATAPROVIDER {

    @Test(dataProvider = "searchData")
    public void GoogleSearch(String keyword) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com/");
        driver.findElement(By.name("q")).sendKeys(keyword);
        driver.quit();
    }

    @DataProvider(name = "searchData")
    public Object[][] getData() {
        return new Object[][] {
            {"lion"},
            {"tiger"},
            {"HORSE"},
            {"DOG"},
            {"CAT"}
        };
        
    }
}
