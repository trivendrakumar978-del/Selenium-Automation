package com.learning.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class Index_page {
	//1. create object of webdriver
	WebDriver ldriver;

	//constructor
	public Index_page(WebDriver rdriver)
	{
		ldriver = rdriver;
		

		PageFactory.initElements(rdriver, this);
//This line is part of the Page Object Model (POM) design pattern
//it's used to initialize the WebElements (like buttons, inputs, etc.) that you define in your page classes.


	}


	//identify webelements
	@FindBy(linkText = "Sign in") 
	WebElement signIn;
	
	@FindBy(xpath="(//a[text()='T-shirts'])[2]")
	WebElement tshirtMenu;
	
	
	//identify action on webelement
	public void clickOnSignIn() {
		signIn.click();
	}
	
	public String getPageTitle()
	{
		return ldriver.getTitle();
	}
	
	public void clickOnTShirtMenu()
	{
		tshirtMenu.click();
	}
	
}