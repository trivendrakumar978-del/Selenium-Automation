package learning;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class POM_login2 {
	
public static void main(String[]args) {
	
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	
	//create object of POM_login1 class

	POM_login3 lgn=new POM_login3(driver);
	
	driver.get("https://www.saucedemo.com/");
	lgn.enterusername("standard_user");
	lgn.enterpassword("secret_sauce");
	lgn.clickloginbtn();

}
}
