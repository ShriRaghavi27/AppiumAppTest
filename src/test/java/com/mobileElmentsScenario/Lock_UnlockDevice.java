package com.mobileElmentsScenario;

import java.net.MalformedURLException;

import org.openqa.selenium.ScreenOrientation;
import org.testng.annotations.Test;

import com.Generic.DriverSession;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class Lock_UnlockDevice {
	  @Test
	  public void testLock_Unlock_rotate() throws MalformedURLException {
		  AppiumDriver driver = DriverSession.initAndroidSession();
			 ((AndroidDriver)driver).lockDevice();
			 ((AndroidDriver)driver).unlockDevice();
			 ((AndroidDriver)driver).rotate(ScreenOrientation.LANDSCAPE);
			 ((AndroidDriver)driver).rotate(ScreenOrientation.PORTRAIT);
  }
}
