package com.Sat2FarmTestPackage;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.Sat2FarmUtilityPackage.UtilityClass;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestBaseClass {
	
	WebDriver driver;
	
	@BeforeMethod
	
	public void SetUP() throws IOException {
		
	   WebDriverManager.chromedriver().setup();
	   driver = new ChromeDriver();
	
//	public static void main(String[]args) throws IOException {
//		
//		WebDriverManager.chromedriver().setup();
//		WebDriver driver = new ChromeDriver();
//		
		System.out.println("Open the Browser");
		
		
		driver.manage().window().maximize();
        System.out.println("Maximize the browser");
        
        driver.get("https://sat2farm.com/");
        System.out.println("Open Url");
        
        UtilityClass.ScreenShotMethod(driver, "LOginPage");
		System.out.println("Screenshot is generated");
       
	}
		
		@AfterMethod
		
		public void tearDown()
		{
			driver.quit();
			System.out.println("Browser is Closed");
			
			System.out.println("End of Program");
			
		}
		
		
		
	

}
