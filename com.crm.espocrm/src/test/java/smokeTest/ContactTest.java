package smokeTest;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.crm.espocrm.baseClassUtility.BaseClass;
import com.crm.espocrm.objectRepositoryUtility.Contact_Info_Page;
import com.crm.espocrm.objectRepositoryUtility.Contact_List_Page;
import com.crm.espocrm.objectRepositoryUtility.Contact_createContact_Page;
import com.crm.espocrm.objectRepositoryUtility.HomePage;
import com.crm.espocrm.webdriverUtility.UtilityClassObject;

public class ContactTest extends BaseClass {

	int ran = jLib.getRandomNumber();
	String firstName;
	String lastName;

	@BeforeClass
	public void setupTestData() throws Throwable {
		ran = jLib.getRandomNumber();
		firstName = eLib.getDataFRomExcel("Contacts", 1, 2);
		lastName = eLib.getDataFRomExcel("Contacts", 1, 3) + ran;
	}

	@Test
	public void createContactTest() throws InterruptedException {

		HomePage hp = new HomePage(driver);
		hp.getContactsIcon().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to Contacts page");

		Contact_List_Page clp = new Contact_List_Page(driver);
		clp.getcreateContactIcon().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to create Contact page");

		Contact_createContact_Page ccp = new Contact_createContact_Page(driver);
		ccp.createContact(firstName, lastName);

		Contact_Info_Page cip = new Contact_Info_Page(driver);
		String contactTitle = cip.getContactTitle().getText();

		Assert.assertEquals(true, contactTitle.contains(firstName));
		UtilityClassObject.getTest().log(Status.INFO,contactTitle + " =====>Contact created successfully");

	}

	@Test(dependsOnMethods = "createContactTest")
	public void deleteContactTest() throws InterruptedException {
		HomePage hp = new HomePage(driver);
		hp.getContactsIcon().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to Contacts page");

		Contact_List_Page clp = new Contact_List_Page(driver);
		clp.searchContact(firstName+" "+lastName);
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to Contact list page and search contact");

		Contact_Info_Page cip = new Contact_Info_Page(driver);
		cip.deleteContact();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to Contact Info Page and Remove ");

		String removedMessage = cip.getRemovedMsg().getText();
		Assert.assertEquals(true, removedMessage.contains("Removed"));
		UtilityClassObject.getTest().log(Status.INFO,firstName+" "+lastName+" ======>Contact Removed Successfully");
	}

}
