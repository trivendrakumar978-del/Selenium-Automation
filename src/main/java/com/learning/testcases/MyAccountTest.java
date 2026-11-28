package com.learning.testcases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.learning.pageobject.AccountCreation_Details;
import com.learning.pageobject.CreateAnAccount;
import com.learning.pageobject.Index_page;
import com.learning.pageobject.User_verification;




public class MyAccountTest extends BaseClass {


	@Test(enabled=false)
	public void verifyRegistrationAndLogin()
	{

		logger.info("***************TestCase Verify Registration and Login starts*****************"); 


		Index_page pg = new Index_page(driver);

		pg.clickOnSignIn();
		logger.info("Clicked on sign in link");

		CreateAnAccount myAcpg = new CreateAnAccount(driver);
		myAcpg.enterCreateEmailAddress("cs923@gmail.com");
		logger.info("Email address entered in create account section.");

		myAcpg.clickSubmitCreate();

		logger.info("clicked on create an account button");

		AccountCreation_Details accCreationPg = new AccountCreation_Details(driver);

		accCreationPg.selectTitleMrs();
		accCreationPg.enterCustomerFirstName("Prachi");
		accCreationPg.enterCustomerLastName("Gupta");
		accCreationPg.enterPassword("cs923");
		/*
		accCreationPg.enterAddressFirstName("Prachi");
		accCreationPg.enterAddressLastName("Gupta");
		accCreationPg.enterAddress("18/8 worli road");

		accCreationPg.enterCity("Mumbai");
		accCreationPg.selectState("Alabama");

		accCreationPg.enterPostcode("00000");
		accCreationPg.selectCountry("United States");
		accCreationPg.enterMobilePhone("9891778192");
		accCreationPg.enterAlias("Home");
*/
		logger.info("entered user details on account creation page.");

		accCreationPg.clickOnRegister();
		logger.info("clicked on Register button");

		User_verification regUser = new User_verification(driver);
		String userName = regUser.getUserName();

		Assert.assertEquals("Prachi Gupta", userName);

		logger.info("***************TestCase Verify Registration and Login ends*****************"); 

	}

	@Test
	public void VerifyLogin() throws IOException {
	    logger.info("*************** TestCase VerifyLogin STARTS *****************");

	    // Step 1: Navigate to Index Page
	    Index_page pg = new Index_page(driver);
	    logger.info("Navigated to Index Page");

	    // Step 2: Click on Sign In link
	    pg.clickOnSignIn();
	    logger.info("Clicked on 'Sign In' link");

	    // Step 3: Enter email and password
	    CreateAnAccount myAcpg = new CreateAnAccount(driver);
	    myAcpg.enterEmailAddress("cs923@gmail.com");
	    logger.info("Entered Email Address: cs923@gmail.com");

	    myAcpg.enterPassword("cs923");
	    logger.info("Entered Password");

	    // Step 4: Click on Sign In button
	    myAcpg.clickSignIn();
	    logger.info("Clicked on 'Sign In' button");

	    // Step 5: Verify logged in user
	    User_verification regUser = new User_verification(driver);
	    String userName = regUser.getUserName();
	    logger.info("Captured logged-in UserName: " + userName);

	    try {
	        Assert.assertEquals(userName, "Prachi Gupta", "Login failed - username mismatch!");
	        logger.info("Assertion Passed → Expected username matches actual username");
	        logger.info("VerifyLogin - Test PASSED ✅");

	        // Step 6: Sign out
	        regUser.clickOnSignOut();
	        logger.info("Clicked on 'Sign Out' link");
	    } catch (AssertionError e) {
	        logger.error("VerifyLogin - Test FAILED ❌ → Username mismatch");
	        captureScreenShot(driver, "VerifyLogin");
	        logger.info("Screenshot captured for failure scenario: VerifyLogin");
	        throw e; // rethrow to mark test as failed
	    }

	    logger.info("*************** TestCase VerifyLogin ENDS *****************");
	}


	@Test
	public void VerifySignOut() throws IOException 
	{

		logger.info("***************TestCase Verify Sign out starts*****************"); 

		Index_page pg = new Index_page(driver);

		pg.clickOnSignIn();
		logger.info("Clicked on sign in link");

		CreateAnAccount myAcpg = new CreateAnAccount(driver);

		myAcpg.enterEmailAddress("cs923@gmail.com");
		logger.info("Entered email address");

		myAcpg.enterPassword("cs923");
		logger.info("Entered password");

		myAcpg.clickSignIn();
		logger.info("Clicked on sign in link..");


		User_verification regUser = new User_verification(driver);
		regUser.clickOnSignOut();

		if(pg.getPageTitle().equals("Login - My Shop"))
		{
			logger.info("VerifySignOut - Passed");
			Assert.assertTrue(true);
		}

		else
		{
			logger.info("VerifySignOut - Failed");
			captureScreenShot(driver,"VerifySignOut");
			Assert.assertTrue(false);
		}

	
		logger.info("***************TestCase Verify Sign out ends*****************"); 

	}


}