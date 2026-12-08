package com.testCases;

import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.pageObjects.HomePage;
import com.pageObjects.LoginPage;
import com.pageObjects.MyAccountPage;
import com.pageObjects.OpenShoppingCart;
import com.pageObjects.ProductPage;
import com.pageObjects.SearchProductPage;
import com.pageObjects.ShoppingCart;
import com.pageObjects.ViewShoppingCart;
import com.testBase.TestBase;

public class TC_007_EndToEnd extends TestBase {
	
	@Test
	public void endtoend() throws InterruptedException
	{
		try {
			
			logger.info("*********Starting UserLogin testcase**********");
			HomePage hp=new HomePage(driver);
			hp.account();
			logger.info("click on Myaccount");
			
			hp.login();
			logger.info("click on Login");
			
			LoginPage lp=new LoginPage(driver);
		    logger.info("Providing login details");
			lp.username(p.getProperty("Username"));
			lp.password(p.getProperty("password"));
			lp.loginbtn();
			
		    logger.info("Validating login details");
			MyAccountPage myacc=new MyAccountPage(driver);
			boolean confirmation=myacc.confirmmyaccount();
				
			assertTrue(confirmation);
			logger.info("Login Successfully");
			
			Thread.sleep(2000);
			
			logger.info("*********Starting SearchProduct testcase**********");
			SearchProductPage searchproduct=new SearchProductPage(driver);
			logger.info("Enter iMac procuctname");
		    searchproduct.seacrhproductname("iMac");
		    Thread.sleep(2000);
		    logger.info("click on Searchproduct");
		    searchproduct.searchbtn();
		    
		    
		
		    ProductPage ppage=new ProductPage(driver);
		    logger.info("Valadating correct product");
		    String confirmproduct=ppage.Productimacc();
		    Assert.assertEquals("iMac",confirmproduct);
		    logger.info("product match");
		    
		    ShoppingCart shcart=new ShoppingCart(driver);
			logger.info("Adding into the cart");
			shcart.Addcartt();
			logger.info("Ready to the cart");
			shcart.Readytoaddcart();
					logger.info("Valadating Added product into the cart");
			String confirmhproductshadded=shcart.Productaddedcart();			
//			//Assert.assertEquals("Success: You have added MacBook to your shopping cart!",confirmhproductshadded);
	 Assert.assertTrue(confirmhproductshadded.startsWith("Success: You have added iMac to your shopping cart!"),
					    "Success message mismatch");   
		logger.info("product match to added into the cart");
			
		
		    logger.info("Opening Shopping cart");
		    OpenShoppingCart cart=new OpenShoppingCart(driver);
			logger.info("Click on open cart");
			cart.Openproductaddedcart();
		    logger.info("show added product into the cart");
			String showproductintocart=cart.Showproductcartdetails();
   		    Assert.assertEquals("iMac",showproductintocart);
		    logger.info("product match to added into the cart");
			
		    logger.info("View Shopping cart for checkout");
			ViewShoppingCart view=new ViewShoppingCart(driver);
			logger.info("Click on view cart");
			view.ViewCart();
			logger.info("show added product to chekcout");
			String showproductintochk=view.Checkoutlable();
			
			Assert.assertTrue(
				    showproductintochk.startsWith("Shopping Cart"),
				    "Shopping Cart label is not displayed correctly"
				);
			//Assert.assertEquals("Shopping Cart  (5.00kg)",showproductintochk);
			logger.info("product ready for checkout");	    
			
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
