package learning;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Auto_Suggestive_Dropdown {

	public static void main(String[] args) throws InterruptedException {
		//System.setProperty("webdriver.chrome.driver", "C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
driver.findElement(By.id("autosuggest")).sendKeys("ind");

List<WebElement> options = driver.findElements(By.id("ui-id-1"));
System.out.println("total suggestions:" +options.size());
for (WebElement availablesuggestion : options) {
	String suggestions=availablesuggestion.getText();
	System.out.println("Suggestion: " + suggestions);

	if (suggestions.equalsIgnoreCase("India")) {
		availablesuggestion.click();
		
}
}
driver.quit();
}
}