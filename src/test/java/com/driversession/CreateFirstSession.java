package com.driversession;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class CreateFirstSession{
  @Test
  public void testDriverSession() throws MalformedURLException, URISyntaxException 
  {
	  //first pass desired capabilities to the server
	  DesiredCapabilities cap=new DesiredCapabilities();
	  cap.setCapability("platformName","Android");
	  cap.setCapability("appium:automationName","uiautomator2");
	  cap.setCapability("appium:deviceName","pixel_4");
	  cap.setCapability("appium:udid","emulator-5554");
	  String path=System.getProperty("user.dir")+"//src//test//resources//ApiDemos-debug.apk";
	  cap.setCapability("appium:app", path);
	  
	  //server details
	  URL url=new URI("http://0.0.0.0:4723").toURL();
	  
	  //create a appium driver session
	  AppiumDriver driver=new AndroidDriver(url,cap);
	  System.out.println("Session Id: "+driver.getSessionId());
  }

@Test
public void testSession() throws MalformedURLException, URISyntaxException
{
	  UiAutomator2Options options=new UiAutomator2Options();
	  options.setPlatformName("Android");
	  
	  String path=System.getProperty("user.dir")+"//src//test//resources//ApiDemos-debug.apk";
	  options.setCapability("appium:app",path);
	  
	  
	  //server details
	  //URL url=new URL("http://0.0.0.0:4723");
	  URL url=new URI("http://0.0.0.0:4723").toURL();
	  //create session
	  AppiumDriver driver=new AndroidDriver(url,options);
	  System.out.println("Session id is: "+driver.getSessionId());
}
@Test
public void print()
{
	System.out.println("hi");
}
}
