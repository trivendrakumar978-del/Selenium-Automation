package learning;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Login_class {
	
public static void main(String[]args) {
	
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	
	//create object of POM_login class
	
	POM_login1 lgn=new POM_login1(driver);
	
	driver.get("https://www.saucedemo.com/");
	lgn.enterusername("standard_user");
	lgn.enterpassword("secret_sauce");
	lgn.clickloginbtn();
	
}
}
