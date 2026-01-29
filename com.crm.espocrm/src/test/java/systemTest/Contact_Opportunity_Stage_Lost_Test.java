package systemTest;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.crm.espocrm.baseClassUtility.BaseClass;
import com.crm.espocrm.objectRepositoryUtility.Contact_Info_Page;
import com.crm.espocrm.objectRepositoryUtility.Contact_List_Page;
import com.crm.espocrm.objectRepositoryUtility.Contact_createContact_Page;
import com.crm.espocrm.objectRepositoryUtility.HomePage;
import com.crm.espocrm.objectRepositoryUtility.Opportunity_Info_Page;
import com.crm.espocrm.objectRepositoryUtility.Opportunity_List_Page;
import com.crm.espocrm.objectRepositoryUtility.Opportunity_createOpportunity_Page;
import com.crm.espocrm.webdriverUtility.UtilityClassObject;

public class Contact_Opportunity_Stage_Lost_Test extends BaseClass{
	
	@Test
	public void STC_07_Test() throws Throwable {
		
		int randomNum = jLib.getRandomNumber();
		String firstName = eLib.getDataFRomExcel("Contacts", 1, 2);
		String lastName = eLib.getDataFRomExcel("Contacts", 1, 3) + randomNum;
		String opportunityName = eLib.getDataFRomExcel("Opportunities", 1, 2)+ randomNum;
		String amount = eLib.getDataFRomExcel("Opportunities", 1, 3);
		String closeDate = eLib.getDataFRomExcel("Opportunities", 1, 4);
		
		
		HomePage hp = new HomePage(driver);
		hp.getContactsIcon().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to Contacts page");

		Contact_List_Page clp = new Contact_List_Page(driver);
		clp.getcreateContactIcon().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to create Contact page");

		Contact_createContact_Page ccp = new Contact_createContact_Page(driver);
		ccp.createContact(firstName, lastName);
		
		String contactName = firstName+" "+lastName;
		Contact_Info_Page cip = new Contact_Info_Page(driver);
		String contactTitle = cip.getContactTitle().getText();

		Assert.assertEquals(true, contactTitle.contains(contactName));
		UtilityClassObject.getTest().log(Status.INFO,contactTitle + " =====>Contact created successfully");
		
		cip.getOpportunityPlusIcon().click();
		System.out.println("Navigate to create Opportunity Page");
		
		Opportunity_createOpportunity_Page ocp = new Opportunity_createOpportunity_Page(driver);
		ocp.createOpportunityFromSubModule(opportunityName, amount, closeDate);
		UtilityClassObject.getTest().log(Status.INFO,opportunityName+" ======>Opportunity created Successfully");
		
		hp.getOpportunitiesIcon().click();;
		Opportunity_List_Page olp = new Opportunity_List_Page(driver);
		olp.searchOpportunity(opportunityName);
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to Opportunity Info Page");
		
		Opportunity_Info_Page oip = new Opportunity_Info_Page(driver);
		oip.selectClosedLost();
		oip.getStageTickMark().click();
		String stageTitle = oip.getStageTitle().getText();
		Assert.assertEquals(true, stageTitle.contains("Closed Lost"));
		UtilityClassObject.getTest().log(Status.INFO,"Opportunity stage Changed to "+stageTitle );
		
	}

}
