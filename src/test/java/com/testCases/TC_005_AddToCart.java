package com.testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.pageObjects.OpenShoppingCart;
import com.pageObjects.ProductPage;
import com.pageObjects.SearchHomeProduct;
import com.pageObjects.ShoppingCart;
import com.pageObjects.ViewShoppingCart;
import com.testBase.TestBase;

public class TC_005_AddToCart extends TestBase{
	
	@Test
	public void AddCart()
	{
		try
		{
			SearchHomeProduct searchhomeproduct=new SearchHomeProduct(driver);
			logger.info("Click on MacBook product");
			searchhomeproduct.seacrhhomeproductname();
			
			ProductPage hppage=new ProductPage(driver);
			logger.info("Valadating correct product");
			String confirmhproduct=hppage.Productmacbook();
			
			ShoppingCart shcart=new ShoppingCart(driver);
			logger.info("Adding into the cart");
			shcart.Addcart();
			logger.info("Valadating Added product into the cart");
			String confirmhproductshadded=shcart.Productaddedcart();		
		
			//Assert.assertEquals("Success: You have added MacBook to your shopping cart!",confirmhproductshadded);
		 Assert.assertTrue(confirmhproductshadded.startsWith("Success: You have added MacBook to your shopping cart!"),
					    "Success message mismatch"
					);   
			logger.info("product match to added into the cart");
			
			OpenShoppingCart cart=new OpenShoppingCart(driver);
			logger.info("Click on open cart");
			cart.Openproductaddedcart();
			logger.info("show added product into the cart");
			String showproductintocart=cart.Showproductcartdetails();
			Assert.assertEquals("MacBook",showproductintocart);
			logger.info("product match to added into the cart");
			
			
			ViewShoppingCart view=new ViewShoppingCart(driver);
			logger.info("Click on view cart");
			view.ViewCart();
			logger.info("show added product to chekcout");
			String showproductintochk=view.Checkoutlable();
			Assert.assertEquals("Shopping Cart  (0.00kg)",showproductintochk);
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
