package com.crm.espocrm.objectRepositoryUtility;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Contact_createContact_Page {

	WebDriver driver = null;

	public Contact_createContact_Page(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//input[@data-name='firstName']")
	private WebElement firstName;

	@FindBy(xpath = "//input[@data-name='lastName']")
	private WebElement lastName;
	
	@FindBy(xpath= "//div[@data-name='accounts']/div[@class='input-group add-team']/input")
	private WebElement accountsTF;

	@FindBy(xpath= "//div[@data-name='accounts']/descendant::span[@class='fas fa-angle-up']")
	private WebElement accountsDD;
	
	@FindBy(xpath="//div[@data-index='0']")
	private WebElement accountName;
	

	@FindBy(xpath = "//label[@data-name='assignedUser']/following-sibling::div")
	private WebElement assignedUserDD;

	@FindBy(xpath = "//label[@data-name='teams']/following-sibling::div")
	private WebElement teamsDD;
	
	@FindBy(xpath = "//input[@data-name='assignedUserName']/following-sibling::img")
	private WebElement assignedUserTF;

	@FindBy(xpath = "//div[@data-name='teams']//input")
	private WebElement teamsTF;
	
	@FindBy(xpath = "//input[@autocomplete='espo-phoneNumber']")
	private WebElement phoneNumber;

	@FindBy(xpath = "//input[@data-name='addressCountry']")
	private WebElement countryTF;

	@FindBy(xpath = "//input[@autocomplete='espo-emailAddress']")
	private WebElement emailTF;
	
	@FindBy(xpath = "//button[text()='Save']")
	private WebElement saveButton;

	public WebElement getFirstName() {
		return firstName;
	}

	public WebElement getLastName() {
		return lastName;
	}

	public WebElement getAccountsTF() {
		return accountsTF;
	}

	public WebElement getAccountsDD() {
		return accountsDD;
	}

	public WebElement getAccountName() {
		return accountName;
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

	public WebElement getPhoneNumber() {
		return phoneNumber;
	}

	public WebElement getCountryTF() {
		return countryTF;
	}

	public WebElement getEmailTF() {
		return emailTF;
	}
	
	public WebElement getSaveButton() {
		return saveButton;
	}
	public void createContact(String firstName , String lastName) {
		getFirstName().sendKeys(firstName);
		getLastName().sendKeys(lastName);
		getSaveButton().click();
	}
	public void createContact(String firstName, String lastName, String accountName) throws InterruptedException {
		getFirstName().sendKeys(firstName);
		getLastName().sendKeys(lastName);
		getAccountsTF().sendKeys(accountName);
		getAccountName().click();
		Thread.sleep(500);
		getSaveButton().click();

	}
}
