package com.mobileElmentsScenario;

import java.net.MalformedURLException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.Test;

import com.Generic.DriverSession;
import com.Generic.MobileUtility;
import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class SwipeGestureTest  {
  @Test
  public void testSwipeGesture() throws MalformedURLException {
	  AppiumDriver driver= DriverSession.initAndroidSession();
	  driver.findElement(AppiumBy.accessibilityId("Views")).click();
	  driver.findElement(AppiumBy.accessibilityId("Gallery")).click();
	  driver.findElement(AppiumBy.accessibilityId("1. Photos")).click();
	  WebElement ele = driver.findElement(AppiumBy.className("android.widget.Gallery"));
	  MobileUtility.swipeLeft(driver, ele);
	  System.out.println("swipe Gesture is completed");
  }
}
