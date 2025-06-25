package com.Sat2FarmTestPackage;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestClass_Verify_Login_Functionality extends TestBaseClass
{
	
	
	@Test()
	public void VerifyTheTitleName()
	{
		//Apply for Validation 
		

		// validation
		    System.out.println("Apply the validation");
		    
		   String actualTitle = driver.getTitle(); 
		   System.out.println("Actual Tilte-->"+actualTitle);
		   
		   String expectedTitleMyFarmP= "Sat2Farm-Portal";
		   String expectedTitleSuperAdmin="Sat2Farm-SuperAdmin";
		   String expectedTitleAdmin = "Sat2Farm-Admin";
		   
		 
		    
		 // Hard Asseration    
		//    Assert.assertEquals(actualTitle, expectedTitle,"Mismatch of Title");
		
		    
	 Assert.assertTrue(actualTitle.equals(expectedTitleMyFarmP)|| actualTitle.equals(expectedTitleSuperAdmin)||actualTitle.equals(expectedTitleSuperAdmin), "Mismatch of the Title--> Actual Title is" +actualTitle);
		   
	}
}



//@Test()
//public void Verify_The_MyFarmPage_Title() {
//    // Apply for Validation 
//    System.out.println("Apply the validation");
//
//    // Get actual title from browser
//    String actualTitle = driver.getTitle();
//    System.out.println("Actual Title --> " + actualTitle);
//
//    // Define expected titles for different environments
//    String expectedTitleDev = "Sat2Farm-Portal-Dev";
//    String expectedTitlePO = "Sat2Farm-Portal-PO";
//    String expectedTitleBA = "Sat2Farm-Portal-BA";
//
//    // Soft validation using if-else
//    if (actualTitle.equals(expectedTitleDev) || 
//        actualTitle.equals(expectedTitlePO) || 
//        actualTitle.equals(expectedTitleBA)) {
//        System.out.println("Title matched successfully.");
//    } else {
//        Assert.fail("Mismatch of Title. Actual title is: " + actualTitle);
//    }

      


        // Hard Asseration

//        Assert.assertTrue(
//	    actualTitle.equals(expectedTitleDev) || 
//	    actualTitle.equals(expectedTitlePO) || 
//	    actualTitle.equals(expectedTitleBA),
//	    "Mismatch of Title. Actual title is: " + actualTitle
//	);


//}

