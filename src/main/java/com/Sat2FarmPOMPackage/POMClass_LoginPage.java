package com.Sat2FarmPOMPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.SendKeysAction;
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
	
	@FindBy(xpath= "//button[normalize-space()='OK']")
	private WebElement ErrorMessage;
	
	@FindBy(xpath="//a[@id='forgotPasswordLink']") 
	private WebElement ForgotPassword;

	@FindBy (xpath = "//input[@id='swal2-input']")
	private WebElement ForgotPasswordTextBox;
	
	@FindBy ( xpath ="//button[normalize-space()='Submit']")
	private WebElement ForgotPasswordSubmitBtn;
	
	@FindBy (xpath ="//button[normalize-space()='Cancel']")
	private WebElement ForgotPasswordCancleBtn;
	
	
	// 3. Action Performed 
	
	public void sendUsername()
	{
		Username.sendKeys("1111199990");
	}
	
	
	public void sendPassword()
	{
		Password.sendKeys("test@9990");
	}
	
	public void ClickLoginBtn()
	{
		Submit.click();
	}
	
	public void ClickOKErrorMessage()
	{
		ErrorMessage.click();
	}
	
	public void ClickForgotPassword()
	{
		ForgotPassword.click();
	}
	
	public void sendPhoneNumberTextBoxForgotPassword()
	{
		ForgotPasswordTextBox.sendKeys("672121145");
	}

	public void ClickSubmitBtnForgotPassword()
	{
		ForgotPasswordSubmitBtn.click();
	}
	
	public void ClickCanclebtnForgotPassword()
	{
		ForgotPasswordCancleBtn.click();
	}
	
	
	// 4. Constructer Decared 
	public POMClass_LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	// POM Class follow the Four steps 
	
	// 1. Private WebDriver driver 
		// 2. Finding WebElement 
		// 3. Action Performed 
		// Constructer Created 
}