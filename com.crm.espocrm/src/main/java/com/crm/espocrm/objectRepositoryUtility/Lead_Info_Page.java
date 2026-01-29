package com.crm.espocrm.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Lead_Info_Page {

	public WebDriver driver;
	
	public Lead_Info_Page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[@class='font-size-flexible title']")
	private WebElement leadTitle;
	
	@FindBy(xpath="//span[text()='Convert']")
	private WebElement convertBtn;
	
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
	
	@FindBy(xpath="//span[@class='fas fa-check']")
	private WebElement tickMark;
	
	public WebElement getTickMark() throws InterruptedException {
		Thread.sleep(2000);
		return tickMark;
	}

	public WebElement getRemovedMsg() {
		return removedMsg;
	}

	public WebElement getLeadTitle() {
		return leadTitle;
	}

	public WebElement getConvertBtn() {
		return convertBtn;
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
	
	public void deleteLead() {
		getOptionIcon().click();
		getRemoveText().click();
		getRemoveBtn().click();
	}
	

}

