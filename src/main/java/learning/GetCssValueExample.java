package learning;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetCssValueExample {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        driver.manage().window().maximize();

        // Find the "Google Search" button
        WebElement searchButton = driver.findElement(By.name("btnK"));
        System.out.println(searchButton.getLocation());
        System.out.println(searchButton.getAttribute("value"));
        // Get CSS values
        String bgColor = searchButton.getCssValue("background-color");
        String fontSize = searchButton.getCssValue("font-size");
        String fontFamily = searchButton.getCssValue("font-family");

        // Print them
        System.out.println("Background Color: " + bgColor);
        System.out.println("Font Size: " + fontSize);
        System.out.println("Font Family: " + fontFamily);

        driver.quit();
    }
}
