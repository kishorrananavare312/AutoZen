package com.testCases;

import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.pageObjects.OpenShoppingCart;
import com.testBase.TestBase;

public class TC_006_OpenShoppingCart extends TestBase{
	
	@Test
	public void EmptyCart()
	{
		try
		{ 
			OpenShoppingCart cart=new OpenShoppingCart(driver);
			logger.info("Click on open cart");
			cart.Opencart();
			logger.info("Valadating show added product into the cart");
			String showproductintocart=cart.Showcartdetails();
			
			
			Assert.assertEquals("Your shopping cart is empty!", showproductintocart);
			logger.info("Cart is Empty");
			
		}
		catch(AssertionError ae)
		{
			logger.error("Exception occurred during confirm added into the cart: " + ae.getMessage());
		    String screenshotPath = CaptureScreen("addproducttocartunmatch");
		    logger.info("Screenshot taken: " + screenshotPath);
		    Assert.fail("Assertion Failed: " + ae.getMessage());
		}
	}

	
	
	
}
