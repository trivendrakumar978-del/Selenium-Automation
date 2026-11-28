package learning;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calender_Automation {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		//PARENT-CHILD RELATIONSHIP XPATH:
		driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_originStation1_CTNR'] //a[@value='BHO']")).click();
		

		driver.findElement(By.xpath("//div[@id='ctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='IXJ']")).click();
		System.out.println(driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_originStation1_CTNR'] //a[@value='BHO']")).getText());
		System.out.println(driver.findElement(By.xpath("//div[@id='ctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='IXJ']")).getText());
		

		// Open the calendar

		driver.findElement(By.cssSelector("#ctl00_mainContent_view_date1")).click();
		String target_day="20";
		String target_month="december";
		String target_year="2025";
//	driver.findElement(By.cssSelector("ui-datepicker-title")).click();
		while(true) {
	String leftmonth=driver.findElement(By.cssSelector(".ui-datepicker-month")).getText();
	String leftyear=driver.findElement(By.cssSelector(".ui-datepicker-year")).getText();
if (leftmonth.equalsIgnoreCase(target_month) && leftyear.equalsIgnoreCase(target_year))
{
	break;
}
else
{
	
List<WebElement>days=driver.findElements(By.xpath("//table/tbody/tr/td/a"));
System.out.println(days);

}
	
	
	}
}
}