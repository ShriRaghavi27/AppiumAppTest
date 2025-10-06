package com.mobileElmentsScenario;

import java.net.MalformedURLException;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.Generic.DriverSession;
import com.Generic.MobileUtility;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class TestToggleWifi_Data_AirplaneMode {
	  @Test
	  public void testSetup() throws MalformedURLException {
		  AppiumDriver driver = DriverSession.initAndroidSession();
			 ((AndroidDriver)driver).toggleWifi();
			/* WebElement area=driver.findElement(AppiumBy.id("com.android.systemui:id/tile_page"));
			  MobileUtility.swipeDown(driver,area);
			 ((AndroidDriver)driver).toggleData();
			 ((AndroidDriver)driver).toggleAirplaneMode();*/
  }
}
