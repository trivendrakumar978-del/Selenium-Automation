package learning;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_Locators_Css_Selectors {

	public static void main(String[] args) throws InterruptedException {

		// Set the correct path to chromedriver.exe
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

		// Create an instance of ChromeDriver
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		// Open a website
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		// print website title:
		// System.out.println("page Title:"+ driver.getTitle());
		driver.findElement(By.xpath("//input[@id='inputUsername']")).sendKeys("rahulshetty");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("rahulselenium");
		driver.findElement(By.xpath("//button[normalize-space()='Sign In']")).click();
		driver.findElement(By.linkText("Forgot your password?")).click();
		// Thread.sleep(1000);
		// find login errors:
		// String loginMessage =
		// driver.findElement(By.xpath("//p[@class='error']")).getText();

		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("rahulkumar");
		driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("rahul@selenium.com");
		driver.findElement(By.xpath("//input[@placeholder='Phone Number']")).sendKeys("9758525466");
		driver.findElement(By.xpath("//input[@placeholder='Email']")).clear();
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		System.out.println(driver.findElement(By.cssSelector("form p")).getText());
		String forgotpasswordMessage = (driver.findElement(By.cssSelector("form p")).getText());
		System.out.println(forgotpasswordMessage);
		// print login message:
		// forgot passward :

		// System.out.println("Error:" + loginMessage);
		// Print page title
		// System.out.println("Page Title: " + driver.getTitle());
		// driver.findElement(By.xpath("//button[normalize-space()='Go to
		// Login']")).click();
		// driver.findElement(By.xpath("//input[@id='inputUsername']")).sendKeys("rahul");
		// driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("rahulshettyacademy");
		// driver.findElement(By.id("chkboxOne"));
		// driver.findElement(By.xpath("//button[normalize-space()='Sign
		// In']")).click();
		// driver.manage().window().maximize();
		// System.out.println( driver.findElement(By.xpath("//p[normalize-space()='You
		// are successfully logged in.']")).getText());
		// Thread.sleep(5000);
		// driver.findElement(By.cssSelector(".logout-btn")).click();
		// Thread.sleep(5000);
		// driver.quit(); // or use driver.close();
	}

}
