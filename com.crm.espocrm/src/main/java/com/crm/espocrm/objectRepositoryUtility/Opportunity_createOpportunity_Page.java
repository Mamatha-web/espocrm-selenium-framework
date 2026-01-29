package com.crm.espocrm.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Opportunity_createOpportunity_Page {

	WebDriver driver = null;

	public Opportunity_createOpportunity_Page(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//input[@data-name='name']")
	private WebElement name;
	
	@FindBy(xpath= "//input[@data-name='accountName']")
	private WebElement accountsTF;

	@FindBy(xpath= "//div[@data-name='account']/descendant::i[@class='fas fa-angle-up']")
	private WebElement accountsDD;
	
	@FindBy(xpath="//div[@data-name='contacts']/descendant::input")
	private WebElement contactsTF;
	
	@FindBy(xpath= "//div[@data-name='contacts']/descendant::span[@class='fas fa-angle-up']")
	private WebElement contactsDD;
	
	@FindBy(xpath = "//label[@data-name='assignedUser']/following-sibling::div")
	private WebElement assignedUserDD;

	@FindBy(xpath = "//label[@data-name='teams']/following-sibling::div")
	private WebElement teamsDD;
	
	@FindBy(xpath = "//input[@data-name='assignedUserName']/following-sibling::img")
	private WebElement assignedUserTF;

	@FindBy(xpath = "//div[@data-name='teams']//input")
	private WebElement teamsTF;
	
	@FindBy(xpath = "//input[@data-name='amount']")
	private WebElement amountTF;

	@FindBy(xpath = "//button[@data-name='save']")
	private WebElement saveButton;
	
	@FindBy(xpath = "(//button[@data-name='save'])[2]")
	private WebElement secondSaveButton;

	@FindBy(xpath= "//input[@data-name='closeDate']")
	private WebElement closeDateTF;
	
	public WebElement getName() {
		return name;
	}

	public WebElement getAccountsTF() {
		return accountsTF;
	}

	public WebElement getAccountsDD() {
		return accountsDD;
	}

	public WebElement getAssignedUserDD() {
		return assignedUserDD;
	}

	public WebElement getTeamsDD() {
		return teamsDD;
	}
	
	public WebElement getAssignedUserTF() {
		return assignedUserTF;
	}

	public WebElement getTeamsTF() {
		return teamsTF;
	}

	public WebElement getSecondSaveButton() {
		return secondSaveButton;
	}
	
	public WebElement getSaveButton() {
		return saveButton;
	}
	
	public WebElement getContactsTF() {
		return contactsTF;
	}

	public WebElement getContactsDD() {
		return contactsDD;
	}

	public WebElement getAmountTF() {
		return amountTF;
	}

	public WebElement getCloseDateTF() {
		return closeDateTF;
	}

	public void createOpportunity(String name , String amount, String closeDate) {
		getName().sendKeys(name);
		getAmountTF().sendKeys(amount);
		getCloseDateTF().sendKeys(closeDate);
		getSaveButton().click();
	}
	public void createOpportunityFromSubModule(String name , String amount, String closeDate) {
		getName().sendKeys(name);
		getAmountTF().sendKeys(amount);
		getCloseDateTF().sendKeys(closeDate);
		getSecondSaveButton().click();
	}
}
