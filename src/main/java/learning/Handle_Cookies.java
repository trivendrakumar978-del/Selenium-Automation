package learning;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class Handle_Cookies {
    public static void main(String[] args) {
        // Launch Chrome
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open a website
        driver.get("https://www.google.com");

        // 1. Get all cookies
        Set<Cookie> cookies = driver.manage().getCookies();
        System.out.println("Initial Cookie Count: " + cookies.size());
        for (Cookie c : cookies) {
            System.out.println(c.getName() + " = " + c.getValue());
        }

        // 2. Add a new cookie
        Cookie newCookie = new Cookie("MyTestCookie", "12345");
        driver.manage().addCookie(newCookie);
        System.out.println("\nAdded Cookie: " + newCookie);
        
        Set<Cookie> afteraddingcookies = driver.manage().getCookies();
        System.out.println("After adding Cookie Count: " + afteraddingcookies.size());
        for (Cookie d : afteraddingcookies) {
            System.out.println(d.getName() + " = " + d.getValue());
        }
        
        // 3. Fetch a cookie by name
        Cookie fetchedCookie = driver.manage().getCookieNamed("MyTestCookie");
        System.out.println("\nFetched Cookie: " + fetchedCookie);
       
        // 4. Delete the cookie
        driver.manage().deleteCookieNamed("MyTestCookie");
        System.out.println("\nDeleted Cookie: MyTestCookie");
        Set<Cookie> afterdeletingcookies = driver.manage().getCookies();
        System.out.println("After deleting Cookie Count: " + afterdeletingcookies.size());
        for (Cookie e : afteraddingcookies) {
            System.out.println(e.getName() + " = " + e.getValue());
        }
        
        // 5. Delete all cookies
        driver.manage().deleteAllCookies();
        System.out.println("\nAll cookies deleted. Remaining: " + driver.manage().getCookies().size());

        // Close browser
        driver.quit();
    }
}
