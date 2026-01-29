package com.crm.espocrm.baseClassUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.Status;
import com.crm.espocrm.databaseUtility.DataBaseUtility;
import com.crm.espocrm.fileUtility.ExcelUtility;
import com.crm.espocrm.fileUtility.FileUtility;
import com.crm.espocrm.objectRepositoryUtility.HomePage;
import com.crm.espocrm.objectRepositoryUtility.LoginPage;
import com.crm.espocrm.webdriverUtility.JavaUtility;
import com.crm.espocrm.webdriverUtility.UtilityClassObject;
import com.crm.espocrm.webdriverUtility.WebDriverUtility;

@Listeners(com.crm.espocrm.listenerUtility.ListenerImplementation.class)

public class BaseClass {
	public WebDriver driver= null;
	public DataBaseUtility dLib = new DataBaseUtility();
	public FileUtility fLib = new  FileUtility();
	public WebDriverUtility wLib = new WebDriverUtility();
	public ExcelUtility eLib = new ExcelUtility();
	public JavaUtility jLib = new JavaUtility();
	@BeforeSuite
	public void connectToDatabase() throws Throwable {
		dLib.getDbConnection();
		System.out.println("Connected to DataBase");
	}

	
	@Parameters	("browser")
	@BeforeClass(alwaysRun= true)
	public void launchingBrowser(@Optional("chrome") String browser) throws Throwable {
		
		String BROWSER;
		if(browser!=null && !browser.isEmpty()) {
		BROWSER = browser;
		}
		else{
			BROWSER = fLib.getDataFromPropertiesFile("browser");
		}
		
		if (BROWSER.equalsIgnoreCase("chrome"))
			driver = new ChromeDriver();
		else if (BROWSER.equalsIgnoreCase("edge"))
			driver = new EdgeDriver();
		else if (BROWSER.equalsIgnoreCase("firefox"))
			driver = new FirefoxDriver();
		else 
			driver= new EdgeDriver();
		UtilityClassObject.setDriver(driver);
		System.out.println("Browser launched: "+ BROWSER);
		wLib.maximizeWindow(driver);
		
	}

	@BeforeMethod(alwaysRun= true)
	public void loginToApp() throws Throwable {
		String username= fLib.getDataFromPropertiesFile("username");
		String password = fLib.getDataFromPropertiesFile("password");
		String url = fLib.getDataFromPropertiesFile("url");
		wLib.accessToApplication(driver, url);
		wLib.waitForPageToLoad(driver);
		LoginPage lp = new LoginPage(driver);
		lp.loginToApplication(driver, username, password);
		System.out.println("Login to Application");
	}

	@AfterMethod(alwaysRun= true)
	public void signOut() {

		HomePage hp = new HomePage(driver);
		hp.logOutOperation();
		System.out.println("Logged out from Application");
	}

	@AfterClass(alwaysRun= true)
	public void closeBrowser() {
		driver.quit();
		System.out.println("Browser Closed");
	}

	@AfterSuite(alwaysRun= true)
	public void closeDataBaseConnection() throws Throwable {
		dLib.closeDbConnection();
		System.out.println("Database Connection closed");

	}

}
