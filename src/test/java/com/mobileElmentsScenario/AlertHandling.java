package com.mobileElmentsScenario;

import java.net.MalformedURLException;

import org.openqa.selenium.Alert;
import org.testng.annotations.Test;

import com.Generic.DriverSession;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class AlertHandling  {
  @Test
  public void testAlert() throws MalformedURLException {
	 AppiumDriver driver=DriverSession.initAndroidSession();
	 driver.findElement(AppiumBy.accessibilityId("App")).click();
	 driver.findElement(AppiumBy.accessibilityId("Alert Dialogs")).click();
	 driver.findElement(AppiumBy.accessibilityId("OK Cancel dialog with a message")).click();
	 Alert alt1=driver.switchTo().alert();
	  System.out.println("Alert Text is: "+alt1.getText());
	  //ok
	  alt1.accept();
	 
  }
}
