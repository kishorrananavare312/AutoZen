package com.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchHomeProduct extends BasePage {

	//Constructor

		public SearchHomeProduct(WebDriver driver) {
		super(driver);
	}


			//Locators
			@FindBy(xpath ="//img[@title='MacBook']")
	     	WebElement productmacbook;
			
			

			
			//Actions
				public void seacrhhomeproductname()
				{
					productmacbook.click();
				}
				
				
			
	}


