package com.crm.espocrm.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Sales_Info_Page {

public WebDriver driver = null;
	
	public Sales_Info_Page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="(//div[@data-name='quote']/a)[2]")
	private WebElement QuoteTitle;

	public WebElement getQuoteTitle() {
		return QuoteTitle;
	}
	
}
