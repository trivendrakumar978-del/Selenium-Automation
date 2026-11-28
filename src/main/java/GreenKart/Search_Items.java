package GreenKart;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Search_Items {
    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();

        ChromeDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");

        // Search item
        driver.findElement(By.xpath("//input[@type='search']")).sendKeys("Tomato");

        // Add to cart
        driver.findElement(By.xpath("//button[contains(text(),'ADD TO CART')]")).click();

        // Click cart
        driver.findElement(By.className("cart-icon")).click();

        // Proceed to checkout
        driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();

        // Place order
        driver.findElement(By.xpath("//button[text()='Place Order']")).click();

        // Select country
        driver.findElement(By.tagName("select")).sendKeys("India");

        // Agree checkbox
        driver.findElement(By.cssSelector("input[type='checkbox']")).click();

        // Click Proceed
        driver.findElement(By.xpath("//button[text()='Proceed']")).click();

        // Capture success message
        String text = driver.findElement(By.cssSelector(".wrapperTwo")).getText();
        System.out.println(text);
    }
}
