package learning;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {
    public static void main(String[] args) throws Throwable {
    	 System.setProperty("webdriver.chrome.driver","C:/Users/devpr/Downloads/chromedriver-win64/chromedriver-win64/chromedriver.exe");

         WebDriver driver = new ChromeDriver();
         driver.get("https://www.google.com/");
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.findElement(By.name("q")).sendKeys("selenium");
        Thread.sleep(2000);

        // To get address of all the suggestions
        String xp = "//span[contains(text(),'selenium')]";
        List<WebElement> allSuggestions = driver.findElements(By.xpath(xp));

        // To count number of suggestions
        int count = allSuggestions.size();
        System.out.println(count);

        // To print all the suggestions
        for (int i = 0; i < count; i++) {
            WebElement suggestion = allSuggestions.get(i);
            String text = suggestion.getText();
            System.out.println(text);
        }

        // To click on last suggestion
        allSuggestions.get(count - 1).click();
    }
}
