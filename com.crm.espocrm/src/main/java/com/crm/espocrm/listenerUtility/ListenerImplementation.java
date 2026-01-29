package com.crm.espocrm.listenerUtility;

import java.io.IOException;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.crm.espocrm.webdriverUtility.JavaUtility;
import com.crm.espocrm.webdriverUtility.UtilityClassObject;
import com.crm.espocrm.webdriverUtility.WebDriverUtility;

public class ListenerImplementation implements ISuiteListener, ITestListener {
	ExtentReports report;
	ExtentTest test;

	@Override
	public void onStart(ISuite suite) {
		ExtentSparkReporter spark = new ExtentSparkReporter("./espoCRM_Report/report.html");
		spark.config().setTheme(Theme.DARK);
		spark.config().setDocumentTitle("EspoCRM Report");
		spark.config().setReportName("espoCrm Automation Execution Report");
		spark.config().setTimeStampFormat("dd-MM-yyyy HH-mm-ss");

		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("Project", "espoCRM Automation");
		report.setSystemInfo("Tester", "Mamatha");
		report.setSystemInfo("OS", "Windows-10");
		report.setSystemInfo("Java-version", "21");

	}

	@Override
	public void onTestStart(ITestResult result) {
		test = report.createTest(result.getMethod().getMethodName());
		UtilityClassObject.setTest(test);

	}

	@Override
	public void onTestSuccess(ITestResult result) {

		test.log(Status.PASS, result.getMethod().getMethodName());
	}

	@Override
	public void onTestFailure(ITestResult result) {
		test.log(Status.FAIL, result.getThrowable());
		String timeStamp = new JavaUtility().getSystemDateMMddyyyyhhmmss();
		try {
			String path = new WebDriverUtility().captureWebPageScreenshot(UtilityClassObject.getDriver(), timeStamp);
			test.addScreenCaptureFromPath(path);
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test.log(Status.SKIP, result.getMethod().getMethodName());

	}

	@Override
	public void onFinish(ISuite suite) {
		report.flush();
	}

}
