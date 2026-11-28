package learning;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Windows_Activities {

	public static void main(String[] args) throws InterruptedException {
		 System.setProperty("webdriver.chrome.driver", "C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
         WebDriver driver = new ChromeDriver();
         driver.get("https://www.google.com/");
         driver.manage().window().maximize();
        // opening another website in google by -driver.navigate().to("url");
         driver.navigate().to("https://rahulshettyacademy.com/");
         Thread.sleep(5000);
         //back to primary website:
         driver.navigate().back();
         Thread.sleep(5000);
         //for forwarding to website:
         driver.navigate().forward();
         Thread.sleep(5000);
         driver.quit();

	}

}
