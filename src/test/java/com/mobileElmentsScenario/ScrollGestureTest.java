package com.mobileElmentsScenario;

import java.net.MalformedURLException;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.Generic.DriverSession;
import com.Generic.MobileUtility;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class ScrollGestureTest {
  @Test
  public void testScroll() throws MalformedURLException, InterruptedException {
	//create  a driver session
	  AppiumDriver driver=DriverSession.initAndroidSession();
	  
	  //view
	  driver.findElement(AppiumBy.accessibilityId("Views")).click();
	  WebElement area=driver.findElement(AppiumBy.id("android:id/list"));
	  /*scroll
	  driver.executeScript("mobile:scrollGesture",ImmutableMap.of(
			  "elementId",((RemoteWebElement)area).getId(),
			  "direction","down",
			  "percent",1.0
			  ));*/
	  
	  MobileUtility.scrollDownUpToCount(driver, area, 3);
	  
	  Thread.sleep(2000);
	   MobileUtility.scrollUp(driver, area);
	  
	  System.out.println("Scroll down is complted!");
  }
}
