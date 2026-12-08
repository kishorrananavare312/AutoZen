package com.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OpenShoppingCart extends BasePage{
	
	//Constructor
	public OpenShoppingCart(WebDriver driver)
	{
		super(driver);
	}
	
	
	//Locator
	@FindBy(xpath="//span[@id='cart-total']")
	WebElement btnopencart;
	
	@FindBy(xpath="//p[@class='text-center']")
	WebElement showcartdetails;
	
	@FindBy(xpath="//span[@id='cart-total']")
	WebElement btnopenproductaddedcart;
	
	@FindBy(xpath="//td[@class='text-left']")
	WebElement showproductcartdetails;
	
	
	
	
	
	//Action
	public void Opencart()
	{
		btnopencart.click();
	}
	
	
	public void Openproductaddedcart()
	{
		btnopenproductaddedcart.click();
	}
	
	
	public String Showproductcartdetails()
	{
		try {
			return (showproductcartdetails.getText());
		}
		catch(Exception e)
		{
		 return (e.getMessage());
		}
	}
	
	public String Showcartdetails()
	{
		try {
			return (showcartdetails.getText());
		}
		catch(Exception e)
		{
		 return (e.getMessage());
		}
	}
	
	
	
	

	
	
	
}
