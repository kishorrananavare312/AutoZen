package com.testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.pageObjects.ProductPage;
import com.pageObjects.SearchHomeProduct;
import com.testBase.TestBase;

public class TC_004_SearchHomeProduct extends TestBase{
	
	@Test
	public void homeproduct() {
		
		try
		{			
			SearchHomeProduct searchhomeproduct=new SearchHomeProduct(driver);
			logger.info("Click on MacBook product");
			searchhomeproduct.seacrhhomeproductname();
			
			ProductPage hppage=new ProductPage(driver);
			logger.info("Valadating correct product");
			String confirmhproduct=hppage.Productmacbook();
			    
		   Assert.assertEquals("MacBook",confirmhproduct);
		   logger.info("product match");		
		}
		catch(AssertionError ae)
		{
			logger.error("Exception occurred during confirm product name: " + ae.getMessage());
		    String screenshotPath = CaptureScreen("homeproductunmatch");
		    logger.info("Screenshot taken: " + screenshotPath);
		    Assert.fail("Assertion Failed: " + ae.getMessage());
		}
	}

}
