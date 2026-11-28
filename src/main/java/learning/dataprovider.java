package learning;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataprovider {

    // Step 1: Create DataProvider
    @DataProvider(name = "loginData")
    public Object[][] getData() {
        return new Object[][] {
            {"user1", "pass1"},
            {"user2", "pass2"},
            {"admin", "admin123"}
        };
    }

    // Step 2: Use DataProvider in Test
    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password) {
        System.out.println("Trying to login with: " + username + " / " + password);
        // Here you can add Selenium code to perform login
    }
}
