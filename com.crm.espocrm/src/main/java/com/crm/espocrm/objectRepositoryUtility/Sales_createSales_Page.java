package com.crm.espocrm.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Sales_createSales_Page {

public WebDriver driver = null;
	
	public Sales_createSales_Page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@data-name='quoteName']")
	private WebElement quotesSearchTF;
	
	@FindBy(xpath="//div[@data-index='0']")
	private WebElement quoteName;
	
	@FindBy(xpath="//input[@data-name='quoteName']/../span/button/i[@class='fas fa-angle-up']")
	private WebElement quoteDD;
	
	@FindBy(xpath="//span[text()='All']/ancestor::div[@class='input-group']/input")
	private WebElement quotesSearchDDTF;
	
	@FindBy(xpath="//span[text()='All']/ancestor::div[@class='input-group']/div[@class='input-group-btn']/button")
	private WebElement quoteSearchDDIcon;
	
	@FindBy(xpath="//td[@data-name='name']/a")
	private WebElement firstRowQuote;
	
	public WebElement getFirstRowQuote() {
		return firstRowQuote;
	}

	public WebElement getQuoteDD() {
		return quoteDD;
	}

	public WebElement getQuotesSearchDDTF() {
		return quotesSearchDDTF;
	}

	public WebElement getQuoteSearchDDIcon() {
		return quoteSearchDDIcon;
	}

	public WebElement getQuoteName() {
		return quoteName;
	}

	@FindBy(xpath = "//button[text()='Save']")
	private WebElement saveButton;

	public WebElement getQuotesSearchTF() {
		return quotesSearchTF;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}

	public void createSalesOrder(String quoteName) throws InterruptedException {
		//getQuotesSearchTF().sendKeys(quoteName);
		getQuoteDD().click();
		getQuotesSearchDDTF().sendKeys(quoteName);
		getQuoteSearchDDIcon().click();
		getFirstRowQuote().click();
		Thread.sleep(1000);
		getSaveButton().click();
	}
	
}
