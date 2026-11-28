package learning;

    import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.Test;
	import org.testng.annotations.DataProvider;
	import io.github.bonigarcia.wdm.WebDriverManager;

	public class Method { 
	//if data provider method is in another class then we have to provide dataProviderClass=name.class 
		// in test method
		@Test(dataProvider="searchdataset",dataProviderClass=Data_Provider.class)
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

