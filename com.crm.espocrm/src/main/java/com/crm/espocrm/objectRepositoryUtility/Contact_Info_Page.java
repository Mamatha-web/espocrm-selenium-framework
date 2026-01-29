package com.crm.espocrm.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Contact_Info_Page {

	public WebDriver driver;
	
	public Contact_Info_Page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[@class='font-size-flexible title']")
	private WebElement contactTitle;
	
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
	
	@FindBy(xpath="//button[@data-name='confirm']")
	private WebElement leaveBtn;
	
	@FindBy(xpath="//div[@data-name='opportunities']/div/div/button/span[@class='fas fa-plus']")
	private WebElement opportunityPlusIcon;
	

	public WebElement getOpportunityPlusIcon() {
		return opportunityPlusIcon;
	}

	public WebElement getLeaveBtn() {
		return leaveBtn;
	}

	public WebElement getRemovedMsg() {
		return removedMsg;
	}

	public WebElement getRemoveBtn() {
		return removeBtn;
	}

	public WebElement getContactTitle() {
		return contactTitle;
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
	
	public void deleteContact() {
		getOptionIcon().click();
		getRemoveText().click();
		getRemoveBtn().click();
	}
	

}

