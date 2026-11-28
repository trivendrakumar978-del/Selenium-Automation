package demoBlaze.pageObject;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CreateAnAccount {
	WebDriver driver;
	private static final Logger logger = LogManager.getLogger(CreateAnAccount.class);
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	

	// Constructor
	public CreateAnAccount(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
 
	// Identifying WebElements

	// new Users

	@FindBy(id = "signin2")
	private WebElement signUpNavButton;

	@FindBy(id = "sign-username")
	private WebElement userNameField;

	@FindBy(id = "sign-password")
	private WebElement passwordField;

	@FindBy(xpath = "//button[normalize-space()='Sign up']")
	private WebElement signUpSubmitButton;

	// Existing User

	@FindBy(id = "login2")
	private WebElement logInNavButton;

	@FindBy(id = "loginusername")
	private WebElement existingUserNameField;

	@FindBy(id = "loginpassword")
	private WebElement existingpasswordField;

	@FindBy(xpath = "//button[normalize-space()='Log in']")
	private WebElement logInSubmitButton;

	@FindBy(xpath = "(//button[@class='btn btn-secondary'])[2]")
	private WebElement closeButton;

	// user Name verification

	@FindBy(id = "nameofuser")
	private WebElement welcomeUserName;

	@FindBy(xpath = "(//a[@id='itemc'])[1]")
	private WebElement phonesCategoryButton;

	@FindBy(xpath = "(//a[@id='itemc'])[2]")
	private WebElement laptopsCategoryButton;

	@FindBy(xpath = "(//a[@id='itemc'])[3]")
	private WebElement monitorsCategoryButton;

	@FindBy(xpath = "//a[normalize-space()='Samsung galaxy s6']")
	private WebElement SamsungGalaxyS6Button;

	@FindBy(xpath = "//div[@class='col-sm-12 col-md-6 col-lg-6']")
	private WebElement AddToCartButton;

	@FindBy(xpath = "//a[normalize-space()='Cart']")
	private WebElement CartButton;

	@FindBy(xpath = "//button[normalize-space()='Place Order']")
	private WebElement PlaceOrderButton;
	
	@FindBy(id="name")
	private WebElement Name;
	
	@FindBy(id="city")
	private WebElement City;

	@FindBy(id="card")
	private WebElement Card;

	@FindBy(id="month")
	private WebElement Month;

	@FindBy(id="year")
	private WebElement Year;

	@FindBy(id="country")
	private WebElement Country;

	@FindBy(xpath="//button[normalize-space()='Purchase']")
	private WebElement PurchaseButton;
	
	@FindBy(xpath="//button[normalize-space()='OK']")
	private WebElement OkButton;

	@FindBy(id="logout2")
	private WebElement LogOutButton;
	
	@FindBy(xpath="//h4[@class='card-title']")
	 private List<WebElement>phonesList;
	// Actions for new user
	
	

	public void clickOnSignUpNavButton() {
		wait.until(ExpectedConditions.elementToBeClickable(signUpNavButton));
		signUpNavButton.click();
		logger.info("Clicked on Sign Up navigation button");
	}

	public void enterUserName(String uName) {
		wait.until(ExpectedConditions.visibilityOf(userNameField));
		userNameField.sendKeys(uName);
		logger.info("Entered username: " + uName);
	}

	public void enterPassword(String pass) {
		passwordField.sendKeys(pass);
		logger.info("Entered password:" + pass);
	}

	public void clickOnSignUpSubmitButton() {
		signUpSubmitButton.click();
		logger.info("Clicked on Sign Up submit button");
	}
	


	// Actions for Existing User

	public void clickOnlogInNavButton() {
		wait.until(ExpectedConditions.elementToBeClickable(logInNavButton));
		logInNavButton.click();
		logger.info("Clicked on Login navigation button");
	}

	public void enterExistingUserName(String uName) {
		wait.until(ExpectedConditions.visibilityOf(existingUserNameField));
		existingUserNameField.sendKeys(uName);
		logger.info("Entered username: " + uName);
	}

	public void enterExistingPassword(String pass) {
		existingpasswordField.sendKeys(pass);
		logger.info("Entered password");
	}

	public void clickOnLogInSubmitButton() {
		logInSubmitButton.click();
		logger.info("Clicked on Log In submit button");
	}

	public void clickOnCloseButton() {
		closeButton.click();
		logger.info("Clicked on Close button");
	}

	// Method to get user name
	public String getUserName() {

		WebElement welcomeElement = wait.until(ExpectedConditions.visibilityOf(welcomeUserName));
		return welcomeElement.getText();
	}

	public void clickOnPhonesCategoryButton() {
		wait.until(ExpectedConditions.visibilityOf(phonesCategoryButton));
		phonesCategoryButton.click();
		logger.info("Clicked on phones category button");
	}

	public void clickOnlaptopsCategoryButton() {
		laptopsCategoryButton.click();
		logger.info("Clicked on laptops category button");
	}

	public void clickOnmonitorsCategoryButton() {
		 wait.until(ExpectedConditions.visibilityOf(monitorsCategoryButton));
		monitorsCategoryButton.click();
		logger.info("Clicked on monitors category button");
	}

	public String clickOnSamsungGalaxyS6Button() {
		 wait.until(ExpectedConditions.visibilityOf(SamsungGalaxyS6Button));
		SamsungGalaxyS6Button.click();
		logger.info("Clicked on Samsung galaxy S6");
		return null ;
	}

	public void clickOnAddToCartButton() {
		 wait.until(ExpectedConditions.visibilityOf(AddToCartButton));
		AddToCartButton.click();
		logger.info("Clicked on Add To Cart Button");
		
	}

	public void clickOnCartButton() {
		 wait.until(ExpectedConditions.visibilityOf(CartButton));
		CartButton.click();
		logger.info("Clicked on Cart Button");
	}

	public void clickOnPlaceOrderButton() {
		 wait.until(ExpectedConditions.visibilityOf(PlaceOrderButton));
		PlaceOrderButton.click();
		logger.info("Clicked on Place Order Button");

		
	}
	public void enterName(String uName)
	{
		wait.until(ExpectedConditions.visibilityOf(Name));
		Name.sendKeys(uName);
		logger.info("Name Entered:"+uName);
		
	}
	
	public void enterCountry()
	{
		Country.sendKeys("India");
		logger.info("Country Name Entered");
	}
	
		public void enterCity()
		{
			City.sendKeys("Noida");
			logger.info("City Name Entered");
			
}
		
		public void enterCreditCard()
		{
			Card.sendKeys("2515698589");
			logger.info("Credit Card Number Entered");
			
}
		
		public void enterYear()
		{
			Year.sendKeys("2025");
			logger.info("Year Entered");
		}
			
		public void enterMonth()
		{
			Month.sendKeys("10");
			logger.info("Month  Entered");
			
}
				
		public void clickOnPurchaseButton( )
		{
			PurchaseButton.click();
			logger.info("Clicked On Purchase Button");
			
}
		public void clickOnOkButton()
		{
			wait.until(ExpectedConditions.visibilityOf(OkButton));
			OkButton.click();
			logger.info("Clicked On Ok Button");
		}
		public void clickOnLogoutButton()
		{
			LogOutButton.click();
			logger.info("LogOut Successfully");
		}
		
		//to get all product we have to write two methods get elements then get names:
		
		public List<WebElement>getPhonesListElements()
		{
	//		wait.until(ExpectedConditions.visibilityOf((WebElement) phonesList));
			return phonesList;
			
		}
		public List<String>getPhonesNames()
		{
			//wait.until(ExpectedConditions.visibilityOf((WebElement) phonesList));
			return phonesList.stream().map(WebElement::getText).collect(Collectors.toList());
			
		}
}