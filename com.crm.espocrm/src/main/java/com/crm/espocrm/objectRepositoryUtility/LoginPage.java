package com.crm.espocrm.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver;
	
	@FindBy(name="username")
	private WebElement usernameTxtFeild;
	
	@FindBy(name="password")
	private WebElement passwordTxtFeild;
	
	@FindBy(id="btn-login")
	private WebElement loginButton;
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public WebElement getUsernameTxtFeild() {
		return usernameTxtFeild;
	}

	public WebElement getPasswordTxtFeild() {
		return passwordTxtFeild;
	}

	public WebElement getLoginButton() {
		return loginButton;
	}
	
	public void loginToApplication(WebDriver driver , String username, String password) {
		getUsernameTxtFeild().sendKeys(username);
		getPasswordTxtFeild().sendKeys(password);
		getLoginButton().click();
	}
}
