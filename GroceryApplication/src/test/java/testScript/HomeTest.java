package testScript;

import org.testng.annotations.Test;

import constants.Constant;


import java.io.IOException;

import org.testng.Assert;
import mainProject.Base;
import pages.HomePage;
import pages.LoginPage;
import utility.ExcelUtility;

public class HomeTest extends Base{
	HomePage home;
	@Test(description="user can able to logout from the application")
	public void verifyWhetherUserIsAbletoLogOutSuccessfully() throws IOException {
		
	String usernamevalue=ExcelUtility.readStringData(0, 0,"LoginPage");
	String password=ExcelUtility.readStringData(0, 1,"LoginPage");
	
	LoginPage login= new LoginPage(driver);
	login.enterUsername(usernamevalue).enterPassword(password);
	home=login.clicksubmit();
	
	
	home.clickadmin();
	login=home.clicklogout();
	
	String expected = "7rmart supermarket";
	String actual = login.gettext();
	Assert.assertEquals(actual, expected,Constant.LOGOUTERROR);
	
	}
	


}