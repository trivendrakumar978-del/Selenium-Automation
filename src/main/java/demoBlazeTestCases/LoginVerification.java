package demoBlazeTestCases;

import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.learning.utilities.ReadExcelFile;

import demoBlaze.Utilities.ScreenshotUtils;
import demoBlaze.pageObject.CreateAnAccount;
import java.io.IOException;
import java.util.List;
import java.util.Set;

public class LoginVerification extends BaseClass1 {

	@Test(dataProvider="LoginDataProvider")
	public void testSignUpOrLogin() throws Exception {
		logger.info("*************** TestCase SignUpOrLogin starts *****************");

		try {
			CreateAnAccount ca = new CreateAnAccount(driver);

			// Try Sign Up
			ca.clickOnSignUpNavButton();
			ca.enterUserName(username);
			ca.enterPassword(password);
			ca.clickOnSignUpSubmitButton();

			// Check if alert appears
			Alert alert = null;
			try {
				alert = wait.until(ExpectedConditions.alertIsPresent());
			} catch (Exception e) {
				System.out.println("No alert appeared after Sign Up attempt.");
			}

			if (alert != null) {
				String alertText = alert.getText();
				System.out.println("Alert: " + alertText);

				if (alertText.contains("This user already exist.")) {
					alert.accept();
					ca.clickOnCloseButton(); // close signup modal

					// Login as existing user
					ca.clickOnlogInNavButton();
					ca.enterExistingUserName(username);
					ca.enterExistingPassword(password);
					ca.clickOnLogInSubmitButton();

				} else if (alertText.contains("Sign up successful.")) {
					alert.accept();
				}
			}

			ScreenshotUtils.takeScreenshot(driver, "LoginVerification");

		} catch (Exception e) {
			ScreenshotUtils.takeScreenshot(driver, "Test_Failure");
			throw e;
		}
	}
	
	
	@DataProvider(name = "LoginDataProvider")
	public String[][] LoginDataProvider()
	{
		//System.out.println(System.getProperty("user.dir"));
		String fileName = System.getProperty("user.dir") + "\\XLtestData\\loginfile2.xlsx";


		int ttlRows = ReadExcelFile.getRowCount(fileName, "Sheet1");
		int ttlColumns = ReadExcelFile.getColCount(fileName, "Sheet1");
		  System.out.println("Rows: " + ttlRows);
		    System.out.println("Cols: " + ttlColumns);

		String data[][]=new String[ttlRows-1][ttlColumns];

		for(int i=1;i<ttlRows;i++)//rows =1,2
		{
			for(int j=0;j<ttlColumns;j++)//col=0, 1,2
			{

				data[i-1][j]=ReadExcelFile.getCellValue(fileName,"Sheet1", i,j);
			}

		}
		return data;
	}

	@Test
	public void verifyLogin() throws IOException {
		logger.info("*************** TestCase Verify Login starts *****************");
		CreateAnAccount ca = new CreateAnAccount(driver);
		String user = ca.getUserName(); // fetch welcome text
		Assert.assertEquals(user, "Welcome Akash Kumar");
		logger.info("Logged in user: " + user);
		System.out.println(user);
	}

	@Test(enabled = false)
	public void placeOrder() throws InterruptedException {
		logger.info("*************** TestCase Place Order starts *****************");
		CreateAnAccount ca = new CreateAnAccount(driver);

		ca.clickOnPhonesCategoryButton();
		String mobileName = ca.clickOnSamsungGalaxyS6Button();
		System.out.println(mobileName);
		ca.clickOnAddToCartButton();

		// Handle alert after adding to cart
		try {
			Alert alert = wait.until(ExpectedConditions.alertIsPresent());
			System.out.println("Cart Alert: " + alert.getText());
			alert.accept();
		} catch (Exception e) {
			System.out.println("No alert appeared after adding to cart.");
		}

		// Proceed to place order
		ca.clickOnCartButton();
		ca.clickOnPlaceOrderButton();
		ca.enterName(username);
		ca.enterCountry();
		ca.enterCity();
		ca.enterCreditCard();
		ca.enterMonth();
		ca.enterYear();
		ca.clickOnPurchaseButton();
		ca.clickOnOkButton();

		logger.info("*************** TestCase Place Order Completed ***************");
	}

	@Test
	public void verifyProductList() throws InterruptedException {
	    logger.info("*************** verify product list *****************");
	    CreateAnAccount ca = new CreateAnAccount(driver);
	    ca.clickOnPhonesCategoryButton();
	    Thread.sleep(2000);

	    List<String> productNames = ca.getPhonesNames();

	    // Print all products in upper case
	    for (String phoneText : productNames) {
	        System.out.println("Products found: " + phoneText.toUpperCase());
	    }

	    // Check case-insensitively if Samsung Galaxy S6 exists
	    boolean hasSamsungS6 = productNames.stream()
	            .anyMatch(name -> name.equalsIgnoreCase("Samsung galaxy s6"));

	    if (hasSamsungS6) {
	        ca.clickOnSamsungGalaxyS6Button();
	        ca.clickOnAddToCartButton();

	        try {
	            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
	            System.out.println("Cart Alert: " + alert.getText());
	            alert.accept();
	        } catch (Exception e) {
	            System.out.println("No alert appeared after adding to cart.");
	        }

	        // Proceed to place order
	        ca.clickOnCartButton();
	        ca.clickOnPlaceOrderButton();
	        ca.enterName(username);
	        ca.enterCountry();
	        ca.enterCity();
	        ca.enterCreditCard();
	        ca.enterMonth();
	        ca.enterYear();
	        ca.clickOnPurchaseButton();
	        ca.clickOnOkButton();

	        logger.info("***************  Place Order Completed ***************");
	    } else {
	        ca.clickOnLogoutButton();
	    }
	}


		// Handle alert after adding to cart
		
	}
	// ssert.assertTrue(ca.getPhonesNames().contains("Samsung Galaxy S6"));


