package com.mobileElmentsScenario;

import java.net.MalformedURLException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.Test;

import com.Generic.DriverSession;
import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class LongClickGestureTest  {
  @Test
  public void testLongClick() throws MalformedURLException {
	  AppiumDriver driver=DriverSession.initAndroidSession();
	  driver.findElement(AppiumBy.accessibilityId("Views")).click();
	  driver.findElement(AppiumBy.accessibilityId("Drag and Drop")).click();
	  WebElement ele=driver.findElement(AppiumBy.xpath("//android.view.View[@resource-id=\"io.appium.android.apis:id/drag_dot_1\"]"));
	  driver.executeScript("mobile:longClickGesture", ImmutableMap.of(
			  "elementId",((RemoteWebElement)ele).getId(),
			  "duration",4000
			  ));
	  System.out.println("Long click gesture is completed!");
  }
}
