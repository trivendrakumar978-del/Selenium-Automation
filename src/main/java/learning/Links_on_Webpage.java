package learning;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Links_on_Webpage {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\ChromeDriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		// to find out no.of links available on page
		int link_on_webpage = driver.findElements(By.tagName("a")).size();
		System.out.println(link_on_webpage);
		// to count no. of links available on footer section of,
		// this("https://rahulshettyacademy.com/AutomationPractice/") page,
		// we have to create mini driver seperately only for this footer section.
		WebElement footerdriver = driver.findElement(By.id("gf-BIG"));
		int links_on_footer = footerdriver.findElements(By.tagName("a")).size();
		System.out.println(links_on_footer);
		// to count no.of links on footer's section,we have to create another driver for
		// this footer's section
		WebElement sectiondriver = footerdriver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
		int links_on_footersection = sectiondriver.findElements(By.tagName("a")).size();
		System.out.println(links_on_footersection);
		// click on each link in the column(links_on_footersection) and check if the
		// page are opening
		for (int i = 1; i < links_on_footersection; i++) {
			// code for opening links in different-different tab
			String click_on_link_Tab = Keys.chord(Keys.CONTROL, Keys.ENTER);
			sectiondriver.findElements(By.tagName("a")).get(i).sendKeys(click_on_link_Tab);
		}
		// for printing links_on_footersection we have to use Window_Switching method
		Set<String> ABC = driver.getWindowHandles();
		Iterator<String> it = ABC.iterator();

		while (it.hasNext()) {
			driver.switchTo().window(it.next());
			System.out.println(driver.getTitle());
		}

		Thread.sleep(2000);
		driver.quit();

	}

}
