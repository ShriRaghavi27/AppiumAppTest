package com.mobileElmentsScenario;

import java.net.MalformedURLException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.Test;

import com.Generic.DriverSession;
import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class DragGestureTest {
  @Test
  public void testDragGesture() throws MalformedURLException {
	 AppiumDriver driver= DriverSession.initAndroidSession();
	 System.out.println("SessionId is: "+driver.getSessionId());
	 driver.findElement(AppiumBy.accessibilityId("Views")).click();
	 driver.findElement(AppiumBy.accessibilityId("Drag and Drop")).click();
	 WebElement ele=driver.findElement(AppiumBy.id("io.appium.android.apis:id/drag_dot_3"));
	 driver.executeScript("mobile:dragGesture", ImmutableMap.of(
			 "elementId",((RemoteWebElement)ele).getId(),
			 "endX",619,
			 "endY",1029
			 ));
	System.out.println("Dragging on the element is completed");
	String text = driver.findElement(AppiumBy.id("io.appium.android.apis:id/drag_result_text")).getText();
	System.out.println("Result text is: "+text);
  }
}
