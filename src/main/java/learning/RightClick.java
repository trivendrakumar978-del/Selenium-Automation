package learning;

import java.time.Duration;
import java.util.logging.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.*;

import io.github.bonigarcia.wdm.WebDriverManager;

public class RightClick {

    WebDriver driver;
    Logger logger = Logger.getLogger(RightClick.class.getName());

    // ✅ Custom ConsoleHandler subclass to allow stdout logging
    static class StdOutConsoleHandler extends ConsoleHandler {
        public StdOutConsoleHandler() {
            super();
            setOutputStream(System.out); // Now legal in subclass
        }
    }

    {
        // ✅ Logger setup
        logger.setUseParentHandlers(false); // Disable default stderr logger

        ConsoleHandler handler = new StdOutConsoleHandler(); // Our custom handler
        handler.setLevel(Level.ALL);

        // ✅ Add timestamp + log level formatter
        handler.setFormatter(new Formatter() {
            @Override
            public String format(LogRecord record) {
                return String.format("[%1$tF %1$tT] [%2$-7s] %3$s %n",
                        record.getMillis(),
                        record.getLevel().getLocalizedName(),
                        record.getMessage());
            }
        });

        logger.addHandler(handler);
        logger.setLevel(Level.ALL);
    }

    @BeforeTest
    public void setup() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://demoqa.com/buttons");

        logger.info("Page opened successfully");
Thread.sleep(5000);
        String title = driver.getTitle();
        logger.info("Page title: " + title);
        Assert.assertEquals(title, "DEMOQA");
    }

    @Test
    public void rightClickOnButton() {
        WebElement button = driver.findElement(By.id("rightClickBtn"));

        Actions act = new Actions(driver);
        act.contextClick(button).perform();

        String buttonText = button.getText();
        logger.info("Button Text is: " + buttonText);
        Assert.assertEquals(buttonText, "Right Click Me");

        WebElement rightClickMsg = driver.findElement(By.id("rightClickMessage"));
        String msg = rightClickMsg.getText();
        logger.info("Right Click Msg is: " + msg);

        logger.info("Test has performed successfully");
    }
    
   

    @AfterTest
    public void tearDown() {
        logger.info("Test page is closing");
        driver.quit(); // Gracefully close all windows
    }
}
