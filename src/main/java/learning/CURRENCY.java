package learning;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CURRENCY {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:/Users/devpr/Downloads/chromedriver-win64/chromedriver-win64/chromedriver.exe");
WebDriver driver=new ChromeDriver();
driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
WebElement currencytype =driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
currencytype.click();
//here 'Select' is an object//
Select dropdown=new Select (currencytype);
List<WebElement>currency=dropdown.getOptions();
System.out.println(currency.size());
for(WebElement currencylist:currency) 
{
	String money=currencylist.getText();
	System.out.println( money);
	

if (money.equalsIgnoreCase("INR")) {
		currencylist.click();
}
	}
	

//if-else loop is work only with variable of select //

if (dropdown.isMultiple())
{
	System.out.println("is multiple");
}
else
{	
	System.out.println("is not multiple");
}

}
}
