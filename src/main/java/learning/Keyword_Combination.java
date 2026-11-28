package learning;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Keyword_Combination {
	//1.Delhi QutubMinar
	//2.Agra TajMahal
	//3.Hydrabad Charminar
	@DataProvider(name="searchdataset")
	public Object[][] getdata()
	{
		Object[][] searchkeyword=new Object[3][2];	
		searchkeyword[0][0]="Delhi";
	    searchkeyword[0][1]="QutubMinar";
	    
		searchkeyword[1][0]="Agra";	
		searchkeyword[1][1]="TajMahal";
		
		searchkeyword[2][0]="Hydrabad";	
		searchkeyword[2][1]="Charminar";
		return searchkeyword;
		
	}
	
	@Test(dataProvider="searchdataset")
	public void TestCaseGoogleSearch(String country,String monument) throws InterruptedException
	{
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.get("https://www.google.com/");
WebElement searchbox =driver.findElement(By.name("q"));
searchbox.sendKeys(country+ " " +monument);
driver.findElement(By.name("btnK")).submit();
Thread.sleep(2000);
driver.quit();
}
}