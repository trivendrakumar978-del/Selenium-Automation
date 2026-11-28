package com.learning.testcases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.learning.pageobject.AccountCreation_Details;
import com.learning.pageobject.CreateAnAccount;
import com.learning.pageobject.Index_page;
import com.learning.pageobject.User_verification;
import com.learning.utilities.ReadExcelFile;


public class My_Account_DataDrivenTesting extends BaseClass {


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
		//accCreationPg.enterAddressFirstName("Prachi");
		//accCreationPg.enterAddressLastName("Gupta");
		//accCreationPg.enterAddress("18/8 worli road");

		//accCreationPg.enterCity("Mumbai");
		//accCreationPg.selectState("Alabama");

		//accCreationPg.enterPostcode("00000");
		//accCreationPg.selectCountry("United States");
		//accCreationPg.enterMobilePhone("9891778192");
		//accCreationPg.enterAlias("Home");

		logger.info("entered user details on account creation page.");

		accCreationPg.clickOnRegister();
		logger.info("clicked on Register button");

		User_verification regUser = new User_verification(driver);
		String userName = regUser.getUserName();

		Assert.assertEquals("Prachi Gupta", userName);

		logger.info("***************TestCase Verify Registration and Login ends*****************"); 

	}
	
	
	
	@Test(dataProvider = "LoginDataProvider")
	
	public void VerifyLogin(String userEmail, String userPwd, String expectedUsername) throws IOException 
	{

		logger.info("***************TestCase VerifyLogin starts*****************"); 


		Index_page pg = new Index_page(driver);

		pg.clickOnSignIn();
		logger.info("Clicked on sign in link");

		CreateAnAccount myAcpg = new CreateAnAccount(driver);

		myAcpg.enterEmailAddress(userEmail);
		logger.info("Entered email address");
		
		myAcpg.enterPassword(userPwd);
		logger.info("Entered password");

		myAcpg.clickSignIn();
		logger.info("Clicked on sign in link..");

		User_verification regUser = new User_verification(driver);
		String userName = regUser.getUserName();
	System.out.print("user name:"+userName);
		logger.info("after sign");
		if(userName.equals(expectedUsername))
		{
			logger.info("VerifyLogin - Passed");
			Assert.assertTrue(true);
			
			regUser.clickOnSignOut();
			
		}
		else
		{
			logger.info("VerifyLogin - Failed");
			captureScreenShot(driver,"VerifyLogin");
			Assert.assertTrue(false);

		} 
		
		 
		logger.info("***************TestCase Verify login ends*****************"); 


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

}















































