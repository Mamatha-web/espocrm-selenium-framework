package systemTest;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.crm.espocrm.baseClassUtility.BaseClass;
import com.crm.espocrm.objectRepositoryUtility.Account_createAccount_Page;
import com.crm.espocrm.objectRepositoryUtility.HomePage;
import com.crm.espocrm.objectRepositoryUtility.Lead_Info_Page;
import com.crm.espocrm.objectRepositoryUtility.Lead_List_Page;
import com.crm.espocrm.objectRepositoryUtility.Lead_createLead_Page;
import com.crm.espocrm.objectRepositoryUtility.Opportunity_createOpportunity_Page;
import com.crm.espocrm.webdriverUtility.UtilityClassObject;

public class Lead_to_Account_Opportunity_Test extends BaseClass {
	
	@Test
	public void STC_01_Test() throws Throwable {
		
		int randomNum= jLib.getRandomNumber();
		String firstName = eLib.getDataFRomExcel("Leads", 1, 2);
		String lastName = eLib.getDataFRomExcel("Leads", 1,3 )+randomNum;
		String status = eLib.getDataFRomExcel("Leads", 1, 4);
		String accountName = eLib.getDataFRomExcel("Accounts", 1, 2)+randomNum;
		String opportunityName = eLib.getDataFRomExcel("Opportunities", 1, 2)+randomNum;
		String amount =eLib.getDataFRomExcel("Opportunities", 1, 3) ;
		String closeData = eLib.getDataFRomExcel("Opportunities", 1, 4);
		
		HomePage hp = new HomePage(driver);
		hp.getLeadsIcon().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to Leads page");
		
		Lead_List_Page llp= new Lead_List_Page(driver);
		llp.getCreateLeadButton().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to create Lead page");

		Lead_createLead_Page lcp = new Lead_createLead_Page(driver);
		lcp.createLeadWithStatus(firstName, lastName, status);
		
		Lead_Info_Page lip = new Lead_Info_Page(driver);
		String leadTitle = lip.getLeadTitle().getText();
		String leadName =firstName+" "+lastName;
		Assert.assertEquals(true, leadTitle.contains(leadName));
		UtilityClassObject.getTest().log(Status.INFO,leadTitle+" =====>Lead created successfully");
		
		lcp.clickOnCreateAccount();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to create Account page");
		
		Account_createAccount_Page acp = new Account_createAccount_Page(driver);
		acp.createAccountInSubModule(accountName);
		lip.getTickMark().click();
		UtilityClassObject.getTest().log(Status.INFO,accountName+" ======> Converted Lead into Account successfully");

		lcp.clickOnCreateOpportunity();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to Create Opportunity Page");
		
		Opportunity_createOpportunity_Page ocp = new Opportunity_createOpportunity_Page(driver);
		ocp.createOpportunityFromSubModule(opportunityName, amount, closeData);
		lip.getTickMark().click();
		UtilityClassObject.getTest().log(Status.INFO,opportunityName+" ======> Converted Lead into Opportunity successfully");		
		
	}

}
