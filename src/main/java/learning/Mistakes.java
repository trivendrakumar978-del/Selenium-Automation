
/*
.❌ Problem 1:

	List<WebElement> types = driver.findElements(By.id("ctl00_mainContent_DropDownListCurrency"));
	System.out.println("currency:" + types.getText()); // ❌ Error: cannot call getText() on List
	You're using findElements(), which returns a list.
    You can't call .getText() on a List<WebElement>, only on a single WebElement
	
 .❌ Problem 2:
	 
	✅ Select dropdown = new Select(element);
	is used to work with HTML <select> dropdowns in Selenium.

.❌problem 3.
	
	✅ Method 1:
		Use Select class if you're working with standard <select> HTML elements.
		Using<Select> class (most recommended)
	WebElement dropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
	Select element = new Select(dropdown);
List<WebElement> options = element.getOptions();
	for (WebElement option : options) {
	    System.out.println(option.getText());
	    
	    ✅ Method 2:
   Use findElements if you're not using Select, or need more flexibility.
	    
	    List<WebElement> options = driver.findElements(By.xpath("//select[@id='ctl00_mainContent_DropDownListCurrency']/option"));
	    for (WebElement option : options) {
	        System.out.println(option.getText());
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	
*/
