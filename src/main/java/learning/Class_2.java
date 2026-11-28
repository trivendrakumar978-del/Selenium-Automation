package learning;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Class_2 {
public static void main(String[] args) {
	  System.setProperty("webdriver.chrome.driver","C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

      WebDriver driver = new ChromeDriver();
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
      driver.manage().window().maximize();
driver.get("http://ironspider.ca/forms/dropdowns.htm");
WebElement w = driver.findElement(By.name("coffee2"));
Select s=new Select(w);
boolean b = s.isMultiple();
System.out.println(b);
List<WebElement> web = s.getAllSelectedOptions();
System.out.println(web.size());
for(WebElement x:web){
System.out.println(x.getText());

driver.close();
}
}}