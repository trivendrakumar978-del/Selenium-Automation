package learning;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown_Practice {

    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver","C:\\Users\\devpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();

        driver.get("https://eudyogaadhaar.org/print-udyog-aadhaar-certificate.php");

        WebElement el= driver.findElement(By.id("office-state"));
       Select dropdown = new Select(el);

       dropdown.selectByIndex(10);
       //To check dropdown is multiple or not
       if(dropdown.isMultiple())
       {
    	   System.out.println("dropdown is multiple");
    	  
       }
       else
       {
    	   System.out.println("dropdown is not multiple");
       }
       List<WebElement>optionlist=dropdown.getOptions();
       System.out.println(optionlist.size());
       for(WebElement alloptions:optionlist)
       System.out.println(alloptions.getText());
      
       Thread.sleep(2000); 

       driver.quit(); 
    }
}
