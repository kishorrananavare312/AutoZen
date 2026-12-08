package com.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductPage extends BasePage{
	
	//constructor
		public ProductPage(WebDriver driver)
		{
			super(driver);
		}
		
		
		//Locators
		@FindBy(xpath = "//a[normalize-space()='iMac']")
		WebElement productimac;
		
   
		@FindBy(xpath = "//div[@class='caption']//a[contains(text(),'iMac')]")
		WebElement productimacc;
		
		
		@FindBy(xpath = "//h1[normalize-space()='MacBook']")
		WebElement productmacbook;
		

		
		
		
		//Actions
		public String Productimac()
		{
			try {
				return (productimac.getText());
			}
			catch(Exception e)
			{
			 return (e.getMessage());
			}
		}
		
		public String Productimacc()
		{
			try {
				return (productimacc.getText());
			}
			catch(Exception e)
			{
			 return (e.getMessage());
			}
		}
		
		
		public String Productmacbook()
		{
			try {
				return (productmacbook.getText());
			}
			catch(Exception e)
			{
			 return (e.getMessage());
			}
		}
		

}
