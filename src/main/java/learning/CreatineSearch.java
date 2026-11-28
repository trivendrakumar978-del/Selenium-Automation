package learning;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.*;

public class CreatineSearch {

    public static void main(String[] args) {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://www.muscleblaze.com/");
    WebElement search= driver.findElement(By.xpath("//input[@type='text']"));
search.sendKeys("creatine");
search.sendKeys(Keys.ENTER);
        System.out.println("Opened");

      
     
       

        List<WebElement> products = driver.findElements(By.tagName("h1"));

        System.out.println("Total Products: " + products.size());

        for (WebElement product : products) {
           String name=product.getText();
            if (name.toLowerCase().contains("creatine")) {
                System.out.println(name);
            }
        }

        // driver.quit();
    }
}
