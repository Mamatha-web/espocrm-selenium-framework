package com.crm.espocrm.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Sales_List_Page {

public WebDriver driver = null;
	
	public Sales_List_Page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[@class='page-header']/following-sibling::div[@class='search-container']/descendant::input[@type='search']")
	private WebElement salesSearchTF;
	
	@FindBy(xpath="//span[@class='fas fa-search']")
	private WebElement searchIcon;
	
	@FindBy(xpath="//a[@data-action='create']/span")
	private WebElement createSalesIcon;
	
	@FindBy(xpath="//td[@data-name='name'][1]/a")
	private WebElement firstRowData;

	public WebElement getSalesSearchTF() {
		return salesSearchTF;
	}

	public WebElement getSearchIcon() {
		return searchIcon;
	}

	public WebElement getCreateSalesIcon() {
		return createSalesIcon;
	}

	public WebElement getFirstRowData() {
		return firstRowData;
	}
	
	
}
