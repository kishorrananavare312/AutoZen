package com.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ShoppingCart extends BasePage{

	//Constructor
	
	public ShoppingCart(WebDriver driver)
	{
		super(driver);
	}
	
	//Locator
	@FindBy(xpath="//button[@id='button-cart']")
	WebElement btnaddcart;
	
	@FindBy(xpath="//img[@class='img-responsive']")
	WebElement btnaddcartt;
	
	@FindBy(xpath="//button[@id='button-cart']")
	WebElement btnreadytoaddcartt;
	
	
	
	
	@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']")

	WebElement cartaddedd;
	
	
	
	
	//Action
	
	public void Addcart()
	{
		btnaddcart.click();
	}
	
	public void Addcartt()
	{
		btnaddcartt.click();
	}
	
	public void Readytoaddcart()
	{
		btnreadytoaddcartt.click();
	}
	
	
	public String Productaddedcart()
	{
		try {
			return (cartaddedd.getText().trim());
		}
		catch(Exception e)
		{
		 return (e.getMessage());
		}
	}
	
	
}
