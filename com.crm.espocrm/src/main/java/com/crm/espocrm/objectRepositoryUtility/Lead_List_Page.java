package com.crm.espocrm.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Lead_List_Page {

	public WebDriver driver;
	
	public Lead_List_Page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[text()='Create Lead']")
	private WebElement createLeadButton;
	
	@FindBy(xpath="//div[@class='page-header']/following-sibling::div[@class='search-container']/descendant::input[@type='search']")
	private WebElement leadSearchTF;
	
	@FindBy(xpath="//span[@class='fas fa-search']")
	private WebElement searchIcon;

	@FindBy(xpath="//td[@data-name='name'][1]/a")
	private WebElement firstRowData;
	
	@FindBy(xpath="//td[@data-name='status']/span")
	private WebElement statusOptionText;
	
	public WebElement getStatusOptionText() {
		return statusOptionText;
	}

	public WebElement getFirstRowData() {
		return firstRowData;
	}
	
	public WebElement getCreateLeadButton() {
		return createLeadButton;
	}

	public WebElement getLeadSearchTF() {
		return leadSearchTF;
	}

	public WebElement getSearchIcon() {
		return searchIcon;
	}
	
	public void searchLead(String leadName) throws InterruptedException {
		getLeadSearchTF().sendKeys(leadName);;
		getSearchIcon().click();
		Thread.sleep(500);
		getFirstRowData().click();
	}
}

