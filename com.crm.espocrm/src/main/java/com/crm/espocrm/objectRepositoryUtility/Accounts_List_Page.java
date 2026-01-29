package com.crm.espocrm.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.espocrm.webdriverUtility.WebDriverUtility;

public class Accounts_List_Page {

	WebDriver driver = null;

	@FindBy(xpath = "//div[@class='page-header']/following-sibling::div[@class='search-container']/descendant::input[@type='search']")
	private WebElement accountsSearchTF;

	@FindBy(xpath = "//span[@class='fas fa-search']")
	private WebElement searchIcon;

	@FindBy(xpath = "//span[text()='Create Account']")
	private WebElement createAccountIcon;

	@FindBy(xpath = "//td[@data-name='name'][1]/a")
	private WebElement firstRowData;

	public WebElement getFirstRowData() {
		return firstRowData;
	}

	public WebElement getAccountsSearchTF() {
		return accountsSearchTF;
	}

	public WebElement getSearchIcon() {
		return searchIcon;
	}

	public WebElement getCreateAccountIcon() {
		return createAccountIcon;
	}

	public Accounts_List_Page(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void searchAccount(String name) throws InterruptedException {
		getAccountsSearchTF().clear();
		getAccountsSearchTF().sendKeys(name);
		getSearchIcon().click();
		Thread.sleep(500);
		getFirstRowData().click();
	}

}
