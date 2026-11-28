package learning;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

//using page factory


public class POM_login3 {
//class variable
	WebDriver driver;
	//constructor//
	POM_login3(WebDriver d)
	{
		driver=d;
		//this method will create web Elements
		PageFactory.initElements(driver,this);
	}
	//IDENTIFY WEB-ELEMENTS
	
	//identify user name
	@FindBy(id="user-name") 
	WebElement username;
	
	//identify password
	@FindBy(id="password")
	WebElement password;
	
	//click action
	@FindBy(id="login-button")
	WebElement loginbtn;
	
	//finding elements and performing action
	public void enterusername(String uname)
	{
		username.sendKeys(uname);
	}

	public void enterpassword(String pwd)
	{
		password.sendKeys(pwd);
	}

	public void clickloginbtn()
	{
		loginbtn.click();
	driver.quit();
}
}
