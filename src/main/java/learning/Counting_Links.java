package learning;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Counting_Links {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
driver.get("https://www.calculator.net/");
List<WebElement>links=driver.findElements(By.tagName("a"));
System.out.println("no.of links available on webpage:"+links.size());
//for printing all links
//for(WebElement linkname:links )
//{
//System.out.println(linkname.getText());
//
//
//	}
//OR
for(int i=1;i<links.size();i++)
{
	String linkelement=links.get(i).getText();
	System.out.println(linkelement);
}
driver.close();
}
}	
	
	
	
	
	
	
	
	
