package learning;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class POM_login1 {
	WebDriver driver;

//creating constructor
  POM_login1(WebDriver d)
{
driver=d;
}
//locating elements
By username=By.id("user-name");
By password=By.id("password");
By loginbtn=By.id("login-button");


//finding elements and performing action
public void enterusername(String uname)
{
driver.findElement(username).sendKeys(uname);
}

public void enterpassword(String pwd)
{
driver.findElement(password).sendKeys(pwd);
}

public void clickloginbtn()
{
driver.findElement(loginbtn).click();
driver.quit();
}

}
