package learning;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Eccomerce_1_item {

	public static void main(String[] args) throws InterruptedException {
		
			System.setProperty("webdriver.chrome.driver",
					"C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			WebDriver driver = new ChromeDriver();
driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

List<WebElement>products=driver.findElements(By.cssSelector("h4.product-name"));
int length=products.size();
System.out.println(length);
for(int i=0;i<length;i++)
		{
	String name=products.get(i).getText();
	System.out.println(name);
	
if (name.contains("Cucumber"))
		
{
	driver.findElements(By.xpath("//button[text()='ADD TO CART']")).get(i).click();
	//for printing selected name
	System.out.println(name);
	break;
	
}
	
}
Thread.sleep(2000);
driver.quit();
	}

}