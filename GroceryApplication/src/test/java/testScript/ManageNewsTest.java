package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constants.Constant;
import mainProject.Base;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageNewsPage;
import utility.ExcelUtility;

public class ManageNewsTest extends Base{
	HomePage home;
	ManageNewsPage news;

@Test(description="User is able to add News")
public void verifyWhetherUsercanAbleToAddNews() throws IOException {
	String usernamevalue=ExcelUtility.readStringData(0, 0,"LoginPage");
	String password=ExcelUtility.readStringData(0, 1,"LoginPage");
	
	LoginPage login= new LoginPage(driver);
	login.enterUsername(usernamevalue).enterPassword(password);
	home=login.clicksubmit(); 

	
	news=home.clicknewsadmninfo();
	
	String newsvalue=ExcelUtility.readStringData(0, 0,"NewsPage");
	
	news.actionNewsbutton().enternews(newsvalue).clicksave();
	
	boolean newsdata = news.isNewsDisplayed();
	Assert.assertTrue(newsdata,Constant.ADDNEWSERROR);
			
   
}
@Test(description="user can able to search news ")
public void verifyWhetherUsercanAbleTosearchNews() throws IOException {
	String usernamevalue=ExcelUtility.readStringData(0, 0,"LoginPage");
	String password=ExcelUtility.readStringData(0, 1,"LoginPage");
	
	LoginPage login= new LoginPage(driver);
	login.enterUsername(usernamevalue).enterPassword(password);
	home=login.clicksubmit();; 
	news=home.clicknewsadmninfo();
	
	String searchvalue=ExcelUtility.readStringData(0, 0,"NewsPage");
	news.clickSearch().enterSearch(searchvalue).searchSubmit();
	
	Boolean searchnews = news.istableisEmpty();
	Assert.assertTrue(searchnews,Constant.SEARCHNEWSERROR);
	

}
}
