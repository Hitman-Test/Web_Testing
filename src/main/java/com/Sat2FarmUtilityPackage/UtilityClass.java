package com.Sat2FarmUtilityPackage;

import java.util.Date;
import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class UtilityClass {
	
	// In this class use for Screenshot/ Images 
	
  public static void ScreenShotMethod(WebDriver driver, String name) throws IOException
  
  {
	   
	  Date d = new Date();
	  DateFormat d1 = new SimpleDateFormat("dd-MM-yyyy_HH-mm-ss");
	  String date = d1.format(d);
  
  TakesScreenshot ts = (TakesScreenshot)driver;
  File sourceFile = ts.getScreenshotAs(OutputType.FILE);
  File destFile = new File( "\\home\\user\\Downloads\\Testing\\Web Portal\\Scrrenshot\\" + name + date+".jp");
 // File destFile = new File( "\\home\\user\\eclipse-workspace\\Sat2Farm_Portal\\Screenshot_LoginPage\\" + name + date+".jp");
  
  // /home/user/Downloads/Testing/Web Portal/Scrrenshot
 // FileUtils.copyFile(sourceFile,destFile);
  FileHandler.copy(sourceFile, destFile);
  
  }

}


