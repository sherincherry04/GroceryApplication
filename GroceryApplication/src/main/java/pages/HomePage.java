package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
public WebDriver driver;
public HomePage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver,this);
}

//@FindBy(linkText = "Admin") private WebElement admin;
@FindBy(xpath = "//a[@data-toggle='dropdown']")
private WebElement admin;

@FindBy(xpath = "//a[@href='https://groceryapp.uniqassosiates.com/admin/logout'and @class='dropdown-item']")
private WebElement logout;

@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-admin' and @class='small-box-footer']")
private WebElement adminmoreinfo;

@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-contact' and @class='small-box-footer']")
private WebElement contactadmininfo;

@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-news' and @class='small-box-footer']")
private WebElement newsadmininfo;

public HomePage clickadmin() {
	
	admin.click();
	return this;
}
public LoginPage clicklogout() {
	  logout.click();
	  return new LoginPage(driver);
} 

public AdminPage clickMoreInfo() {
	adminmoreinfo.click();
	return new AdminPage(driver);
}
public ManageContactPage clickcontactadmninfo() {
	contactadmininfo.click();
	return new ManageContactPage(driver);
			
}
public ManageNewsPage clicknewsadmninfo() {
	newsadmininfo.click();
	return new ManageNewsPage(driver);
			
}
}
