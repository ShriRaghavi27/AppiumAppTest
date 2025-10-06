package com.mobileElmentsScenario;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;
import com.Generic.DriverSession;
import io.appium.java_client.AppiumDriver;

public class TestSceenshot {
	  @Test
	  public void takeScreensho() throws MalformedURLException {
		  AppiumDriver driver = DriverSession.initAndroidSession();
		  TakesScreenshot ts=(TakesScreenshot)driver;
			File temp=ts.getScreenshotAs(OutputType.FILE);
			File dest=new File(System.getProperty("user.dir")+"//Screenshots//APIDemos"+System.currentTimeMillis()+".png");
			try {
				FileHandler.copy(temp,dest);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
  }
	  
}
