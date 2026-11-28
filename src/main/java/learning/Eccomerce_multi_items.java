package learning;

import java.sql.Array;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Eccomerce_multi_items {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//defining an array//
		int j = 0;
		String[] items = { "Brocolli", "Cucumber", "Beetroot", "Tomato", "Pumpkin", "Almonds" };

		List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));
		int length = products.size();
		System.out.println(length);
		for (int i = 0; i < length; i++) {
			// Brocolli - 1 Kg
			// Brocolli ,1 Kg
			String[] name = products.get(i).getText().split("-");
//use .trim() for removing space after Brocolli  
			String vegetables = name[0].trim();

//converting array into array list//

			List itemsneeded = Arrays.asList(items);

			if (itemsneeded.contains(vegetables))

			{
				j++;
				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
				// for printing selected name
				System.out.println(vegetables);
				if (j == itemsneeded.size()) {
					break;

				}

			}

		}
		Thread.sleep(2000);
		driver.findElement(By.xpath("//img[@alt='Cart']")).click();
		driver.findElement(By.xpath("//button[normalize-space()='PROCEED TO CHECKOUT']")).click();
		driver.findElement(By.xpath("//input[@placeholder='Enter promo code']")).sendKeys("rahulshettyacademy");
		driver.findElement(By.xpath("//button[@class='promoBtn']")).click();
		driver.findElement(By.xpath("//button[normalize-space()='Place Order']")).click();
		Thread.sleep(5000);
		driver.quit();

	}

}
