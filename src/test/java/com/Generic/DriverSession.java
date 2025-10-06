package com.Generic;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class DriverSession {
	static AppiumDriver driver;
	public static AppiumDriver initAndroidSession() throws MalformedURLException
	{
	UiAutomator2Options options=new UiAutomator2Options();
	String path=System.getProperty("user.dir")+"//src//test//resources//ApiDemos-debug.apk";
	options.setCapability("appium:app", path);
	
	 URL url;
	try {
		url = new URI("http://0.0.0.0:4723").toURL();
		driver=new AndroidDriver(url,options);
	} catch (MalformedURLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (URISyntaxException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return driver;
	}
	
}
