package integrationTest;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.crm.espocrm.baseClassUtility.BaseClass;
import com.crm.espocrm.objectRepositoryUtility.Account_Info_Page;
import com.crm.espocrm.objectRepositoryUtility.Account_createAccount_Page;
import com.crm.espocrm.objectRepositoryUtility.Accounts_List_Page;
import com.crm.espocrm.objectRepositoryUtility.Contact_Info_Page;
import com.crm.espocrm.objectRepositoryUtility.Contact_List_Page;
import com.crm.espocrm.objectRepositoryUtility.Contact_createContact_Page;
import com.crm.espocrm.objectRepositoryUtility.HomePage;
import com.crm.espocrm.webdriverUtility.UtilityClassObject;

public class Account_ContactTest extends BaseClass {

	@Test
	public void ITR_01_Test() throws Throwable {

		int ran = jLib.getRandomNumber();
		String firstName = eLib.getDataFRomExcel("Contacts", 1, 2);
		String lastName = eLib.getDataFRomExcel("Contacts", 1, 3) + ran;
		String accountName = eLib.getDataFRomExcel("Accounts", 1, 2) + ran;

		// =================================Creating Account=====================
		HomePage hp = new HomePage(driver);
		hp.getAccountsIcon().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to Accounts page");

		Accounts_List_Page alp = new Accounts_List_Page(driver);
		alp.getCreateAccountIcon().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to create Account page");

		Account_createAccount_Page acp = new Account_createAccount_Page(driver);
		acp.createAccount(accountName);
		
		Account_Info_Page aip = new Account_Info_Page(driver);
		String accountTitle = aip.getAccountTitle().getText();
		Assert.assertEquals(true, accountTitle.contains(accountName));
		UtilityClassObject.getTest().log(Status.INFO,accountTitle + "=====>Account created successfully");

		// ===============================Creating Contact with Account==================

		hp.getContactsIcon().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to Contacts page");

		Contact_List_Page clp = new Contact_List_Page(driver);
		clp.getcreateContactIcon().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to create Contact page");

		Contact_createContact_Page ccp = new Contact_createContact_Page(driver);
		ccp.createContact(firstName, lastName, accountName);
		String contactName = firstName+" "+lastName;
		UtilityClassObject.getTest().log(Status.INFO,contactName+" =====> Contact created with Account successfully");
		
		Contact_Info_Page cip = new Contact_Info_Page(driver);
		String accountTitleInContact = clp.getAccountsTitle().getText();
		Assert.assertEquals(true, accountTitleInContact.contains(accountName));
		UtilityClassObject.getTest().log(Status.INFO,"Account name displayed in Contact info Page");

	}
}
