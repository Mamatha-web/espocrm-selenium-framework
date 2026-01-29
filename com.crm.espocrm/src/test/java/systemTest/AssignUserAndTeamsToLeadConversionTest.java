package systemTest;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.crm.espocrm.baseClassUtility.BaseClass;
import com.crm.espocrm.objectRepositoryUtility.HomePage;
import com.crm.espocrm.objectRepositoryUtility.Lead_Convert_Page;
import com.crm.espocrm.objectRepositoryUtility.Lead_Info_Page;
import com.crm.espocrm.objectRepositoryUtility.Lead_List_Page;
import com.crm.espocrm.objectRepositoryUtility.Lead_createLead_Page;
import com.crm.espocrm.webdriverUtility.UtilityClassObject;

public class AssignUserAndTeamsToLeadConversionTest extends BaseClass {

	@Test
	public void STC_10_Test() throws Throwable {

		int randomNum = jLib.getRandomNumber();
		String firstName = eLib.getDataFRomExcel("Leads", 7, 2);
		String lastName = eLib.getDataFRomExcel("Leads", 7, 3) + randomNum;
		String accountName = eLib.getDataFRomExcel("Leads", 7, 4)+ randomNum;
		String email = eLib.getDataFRomExcel("Leads", 7, 5);
		String phone = eLib.getDataFRomExcel("Leads", 7, 6);
		String country = eLib.getDataFRomExcel("Leads", 7, 7);
		String oppAmt = eLib.getDataFRomExcel("Leads", 7, 8);
		String user = eLib.getDataFRomExcel("Leads", 7, 9);
		String oppName = eLib.getDataFRomExcel("Leads", 7, 10)+ randomNum;
		String closeDate = eLib.getDataFRomExcel("Leads", 7, 11);

		HomePage hp = new HomePage(driver);
		hp.getLeadsIcon().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to Leads page");

		Lead_List_Page llp = new Lead_List_Page(driver);
		llp.getCreateLeadButton().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to create Lead page");

		Lead_createLead_Page lcp = new Lead_createLead_Page(driver);
		lcp.createLeadWithAllDetails(firstName, lastName, accountName , email, phone, country, oppAmt,user);
		String leadName = firstName+" "+lastName;
		UtilityClassObject.getTest().log(Status.INFO,leadName+" =====> Lead with user and team created successfully");
		
		Lead_Info_Page lip = new Lead_Info_Page (driver);
		lip.getConvertBtn().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to convert page");
		
		Lead_Convert_Page lconP = new Lead_Convert_Page(driver);
		lconP.convertLeadIntoACO(oppName, closeDate);
		UtilityClassObject.getTest().log(Status.INFO,"Lead converted into Account,Contact,Opportunity");
		hp.getLeadsIcon().click();
		
		String statusTitle = llp.getStatusOptionText().getText();
		Assert.assertEquals(true, statusTitle.contains("Converted"));
		UtilityClassObject.getTest().log(Status.INFO,"Status updated into Converted Successfully");
		
	}

}
