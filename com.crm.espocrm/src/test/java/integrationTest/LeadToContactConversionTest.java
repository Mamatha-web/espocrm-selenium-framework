package integrationTest;

import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.crm.espocrm.baseClassUtility.BaseClass;
import com.crm.espocrm.objectRepositoryUtility.Contact_List_Page;
import com.crm.espocrm.objectRepositoryUtility.HomePage;
import com.crm.espocrm.objectRepositoryUtility.Lead_Convert_Page;
import com.crm.espocrm.objectRepositoryUtility.Lead_Info_Page;
import com.crm.espocrm.objectRepositoryUtility.Lead_List_Page;
import com.crm.espocrm.objectRepositoryUtility.Lead_createLead_Page;
import com.crm.espocrm.webdriverUtility.UtilityClassObject;

public class LeadToContactConversionTest extends BaseClass{

	@Test
	public void ITR_03_Test() throws Throwable {
	
		int randomNum = jLib.getRandomNumber();
		String firstName = eLib.getDataFRomExcel("Leads", 1, 2);
		String lastName = eLib.getDataFRomExcel("Leads", 1,3 )+randomNum;
		
		HomePage hp = new HomePage(driver);
		hp.getLeadsIcon().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to Leads page");
		
		Lead_List_Page llp= new Lead_List_Page(driver);
		llp.getCreateLeadButton().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to create Lead page");
		
		Lead_createLead_Page lcp = new Lead_createLead_Page(driver);
		lcp.createLead(firstName, lastName);
		
		Lead_Info_Page lip = new Lead_Info_Page(driver);
		String leadTitle = lip.getLeadTitle().getText();
		String leadName = firstName+" "+lastName;
		Assert.assertEquals(true, leadTitle.contains(leadName));
		UtilityClassObject.getTest().log(Status.INFO,leadTitle+"=====>Lead created successfully");
		
		lip.getConvertBtn().click();
		
		Lead_Convert_Page lconP = new Lead_Convert_Page(driver);
		lconP.getContactCheckbox().click();
		lconP.getCovertButton().click();
		UtilityClassObject.getTest().log(Status.INFO,"lead converted to contact successfully");
		
		hp.getContactsIcon().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to Contact List Page");

		Contact_List_Page clp = new Contact_List_Page(driver);
		String contactName = clp.getFirstRowData().getText();
		Assert.assertEquals(true, leadName.contains(contactName));
		UtilityClassObject.getTest().log(Status.INFO,contactName+" ===> contact created with Lead name successfully");
	}
}
