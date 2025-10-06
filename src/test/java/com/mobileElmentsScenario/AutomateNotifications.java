package com.mobileElmentsScenario;

import java.net.MalformedURLException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.Generic.DriverSession;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class AutomateNotifications {
	  @Test
	  public void testNotifications() throws MalformedURLException {
		  AppiumDriver driver = DriverSession.initAndroidSession();
		 ((AndroidDriver)driver).openNotifications();
		 
		 List<WebElement> list = driver.findElements(AppiumBy.accessibilityId("android:id/title"));
		 System.out.println("Current Notifications in Device");
		 for(WebElement i:list) {
			 System.out.println(i.getText());
		 }
		 
  }
}
