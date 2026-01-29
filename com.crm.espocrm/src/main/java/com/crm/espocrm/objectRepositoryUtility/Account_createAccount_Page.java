package com.crm.espocrm.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Account_createAccount_Page {

	WebDriver driver = null;

	public Account_createAccount_Page(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@data-name='name']")
	private WebElement name;

	@FindBy(xpath= "//input[@type='email']")
	private WebElement email;
	
	@FindBy(xpath="//input[@data-name='website']")
	private WebElement website;
	
	@FindBy(xpath = "//button[@data-name='save']")
	private WebElement saveButton;
	
	@FindBy(xpath = "(//button[@data-name='save'])[2]")
	private WebElement secondSaveButton;

	public WebElement getName() {
		return name;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getWebsite() {
		return website;
	}

	public WebElement getSecondSaveButton() {
		return secondSaveButton;
	}
	
	public WebElement getSaveButton() {
		return saveButton;
	}
	
	public WebElement getname() {
		return name;
	}
	
	public void createAccount(String name) throws InterruptedException {
		getname().sendKeys(name);
		getSaveButton().click();
	}
	
	public void createAccountInSubModule(String name) throws InterruptedException {
		getname().sendKeys(name);
		getSecondSaveButton().click();
	}
	
	
}
