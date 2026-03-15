//method calling and value inputing

package testScript;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

//import com.aventstack.extentreports.util.Assert;

import constants.Constant;
import org.testng.Assert;

import java.io.IOException;

import mainProject.Base;
import pages.HomePage;
import pages.LoginPage;
import utility.ExcelUtility;
public class LoginTest extends Base {
	HomePage page; // reference variable for homepage
	
@Test(priority=1,description="user is trying to login with valid credentials",groups= {"smoke"}) 
public void verifyWhetherUserIsAbleToLoginWithValidCredentials() throws IOException {
	   String usernamevalue=ExcelUtility.readStringData(0, 0,"LoginPage");
	   String password=ExcelUtility.readStringData(0, 1,"LoginPage");
	LoginPage login= new LoginPage(driver);
	login.enterUsername(usernamevalue).enterPassword(password);
	page=login.clicksubmit(); 
	boolean dashboardvalue = login.isDashboardDisplayed();
	//Assert.assertEquals(dashboardvalue , Constant.VALIDCREDENTIALERROR);
	
	Assert.assertTrue(dashboardvalue, Constant.VALIDCREDENTIALERROR);

			
	
	
}
@Test(priority=2,description="user is trying to login with invalid credentials",retryAnalyzer = retry.Retry.class)
public void verifyWhetherUserIsAbleToLoginWithInValidCredentials() throws IOException {
	String usernamevalue=ExcelUtility.readStringData(1, 0,"LoginPage");
	String password=ExcelUtility.readStringData(1, 1,"LoginPage");
	LoginPage login= new LoginPage(driver);
	login.enterUsername(usernamevalue).enterPassword(password).clicksubmit();
	String expected = "7rmart supermarket";
	String actual = login.gettext();
	Assert.assertEquals(actual, expected, Constant.INVALIDCREDENTIALERROR);
	
	
}
@Test(priority=3,description="user is trying to login with valid username")
public void verifyWhetherUserIsAbleToLoginWithInValidUsername() throws IOException {
	String usernamevalue=ExcelUtility.readStringData(2, 0,"LoginPage");
	String password=ExcelUtility.readStringData(2, 1,"LoginPage");
	LoginPage login= new LoginPage(driver);
	login.enterUsername(usernamevalue).enterPassword(password).clicksubmit();
	String expected = "7rmart supermarket";
	String actual = login.gettext();
	Assert.assertEquals(actual, expected,Constant.INVALIDCREDENTIALERROR);
	
}
@Test(priority=4,description="user is trying to login with valid password",groups= {"smoke"},dataProvider="loginProvider")
public void verifyWhetherUserIsAbleToLoginWithInValidPassword(String usernamevalue ,String password ) throws IOException {
	//String usernamevalue=ExcelUtility.readStringData(3, 0,"LoginPage");
	//String password=ExcelUtility.readStringData(3, 1,"LoginPage");
	LoginPage login= new LoginPage(driver);
	login.enterUsername(usernamevalue).enterPassword(password).clicksubmit();
	String expected = "7rmart supermarket";
	String actual = login.gettext();
	Assert.assertEquals(actual, expected,Constant.INVALIDCREDENTIALERROR);
	
	
}
@DataProvider(name="loginProvider")
public Object[][] getDataFromDataProvider() throws IOException{
	return new Object[][]
	{
		new Object[] {"admin" , "admin22"},
		new Object[] {"admin123", "123"},
		//new Object[] {"admin" ,"admin"}
	};
	
}
}



