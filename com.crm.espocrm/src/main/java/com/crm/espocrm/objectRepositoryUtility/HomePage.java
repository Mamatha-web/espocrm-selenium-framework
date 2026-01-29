package com.crm.espocrm.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.espocrm.webdriverUtility.WebDriverUtility;

public class HomePage {
	
	public WebDriver driver = null;
	public WebDriverUtility wLib = new WebDriverUtility();
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//li[@data-name='Account']")
	private WebElement accountsIcon;
	
	@FindBy(xpath="//li[@data-name='Contact']/a/span/span")
	private WebElement contactsIcon;

	@FindBy(xpath="//li[@data-name='Lead']/a/span/span")
	private WebElement leadsIcon;

	@FindBy(xpath="//li[@data-name='Opportunity']/a/span/span")
	private WebElement opportunitiesIcon;

	@FindBy(xpath="//a[@title='Menu']")
	private WebElement menuIcon;
	
	@FindBy(xpath="//a[text()='Log Out']")
	private WebElement logoutIcon;
	
	@FindBy(xpath="//a[@class='side-menu-button']/span")
	private WebElement lsMenuBtn;

	@FindBy(xpath="//li[@class='dropdown more']/a/span")
	private WebElement dropdownToggle;
	
	@FindBy(xpath="//span[text()='Sales & Purchases']")
	private WebElement salesAndPurchaseText;
	
	@FindBy(xpath="//span[text()='Quotes']")
	private WebElement quotesText;
	
	@FindBy(xpath="//span[text()='Sales Orders']")
	private WebElement salesOrdersText;
	
	@FindBy(xpath="//span[text()='Invoices']")
	private WebElement invoicesText;
	
	@FindBy(xpath="//span[text()='Purchase Orders']")
	private WebElement purchaseOrdersText;
	
	public WebElement getLsMenuBtn() {
		return lsMenuBtn;
	}

	public WebElement getAccountsIcon() {
		return accountsIcon;
	}

	public WebElement getContactsIcon() throws InterruptedException {
		Thread.sleep(1000);
		return contactsIcon;
	}

	public WebElement getLeadsIcon() throws InterruptedException {
		Thread.sleep(1000);
		return leadsIcon;
	}

	public WebElement getOpportunitiesIcon() throws InterruptedException {
		return opportunitiesIcon;
	}

	public WebElement getMenuIcon() {
		return menuIcon;
	}

	public WebElement getLogoutIcon() {
		return logoutIcon;
	}
	

	public WebElement getDropdownToggle() {
		return dropdownToggle;
	}

	public WebElement getSalesAndPurchaseText() {
		return salesAndPurchaseText;
	}

	public WebElement getQuotesText() {
		return quotesText;
	}

	public WebElement getSalesOrdersText() {
		return salesOrdersText;
	}

	public WebElement getInvoicesText() {
		return invoicesText;
	}

	public WebElement getPurchaseOrdersText() {
		return purchaseOrdersText;
	}

	public void logOutOperation() {
		getMenuIcon().click();
		getLogoutIcon().click();
	}
	
	
	

}
