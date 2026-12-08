package com.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ViewShoppingCart extends BasePage{
	
	public ViewShoppingCart(WebDriver driver)
	{
		super(driver);
	}
	
	
	
	//Locator
	@FindBy(xpath="//strong[normalize-space()='View Cart']")
	WebElement lnkviewcart;
	
	
	@FindBy(xpath="//h1[contains(text(),'Shopping Cart')]")
	WebElement labletocheckout;
	
	
	//Action
    public void ViewCart()
    {
    	lnkviewcart.click();
    }
	
    
    public String Checkoutlable()
	{
		try {
			return (labletocheckout.getText());
		}
		catch(Exception e)
		{
		 return (e.getMessage());
		}
	}
	
	

}
