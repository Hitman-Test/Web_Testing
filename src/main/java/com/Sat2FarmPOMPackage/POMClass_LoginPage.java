package com.Sat2FarmPOMPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POMClass_LoginPage {
	
	//  1.  Webdriver Decleared 
	private WebDriver driver;
	
	
	// 2. Finding WebElement 
	@FindBy(xpath="//input[@name='username']")
	private WebElement Username;
	
	@FindBy(xpath="//input[@name='password']")
	private WebElement Password;
	
	@FindBy(xpath= "//input[@id='submit']")
	private WebElement Submit;

	// 3. Action Performed 
	
	public void sendUsername()
	{
		Username.sendKeys("672121145");
	}
	
	
	public void sendPassword()
	{
		Password.sendKeys("Testi@1145");
	}
	
	public void ClickLoginBtn()
	{
		Submit.click();
	}
	
	
	// 4. Constructer Decared 
	public POMClass_LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
}
