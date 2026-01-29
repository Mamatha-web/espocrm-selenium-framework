package com.crm.espocrm.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Account_Info_Page {

	public WebDriver driver = null;

	public Account_Info_Page(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//span[@class='font-size-flexible title']")
	private WebElement accountTitle;
	
	@FindBy(xpath="//button[@data-name='edit']")
	private WebElement editButton;
	
	@FindBy(xpath="//button[@data-name='edit']/following-sibling::button/span")
	private WebElement optionIcon;

	@FindBy(xpath="//a[text()='Remove']")
	private WebElement removeText;
	
	@FindBy(xpath="//button[contains(text(),' Remove ')]")
	private WebElement removeBtn;

	@FindBy(xpath="//div[text()='Removed']")
	private WebElement removedMsg;

	@FindBy(xpath="//button[@title='Create Task']/span")
	private WebElement taskIcon;
	
	@FindBy(xpath="//button[@data-action='composeEmail']/span")
	private WebElement activityComposeMailIcon;
	
	@FindBy(xpath="//button[@title='Schedule Meeting']/span")
	private WebElement activityScheduleMeetingIcon;

	@FindBy(xpath="//button[@title='Schedule Call']/span")
	private WebElement activityScheduleCallIcon;
	
	public WebElement getTaskIcon() {
		return taskIcon;
	}

	public WebElement getActivityComposeMailIcon() {
		return activityComposeMailIcon;
	}

	public WebElement getActivityScheduleMeetingIcon() {
		return activityScheduleMeetingIcon;
	}

	public WebElement getActivityScheduleCallIcon() {
		return activityScheduleCallIcon;
	}

	public WebElement getAccountTitle() {
		return accountTitle;
	}

	public WebElement getEditButton() {
		return editButton;
	}

	public WebElement getOptionIcon() {
		return optionIcon;
	}

	public WebElement getRemoveText() {
		return removeText;
	}

	public WebElement getRemoveBtn() {
		return removeBtn;
	}

	public WebElement getRemovedMsg() {
		return removedMsg;
	}
	
	public void deleteRecord() {
		getOptionIcon().click();
		getRemoveText().click();
		getRemoveBtn().click();
	}
	
}
