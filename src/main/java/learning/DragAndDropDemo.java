package learning;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DragAndDropDemo {

	public static void main(String[] args) throws InterruptedException {
		//System.setProperty("webdriver.chrome.driver",
				//"C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://jqueryui.com/droppable/");
		driver.manage().window().maximize();
		//to find number of iframe present
		System.out.println(driver.findElements(By.tagName("iframe")).size());

		// Switch to the frame that contains the draggable elements
		driver.switchTo().frame(0);
		//OR
		//driver.switchTo().frame(driver.findElement(By.cssSelector("//iframe[@class='demo-frame']")));

		// Identify source and target elements
		WebElement source = driver.findElement(By.id("draggable"));
		WebElement target = driver.findElement(By.id("droppable"));
		System.out.println(source.getText());
		System.out.println(target.getText());
		// Perform drag and drop
		Actions action = new Actions(driver);
		action.dragAndDrop(source, target).perform();
		//for switch to outside the iframe
driver.switchTo().defaultContent();
		Thread.sleep(2000);
		driver.quit();
	}
}
