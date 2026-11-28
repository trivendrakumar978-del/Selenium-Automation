package learning;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Broken_Links {
    public static void main(String[] args) {
        // Setup WebDriver
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com/");

        // Get all links
        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Total links found: " + links.size());

        for (WebElement link : links) {
            String url = link.getAttribute("href");
            System.out.println("Url founds:"+url);

            if (url == null || url.isEmpty()) {
                System.out.println("Empty or null link found!");
                continue;
            }

            try {
                // Open connection
                HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
               // conn.setRequestMethod("HEAD");
              //  conn.connect();

                int respCode = conn.getResponseCode();
                if (respCode >= 400) {
                    System.out.println(url + " --> Broken link ❌ (Error Code: " + respCode + ")");
                } else {
                    System.out.println(url + " --> Valid link ✅ (Response Code: " + respCode + ")");
                }
            } catch (Exception e) {
                System.out.println(url + " --> Exception: " + e.getMessage());
            }
        }

        driver.quit();
    }
}
