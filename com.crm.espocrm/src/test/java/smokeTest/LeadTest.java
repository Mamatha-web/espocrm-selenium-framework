package smokeTest;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.crm.espocrm.baseClassUtility.BaseClass;
import com.crm.espocrm.objectRepositoryUtility.HomePage;
import com.crm.espocrm.objectRepositoryUtility.Lead_Info_Page;
import com.crm.espocrm.objectRepositoryUtility.Lead_List_Page;
import com.crm.espocrm.objectRepositoryUtility.Lead_createLead_Page;
import com.crm.espocrm.webdriverUtility.UtilityClassObject;

public class LeadTest extends BaseClass{
	int randomNum;
	String firstName;
	String lastName;
	
	@BeforeClass
	public void setupDate() throws Throwable {
		randomNum= jLib.getRandomNumber();
		firstName = eLib.getDataFRomExcel("Leads", 1, 2);
		lastName = eLib.getDataFRomExcel("Leads", 1,3 )+randomNum;
	}
	@Test
	public void createLeadTest() throws Throwable {
		
		HomePage hp = new HomePage(driver);
		hp.getLeadsIcon().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to Leads page");
		
		Lead_List_Page llp= new Lead_List_Page(driver);
		llp.getCreateLeadButton().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to create Lead page");

		Lead_createLead_Page clp = new Lead_createLead_Page(driver);
		clp.createLead(firstName, lastName);
		
		Lead_Info_Page lip = new Lead_Info_Page(driver);
		String leadTitle = lip.getLeadTitle().getText();
		Assert.assertEquals(true, leadTitle.contains(firstName));
		UtilityClassObject.getTest().log(Status.INFO,leadTitle+" =====>Lead created successfully");
		
	}
	
	@Test(dependsOnMethods="createLeadTest")
	public void deleteLeadTest() throws InterruptedException {
		
		HomePage hp = new HomePage(driver);
		hp.getLeadsIcon().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to Lead List Page");
		
		Lead_List_Page llp = new Lead_List_Page(driver);
		llp.searchLead(firstName+" "+lastName);
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to Lead info page and search lead");
		
		Lead_Info_Page lip = new Lead_Info_Page(driver);
		lip.deleteLead();
		String removedMessage = lip.getRemovedMsg().getText();
		Assert.assertEquals(true, removedMessage.contains("Removed"));
		UtilityClassObject.getTest().log(Status.INFO,firstName+" "+lastName+" ====>Lead successfully removed");
	
	}
	
}
