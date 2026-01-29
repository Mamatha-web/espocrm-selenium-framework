package com.crm.espocrm.objectRepositoryUtility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Contact_List_Page {
	
	WebDriver driver = null;
	
	@FindBy(xpath="//div[@class='page-header']/following-sibling::div[@class='search-container']/descendant::input[@type='search']")
	private WebElement contactSearchTF;
	
	@FindBy(xpath="//span[@class='fas fa-search']")
	private WebElement searchIcon;
	
	@FindBy(xpath="//span[text()='Create Contact']")
	private WebElement createContactIcon;
	
	@FindBy(xpath="//td[@data-name='name'][1]/a")
	private WebElement firstRowData;
	
	@FindBy(xpath="//div[@data-name='accounts']/div/div/a")
	private WebElement accountsTitle;
	
	public WebElement getAccountsTitle() {
		return accountsTitle;
	}


	public WebElement getFirstRowData() {
		return firstRowData;
	}
	

	public WebElement getcontactSearchTF() {
		return contactSearchTF;
	}

	public WebElement getSearchIcon() {
		return searchIcon;
	}

	public WebElement getcreateContactIcon() {
		return createContactIcon;
	}
	
	public Contact_List_Page(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void searchContact(String lastName) throws InterruptedException {
		getcontactSearchTF().sendKeys(lastName);
		getSearchIcon().click();
		Thread.sleep(500);
		getFirstRowData().click();
	}
	
}
