package com.crm.espocrm.objectRepositoryUtility;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.espocrm.webdriverUtility.WebDriverUtility;

public class Lead_createLead_Page {

	WebDriverUtility wLib = new WebDriverUtility();

	public WebDriver driver = null;

	public Lead_createLead_Page(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@data-name='firstName']")
	private WebElement firstName;

	@FindBy(xpath = "//input[@data-name='lastName']")
	private WebElement lastName;

	@FindBy(xpath = "//input[@data-name='accountName']")
	private WebElement accountName;

	@FindBy(xpath = "//input[@data-name='title']")
	private WebElement title;

	@FindBy(xpath = "//select[@data-name='status']")
	private WebElement statusDropDown;

	@FindBy(xpath = "//div[text()='Assigned']")
	private WebElement assignedText;

	@FindBy(xpath = "//div[text()='In Process']")
	private WebElement inProcessText;

	@FindBy(xpath = "//div[text()='Converted']")
	private WebElement convertedText;

	@FindBy(xpath = "//select[@data-name='source']")
	private WebElement sourceDD;

	@FindBy(xpath = "//input[@autocomplete='espo-opportunityAmount']")
	private WebElement opportunityAmountTextFiled;

	@FindBy(xpath = "//select[@data-name='industry']")
	private WebElement industryDD;

	@FindBy(xpath = "//label[@data-name='assignedUser']/following-sibling::div")
	private WebElement assignedUserDD;

	@FindBy(xpath = "//span[@class='fas fa-angle-up']")
	private WebElement teamsDD;
	
	@FindBy(xpath = "//input[@data-name='assignedUserName']")
	private WebElement assignedUserTF;

	@FindBy(xpath = "//div[@data-name='teams']/div/div/input")
	private WebElement teamsTF;
	
	@FindBy(xpath = "//div[@class='form-group col-md-8 col-sm-9']/descendant::input[@type='search']")
	private WebElement userSearchBarTF;

	@FindBy(xpath = "//td[@data-name='name']")
	private WebElement nameText;

	@FindBy(xpath = "//button[text()='Save']")
	private WebElement saveButton;

	@FindBy(xpath = "//input[@autocomplete='espo-phoneNumber']")
	private WebElement phoneNumber;

	@FindBy(xpath = "//input[@data-name='addressCountry']")
	private WebElement countryTF;

	@FindBy(xpath = "//input[@autocomplete='espo-emailAddress']")
	private WebElement emailTF;

	@FindBy(xpath = "//div[@data-name='campaign']/descendant::i[@class='fas fa-angle-up']")
	private WebElement campaignDD;

	@FindBy(xpath = "//input[@data-name='campaignName']")
	private WebElement campaignTF;

	@FindBy(xpath= "//button[text()='Create']")
	private WebElement createBtn;
	
	@FindBy(xpath="//span[text()='Account']")
	private WebElement accountText;
	
	@FindBy(xpath = "//span[text()='Opportunity']")
	private WebElement opportunityText;
	
	@FindBy(xpath = "//input[@data-name='createdOpportunityName']/../span/button/i[@class='fas fa-angle-up']")
	private WebElement opportunityDD;
	
	@FindBy(xpath="//span[text()='Account']/../preceding-sibling::a/span")
	private WebElement accountEditIcon;
	
	@FindBy(xpath="//div[@data-name='createdOpportunity']/a/span")
	private WebElement opportunityEditIcon;
	
	public WebElement getOpportunityEditIcon() {
		return opportunityEditIcon;
	}

	@FindBy(xpath="//input[@data-name='createdAccountName']/../span/button/i[@class='fas fa-angle-up']")
	private WebElement accountDD;
	
	@FindBy(xpath="//button[@data-name='create']")
	private WebElement createIcon;
	
	@FindBy(xpath="(//div[text()='New'])[1]")
	private WebElement newText;
	
	@FindBy(xpath="//div[text()='Converted']")
	private WebElement convertedOption;
	
	@FindBy(xpath="//span[text()='Opportunity']/../../div")
	private WebElement opportunityNoneText;
	
	@FindBy(xpath="//td[@data-name='name']/a")
	private WebElement teamsName;
	
	public WebElement getTeamsName() {
		return teamsName;
	}

	public WebElement getOpportunityNoneText() throws InterruptedException 
	{
		Thread.sleep(1000);
		return opportunityNoneText;
	}

	public WebElement getConvertedOption() {
		return convertedOption;
	}

	public WebElement getNewText() {
		return newText;
	}

	public WebElement getOpportunityText() {
		return opportunityText;
	}

	public WebElement getOpportunityDD() {
		return opportunityDD;
	}

	public WebElement getCreateIcon() {
		return createIcon;
	}

	public WebElement getAccountDD() {
		return accountDD;
	}


	public WebElement getAccountText() {
		return accountText;
	}

	public WebElement getAccountEditIcon() {
		return accountEditIcon;
	}

	public WebElement getCreateBtn() {
		return createBtn;
	}

	public WebElement getEmailTF() {
		return emailTF;
	}

	public WebElement getFirstName() {
		return firstName;
	}

	public WebElement getLastName() {
		return lastName;
	}

	public WebElement getAccountName() {
		return accountName;
	}

	public WebElement getTitle() {
		return title;
	}

	public WebElement getStatusDropDown() {
		return statusDropDown;
	}

	public WebElement getAssignedText() {
		return assignedText;
	}

	public WebElement getInProcessText() {
		return inProcessText;
	}

	public WebElement getConvertedText() {
		return convertedText;
	}

	public WebElement getSourceDD() {
		return sourceDD;
	}

	public WebElement getOpportunityAmountTextFiled() {
		return opportunityAmountTextFiled;
	}

	public WebElement getIndustryDD() {
		return industryDD;
	}

	public WebElement getAssignedUserDD() {
		return assignedUserDD;
	}

	public WebElement getUserSearchBarTF() {
		return userSearchBarTF;
	}

	public WebElement getNameText() {
		return nameText;
	}

	public WebElement getTeamsDD() {
		return teamsDD;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}

	public WebElement getPhoneNumber() {
		return phoneNumber;
	}

	public WebElement getCountryTF() {
		return countryTF;
	}

	public WebElement getCampaignDD() {
		return campaignDD;
	}

	public WebElement getCampaignTF() {
		return campaignTF;
	}

	public WebElement getAssignedUserTF() {
		return assignedUserTF;
	}

	public WebElement getTeamsTF() {
		return teamsTF;
	}

	public void clickOnCreateAccount() {
		wLib.mouseHoveringActions(driver, getAccountText());
		getAccountEditIcon().click();
		getAccountDD().click();
		getCreateIcon().click();
	}
	public void clickOnCreateOpportunity() throws Throwable {
		wLib.scrollTo(driver, getOpportunityNoneText());
		wLib.mouseHoveringActions(driver, getOpportunityText());
		getOpportunityEditIcon().click();
		getOpportunityDD().click();
		getCreateIcon().click();
	}
	public void createLead(String firstName, String lastName) {
		getFirstName().sendKeys(firstName);
		getLastName().sendKeys(lastName);
		getSaveButton().click();
	}
	
	public void createLeadWithStatus(String firstName, String lastName,String status) throws InterruptedException {
		getFirstName().sendKeys(firstName);
		getLastName().sendKeys(lastName);
		WebDriverUtility wLib = new WebDriverUtility();
		Thread.sleep(1000);
		wLib.scrollTo(driver, getNewText());
		Thread.sleep(1000);
		getNewText().click();
		getConvertedOption().click();
		getSaveButton().click();
	}

	public void createLeadWithOverview(String firstName, String lastName, String email, String phoneNumber,
			String country) {
		getFirstName().sendKeys(firstName);
		getLastName().sendKeys(lastName);
		getEmailTF().sendKeys(email);
		getPhoneNumber().sendKeys(phoneNumber);
		getCountryTF().sendKeys(country);
		getSaveButton().click();

	}

	public void createLeadWithDetails(String firstName, String lastName, String status, String opportunityAmt,
			String industry, String source, String campaign) {
		getFirstName().sendKeys(firstName);
		getLastName().sendKeys(lastName);
		wLib.selectOptionByVisibleText(getStatusDropDown(), status);
		getOpportunityAmountTextFiled().sendKeys(opportunityAmt);
		wLib.selectOptionByVisibleText(getIndustryDD(), industry);
		wLib.selectOptionByVisibleText(getSourceDD(), source);
		getCampaignTF().sendKeys(campaign);
		getSaveButton().click();


	}

	public void createLeadWithUserAndTeam(String firstName, String lastName, String user, String teams) throws InterruptedException {
		getFirstName().sendKeys(firstName);
		getLastName().sendKeys(lastName);
		getAssignedUserTF().click();
		getAssignedUserTF().sendKeys(user,Keys.ENTER);
		getTeamsDD().click();
		getTeamsName().click();
		getSaveButton().click();

	}
	
	public void createLeadWithAllDetails(String firstName, String lastName,String accountName, String email, String phoneNumber,
			String country, String opportunityAmt,String user) throws InterruptedException {
		getFirstName().sendKeys(firstName);
		getLastName().sendKeys(lastName);
		getAccountName().sendKeys(accountName);
		getAssignedUserTF().click();
		getAssignedUserTF().sendKeys(user,Keys.ENTER);
		Thread.sleep(500);
		getTeamsDD().click();
		getTeamsName().click();
		getEmailTF().sendKeys(email);
		getPhoneNumber().sendKeys(phoneNumber);
		getCountryTF().sendKeys(country);
		getOpportunityAmountTextFiled().sendKeys(opportunityAmt);
		getSaveButton().click();

	}

}
