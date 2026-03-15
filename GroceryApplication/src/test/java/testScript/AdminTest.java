package testScript;

import org.testng.annotations.Test;

import constants.Constant;


import java.io.IOException;

import org.testng.Assert;
import mainProject.Base;
import pages.AdminPage;
import pages.HomePage;
import pages.LoginPage;
import utility.ExcelUtility;
import utility.RandomDataUtility;

public class AdminTest extends Base{
	HomePage home;
	AdminPage admin;
	@Test(description="user can able to add new admin users")
    public void verifywhetherUserCanAbletoAddnewAdminUsers()throws IOException{
		
		String usernamevalue=ExcelUtility.readStringData(0, 0,"LoginPage");
		String password=ExcelUtility.readStringData(0, 1,"LoginPage");
		LoginPage login= new LoginPage(driver);
		login.enterUsername(usernamevalue).enterPassword(password);
		home=login.clicksubmit();
		
		admin=home.clickMoreInfo();
		
		RandomDataUtility data= new RandomDataUtility();
		
		String adminusernamevalue= data.randomUsername();
	
		String adminpasswordvalue=data.randomPassword();
		
		
		admin.clickNewUser().enterUsername(adminusernamevalue).enterPassword(adminpasswordvalue).selectUsertype();
		admin.clicksavebutton();
	    boolean alertdisplay = admin.gettext();
	    Assert.assertTrue(alertdisplay,Constant.ADDUSERERROR);
	}
	
	
		@Test(description="user can able to search by newly added user")
		public void verifywhetherUserCanAbleToSearchByNewlyaddedUser()throws IOException{
			
			String usernamevalue=ExcelUtility.readStringData(0, 0,"LoginPage");
			String password=ExcelUtility.readStringData(0, 1,"LoginPage");
			
			LoginPage login= new LoginPage(driver);
			login.enterUsername(usernamevalue).enterPassword(password);
			home=login.clicksubmit();
			admin=home.clickMoreInfo();
			String adminusernamevalue=ExcelUtility.readStringData(0, 0,"AdminPage");
			admin.clickSearch().searchUsername(adminusernamevalue).selectroleforsearch().searchsubmit();
			//assrertion
			
			boolean admindata=admin.istableisEmptyorNot();
			Assert.assertTrue(admindata,Constant.SEARCHERROR);
			
			
			
			
			
			
		 
				
	}
}
