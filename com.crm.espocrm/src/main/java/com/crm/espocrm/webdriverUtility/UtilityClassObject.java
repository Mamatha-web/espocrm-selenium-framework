package com.crm.espocrm.webdriverUtility;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

public class UtilityClassObject {
	
	public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	public static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
	
	public static void  setDriver(WebDriver actDriver) {
		driver.set(actDriver);
	}

	public static WebDriver  getDriver() {
		return driver.get();
	}
	
	public static void setTest(ExtentTest actTest)
	{
		test.set(actTest);
	}
	
	public static ExtentTest getTest() {
		return test.get();
	}
}
