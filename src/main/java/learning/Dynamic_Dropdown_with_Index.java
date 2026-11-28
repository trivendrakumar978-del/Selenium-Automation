package learning;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dynamic_Dropdown_with_Index {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();

driver.findElement(By.xpath("(//a[@value='BHO'])[1]")).click();

driver.findElement(By.xpath("(//a[@value='IXJ'])[2]")).click();
System.out.println(driver.findElement(By.xpath("(//a[@value='BHO'])[1]")).getText());



System.out.println(driver.findElement(By.xpath("(//a[@value='IXJ'])[2]")).getText());
driver.quit();
	}

}
