package com.crm.espocrm.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Lead_Convert_Page {

	public WebDriver driver;
	
	public Lead_Convert_Page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[text()='Account']/preceding-sibling::input")
	private WebElement accountCheckbox;
	
	@FindBy(xpath="//span[text()='Contact']/preceding-sibling::input")
	private WebElement contactCheckbox;
	
	@FindBy(xpath="//span[text()='Opportunity']/preceding-sibling::input")
	private WebElement opportunityCheckbox;
	
	@FindBy(xpath="//button[@data-action='convert']")
	private WebElement covertButton;
	
	@FindBy(xpath="//button[@data-action='cancel']")
	private WebElement cancelButton;

	@FindBy(xpath="(//input[@data-name='name'])[2]")
	private WebElement opprtunityNameTF;
	
	@FindBy(xpath="//input[@data-name='closeDate']")
	private WebElement closeDateTF;
	
	public WebElement getCloseDateTF() {
		return closeDateTF;
	}

	public WebElement getOpprtunityNameTF() {
		return opprtunityNameTF;
	}

	public WebElement getAccountCheckbox() {
		return accountCheckbox;
	}

	public WebElement getContactCheckbox() {
		return contactCheckbox;
	}

	public WebElement getOpportunityCheckbox() {
		return opportunityCheckbox;
	}

	public WebElement getCovertButton() {
		return covertButton;
	}

	public WebElement getCancelButton() {
		return cancelButton;
	}
	
	public void convertLeadIntoACO(String oppName, String closeDate) {
		getAccountCheckbox().click();
		System.out.println("Lead====>Account");
		getContactCheckbox().click();;
		System.out.println("Lead====>Contact");
		getOpportunityCheckbox().click();
		System.out.println("Lead====>Opportunity");
		getOpprtunityNameTF().sendKeys(oppName);
		getCloseDateTF().sendKeys(closeDate);
		getCovertButton().click();
		
	}

}

