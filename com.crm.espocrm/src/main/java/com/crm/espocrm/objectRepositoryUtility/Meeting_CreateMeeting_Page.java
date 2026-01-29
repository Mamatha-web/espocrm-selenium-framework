package com.crm.espocrm.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Meeting_CreateMeeting_Page {

	public WebDriver driver = null;

	public Meeting_CreateMeeting_Page(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@data-name='name']")
	private WebElement meetingName;

	@FindBy(xpath = "//div[@class='btn-group main-btn-group']/button[@data-name='save']")
	private WebElement saveBtn;

	public WebElement getMeetingName() {
		return meetingName;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public void createMeeting(String name) {
		getMeetingName().sendKeys(name);
		getSaveBtn().click();
	}
	
}
