package testScript;

import org.testng.annotations.Test;

import constants.Constant;


import java.io.IOException;

import org.testng.Assert;
import mainProject.Base;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageContactPage;
import utility.ExcelUtility;

public class ManageContactTest extends Base {
	HomePage home;
	ManageContactPage contact;
	
@Test(description="user can able to edit contact deatils ")
public void verifyWhetherUserisAbletoEditContactDetails() throws IOException {
	
	String usernamevalue=ExcelUtility.readStringData(0, 0,"LoginPage");
	String password=ExcelUtility.readStringData(0, 1,"LoginPage");
	LoginPage login= new LoginPage(driver);
	login.enterUsername(usernamevalue).enterPassword(password);
	
	home=login.clicksubmit(); 

	
	contact=home.clickcontactadmninfo();
	
	
	
    
    
	String phonevalue=ExcelUtility.readStringData(0, 0,"ContactPage");
	String emailvalue=ExcelUtility.readStringData(0, 1,"ContactPage");
//	RandomDataUtility data=new RandomDataUtility();
//	String phonevalue = data.randomMobileNumber();

	contact.actionEditbutton().enterphonefield(phonevalue).enteremailfield(emailvalue).clickupdateButton();
	//assertion -equal
	String expected = "Alert!";
	String actual = contact.getalert();
	Assert.assertEquals(actual, expected,Constant.UPDATEERROR);
	
	
	
	  
	
	
	
}
}
