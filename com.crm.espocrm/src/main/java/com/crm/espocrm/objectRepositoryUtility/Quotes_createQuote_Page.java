package com.crm.espocrm.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.espocrm.webdriverUtility.WebDriverUtility;

public class Quotes_createQuote_Page {
	
public WebDriver driver = null;
	
	public Quotes_createQuote_Page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@data-name='opportunityName']")
	private WebElement opportunityTF;
	
	@FindBy(xpath="//div[@data-index='0']")
	private WebElement opportunityName;
	
	public WebElement getOpportunityName() {
		return opportunityName;
	}

	@FindBy(xpath = "//button[text()='Save']")
	private WebElement saveButton;

	public WebElement getOpportunityTF() {
		return opportunityTF;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}
	
	public void createQuote(String opportunityName) throws InterruptedException {
		getOpportunityTF().sendKeys(opportunityName);
		WebDriverUtility wLib = new WebDriverUtility();
		wLib.doubleClickOperation(driver, getOpportunityName());
		Thread.sleep(1000);
		getSaveButton().click();
		
	}
}
