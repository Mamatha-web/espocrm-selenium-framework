package smokeTest;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.crm.espocrm.baseClassUtility.BaseClass;
import com.crm.espocrm.objectRepositoryUtility.Account_Info_Page;
import com.crm.espocrm.objectRepositoryUtility.Account_createAccount_Page;
import com.crm.espocrm.objectRepositoryUtility.Accounts_List_Page;
import com.crm.espocrm.objectRepositoryUtility.HomePage;
import com.crm.espocrm.webdriverUtility.UtilityClassObject;

public class AccountTest extends BaseClass {
	
	int ran;
	String name;
	
	@BeforeClass
	public void setupTestData() throws Throwable {
		ran = jLib.getRandomNumber();
		name= eLib.getDataFRomExcel("Accounts", 1, 2)+ran;
	}
	@Test
	public void createAccountTest() throws InterruptedException{
		
		HomePage hp = new HomePage(driver);
		hp.getAccountsIcon().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to Accounts page");
		
		Accounts_List_Page alp= new Accounts_List_Page(driver);
		alp.getCreateAccountIcon().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to create Account page");
		
		Account_createAccount_Page acp =new Account_createAccount_Page(driver);
		acp.createAccount(name);
		
		Account_Info_Page aip = new Account_Info_Page(driver);
		String accountTitle = aip.getAccountTitle().getText();
		Assert.assertEquals(true, accountTitle.contains(name));
		UtilityClassObject.getTest().log(Status.INFO,accountTitle+" =====>Account created successfully");

	}
	
	@Test(dependsOnMethods="createAccountTest")
	public void deleteAccountTest() throws InterruptedException {
	

		HomePage hp = new HomePage(driver);
		hp.getAccountsIcon().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to Accounts page");
		
		Accounts_List_Page alp= new Accounts_List_Page(driver);
		alp.searchAccount(name);
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to Accounts List Page and search Account");
		
		Account_Info_Page aip = new Account_Info_Page(driver);
		aip.deleteRecord();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to Account info Page and Remove");
		
		String removedMsg = aip.getRemovedMsg().getText();
		Assert.assertEquals(true, removedMsg.contains("Removed"));
		UtilityClassObject.getTest().log(Status.INFO,name+" =======> Account Removed Successfully");
	}

}
