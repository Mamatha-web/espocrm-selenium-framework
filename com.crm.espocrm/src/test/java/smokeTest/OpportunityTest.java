package smokeTest;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.crm.espocrm.baseClassUtility.BaseClass;
import com.crm.espocrm.objectRepositoryUtility.HomePage;
import com.crm.espocrm.objectRepositoryUtility.Opportunity_Info_Page;
import com.crm.espocrm.objectRepositoryUtility.Opportunity_List_Page;
import com.crm.espocrm.objectRepositoryUtility.Opportunity_createOpportunity_Page;
import com.crm.espocrm.webdriverUtility.UtilityClassObject;

public class OpportunityTest extends BaseClass{
	int randomNum ;
	String name;
	String amount;
	String closeDate;
	
	@BeforeClass
	public void setupData() throws Throwable {

		randomNum = jLib.getRandomNumber();
	    name = eLib.getDataFRomExcel("Opportunities", 1, 2)+ randomNum;
		amount = eLib.getDataFRomExcel("Opportunities", 1, 3);
		closeDate = eLib.getDataFRomExcel("Opportunities", 1, 4);
		
	}
	@Test
	public void createOpportunityTest() throws InterruptedException{
		
		HomePage hp = new HomePage(driver);
		hp.getOpportunitiesIcon().click();
		UtilityClassObject.getTest().log(Status.INFO, "Navigate to Opportunity Page");
		
		Opportunity_List_Page olp = new Opportunity_List_Page(driver);
		olp.getcreateOpportunityIcon().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to create Opportunity Page");
		
		Opportunity_createOpportunity_Page ocp = new Opportunity_createOpportunity_Page(driver);
		ocp.createOpportunity(name, amount, closeDate);
		
		Opportunity_Info_Page oip = new Opportunity_Info_Page(driver);
		String opportunityTitle = oip.getOpportunityTitle().getText();
		Assert.assertEquals(true, opportunityTitle.contains(name));
		UtilityClassObject.getTest().log(Status.INFO,opportunityTitle+"=====>Opportunity created successfully");
	}

	@Test(dependsOnMethods="createOpportunityTest")
	public void deleteOpportunityTest() throws InterruptedException {
		
		HomePage hp = new HomePage(driver);
		hp.getOpportunitiesIcon().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to Opportunity Page");
		
		Opportunity_List_Page olp = new Opportunity_List_Page(driver);
		olp.searchOpportunity(name);
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to Opportunity list page and search opportunity");
		
		Opportunity_Info_Page oip = new Opportunity_Info_Page(driver);
		oip.deleteOpportunity();
		String removedMessage = oip.getRemovedMsg().getText();
		Assert.assertEquals(true, removedMessage.contains("Removed"));
		UtilityClassObject.getTest().log(Status.INFO,name+" =====> Opportunity removed successfully");
		
	}
}
