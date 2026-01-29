package integrationTest;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.crm.espocrm.baseClassUtility.BaseClass;
import com.crm.espocrm.objectRepositoryUtility.HomePage;
import com.crm.espocrm.objectRepositoryUtility.Opportunity_Info_Page;
import com.crm.espocrm.objectRepositoryUtility.Opportunity_List_Page;
import com.crm.espocrm.objectRepositoryUtility.Opportunity_createOpportunity_Page;
import com.crm.espocrm.objectRepositoryUtility.Quotes_List_Page;
import com.crm.espocrm.objectRepositoryUtility.Quotes_createQuote_Page;
import com.crm.espocrm.objectRepositoryUtility.Sales_Info_Page;
import com.crm.espocrm.objectRepositoryUtility.Sales_List_Page;
import com.crm.espocrm.objectRepositoryUtility.Sales_createSales_Page;
import com.crm.espocrm.webdriverUtility.UtilityClassObject;

public class Opportunity_Quote_SalesOrderTest extends BaseClass{

	
	@Test
	public void ITR_11_Test() throws Throwable {
		
		int randomNum = jLib.getRandomNumber();
		String oppName = eLib.getDataFRomExcel("Opportunities", 1, 2)+ randomNum;
		String amount = eLib.getDataFRomExcel("Opportunities", 1, 3);
		String closeDate = eLib.getDataFRomExcel("Opportunities", 1, 4);
	
		HomePage hp = new HomePage(driver);
		hp.getOpportunitiesIcon().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to Opportunity Page");
		
		Opportunity_List_Page olp = new Opportunity_List_Page(driver);
		olp.getcreateOpportunityIcon().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to create Opportunity Page");
		
		Opportunity_createOpportunity_Page ocp = new Opportunity_createOpportunity_Page(driver);
		ocp.createOpportunity(oppName, amount, closeDate);
		
		Opportunity_Info_Page oip = new Opportunity_Info_Page(driver);
		String opportunityTitle = oip.getOpportunityTitle().getText();
		Assert.assertEquals(true, opportunityTitle.contains(oppName));
		UtilityClassObject.getTest().log(Status.INFO,opportunityTitle+"=====>Opportunity created successfully");
		
		wLib.scrollTo(driver, hp.getDropdownToggle());
		hp.getDropdownToggle().click();
		hp.getSalesAndPurchaseText().click();
		hp.getQuotesText().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to Quotes List Page");
		
		Quotes_List_Page qlp = new Quotes_List_Page(driver);
		qlp.getCreateQuoteIcon().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to create Quote Page");
		
		Quotes_createQuote_Page qcp = new Quotes_createQuote_Page(driver);
		qcp.createQuote(oppName);
		UtilityClassObject.getTest().log(Status.INFO,oppName+" =====> Quote Created successfully");
		
		wLib.scrollTo(driver, hp.getDropdownToggle());
		hp.getDropdownToggle().click();
		hp.getSalesAndPurchaseText().click();
		hp.getSalesOrdersText().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to sales order list page");
		
		Sales_List_Page slp = new Sales_List_Page(driver);
		slp.getCreateSalesIcon().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to create sales order page");

		Sales_createSales_Page scp = new Sales_createSales_Page(driver);
		scp.createSalesOrder(oppName);
		UtilityClassObject.getTest().log(Status.INFO,oppName+" ====>Sales order created successfully");
		
		Sales_Info_Page sip = new Sales_Info_Page(driver);
		String quoteTitle = sip.getQuoteTitle().getText();
		Assert.assertEquals(true, quoteTitle.contains(oppName));
		
		UtilityClassObject.getTest().log(Status.INFO,quoteTitle+" =====> Quotes converted into Sales order with Opportunity name Successfully");
	}

	
}
