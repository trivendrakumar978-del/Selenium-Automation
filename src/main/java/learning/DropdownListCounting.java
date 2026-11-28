package learning;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownListCounting {

	public static void main(String[] args) {
		  System.setProperty("webdriver.chrome.driver","C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

	      WebDriver driver = new ChromeDriver();
	      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	      driver.manage().window().maximize();
driver.get("https://www.globalsqa.com/demo-site/select-dropdown-menu/");
WebElement els=driver.findElement(By.xpath("//div[@class='single_tab_div resp-tab-content resp-tab-content-active']//p//select"));

Select list=new Select(els);
List<WebElement>allElmements=list.getOptions();
System.out.println(allElmements.size());
int i;
for(i=0;i<=allElmements.size();i++)
{
	System.out.println(allElmements.get(i).getText());
}

//----------------------------------------------------------------------   OR -   --  -- --- --------------------------------------------------------------------------------------------

//for(WebElement options:allElmements)
	
//{
//System.out.println(options.getText());
//}









driver.close();
	}

}
