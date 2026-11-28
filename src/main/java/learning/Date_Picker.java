package learning;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Date_Picker {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
		Thread.sleep(2000);
		String target_day = "20";
		String target_month = "december";
		String target_year = "2025";
		while (true) {
			String month = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String year = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();

			if (month.equalsIgnoreCase(target_month) && year.equalsIgnoreCase(target_year)) {
				break;
			}

			else {

				driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();

			}
		}

		List<WebElement> dayslist = driver.findElements(By.xpath("//table/tbody/tr/td"));

		int length = dayslist.size();

		System.out.println(length);

		for (int i = 0; i < length; i++)

////OR
//		for (int i = length - 1; i >= 0; i--)
		{

			WebElement days = dayslist.get(i);

		String day = days.getText();

			System.out.println(day);
	
			if (day.equalsIgnoreCase(target_day)) {
				days.click();
				System.out.println(day);
				break;
			}

		}

//for(WebElement dates: dayslist) {
//
//String day=dates.getText();
//
//	System.out.println( day);
//	if(day.equalsIgnoreCase( target_day)) {
//		dates.click();
//	
//		System.out.println(day);
//		break;
//	}
//}
	  Thread.sleep(1000);
		driver.quit();

	}

}
