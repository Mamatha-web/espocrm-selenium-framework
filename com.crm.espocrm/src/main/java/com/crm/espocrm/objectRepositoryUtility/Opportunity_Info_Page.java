package com.crm.espocrm.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.espocrm.webdriverUtility.WebDriverUtility;

public class Opportunity_Info_Page {

	public WebDriver driver;
	
	public Opportunity_Info_Page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[@class='font-size-flexible title']")
	private WebElement opportunityTitle;

	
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
	
	@FindBy(xpath="//div[@data-name='stage']/a/span")
	private WebElement stageEditIcon;
	
	@FindBy(xpath="//div[text()='Closed Lost']")
	private WebElement closedLostOption;
	
	@FindBy(xpath = "//div[@data-name='stage']/a[@class='inline-save-link']/span")
	private WebElement stageTickMark;
	
	@FindBy(xpath="//div[@data-name='stage']/span")
	private WebElement stageTitle;
	
	public WebElement getStageTitle() {
		return stageTitle;
	}

	public WebElement getStageTickMark() throws InterruptedException {
		Thread.sleep(1000);
		return stageTickMark;
	}

	public WebElement getStageEditIcon() {
		return stageEditIcon;
	}

	public WebElement getClosedLostOption() {
		return closedLostOption;
	}

	public WebElement getRemovedMsg() {
		return removedMsg;
	}

	public WebElement getRemoveBtn() {
		return removeBtn;
	}

	public WebElement getOpportunityTitle() {
		return opportunityTitle;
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
	
	public void deleteOpportunity() {
		getOptionIcon().click();
		getRemoveText().click();
		getRemoveBtn().click();
	}
	public void selectClosedLost() {
		WebDriverUtility wLib = new WebDriverUtility();
		wLib.mouseHoveringActions(driver, getStageEditIcon());
		getStageEditIcon().click();
		getClosedLostOption().click();
	}
	

}

