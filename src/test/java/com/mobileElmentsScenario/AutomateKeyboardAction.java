package com.mobileElmentsScenario;

import java.net.MalformedURLException;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.Generic.DriverSession;
import com.Generic.MobileUtility;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class AutomateKeyboardAction  {
  @Test
  public void testKeyboardInteraction() throws MalformedURLException {
	 AppiumDriver driver = DriverSession.initAndroidSession();
	 driver.findElement(AppiumBy.accessibilityId("Views")).click();
	 WebElement area=driver.findElement(AppiumBy.id("android:id/list"));
	  MobileUtility.scrollDownUpToCount(driver,area,2);

	  driver.findElement(AppiumBy.accessibilityId("TextFields")).click();
	
	  WebElement editoption=driver.findElement(AppiumBy.id("io.appium.android.apis:id/edit"));
	  
	  //Using SendKeys
	  //editoption.sendKeys("Hello All");
	  ((AndroidDriver)driver).pressKey(new KeyEvent(AndroidKey.H));
	  ((AndroidDriver)driver).pressKey(new KeyEvent(AndroidKey.A));
	  ((AndroidDriver)driver).pressKey(new KeyEvent(AndroidKey.I));
  }
}
