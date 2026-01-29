package integrationTest;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.crm.espocrm.baseClassUtility.BaseClass;
import com.crm.espocrm.objectRepositoryUtility.Account_Info_Page;
import com.crm.espocrm.objectRepositoryUtility.Account_createAccount_Page;
import com.crm.espocrm.objectRepositoryUtility.Accounts_List_Page;
import com.crm.espocrm.objectRepositoryUtility.HomePage;
import com.crm.espocrm.objectRepositoryUtility.Meeting_CreateMeeting_Page;
import com.crm.espocrm.webdriverUtility.UtilityClassObject;

public class Account_ActivityTest extends BaseClass{
	
	@Test
	public void ITR_6_Test() throws Throwable {
		

		int randomNum = jLib.getRandomNumber();
		String accountName = eLib.getDataFRomExcel("Accounts", 1, 2) + randomNum;
		String meetingName = eLib.getDataFRomExcel("Meetings",1 , 2)+ randomNum;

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
		
		aip.getActivityScheduleMeetingIcon().click();
		UtilityClassObject.getTest().log(Status.INFO,"Navigate to create Meeting page");

		Meeting_CreateMeeting_Page mcp = new Meeting_CreateMeeting_Page(driver);
		mcp.createMeeting(meetingName);
		UtilityClassObject.getTest().log(Status.INFO,meetingName+" =====>Meeting created Successfully");
		
		String meetingTitle = driver.findElement(By.xpath("//span[@data-name='name']/a[text()='"+meetingName+"']")).getText();
		Assert.assertEquals(true, meetingTitle.contains(meetingName));
		UtilityClassObject.getTest().log(Status.INFO,meetingName+" Meeting name displayed under Account");

	}

}
