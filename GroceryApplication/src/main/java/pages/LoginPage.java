//element finding and actions performs here 

package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utility.WaitUtility;

public class LoginPage {
public WebDriver driver; //declare WEbDriver 
WaitUtility utility = new WaitUtility();
public LoginPage(WebDriver driver) 
{     
	  this.driver=driver;
	  //class     //initialise the elements of page factory
	  PageFactory.initElements(driver, this); 
}
//input[@name='username']
//input[@name='password']
  //for finding webelements - properties of page factory
  @FindBy(name="username") 
  private WebElement username;
  @FindBy(name="password")
  private WebElement password;
  @FindBy(xpath = "//button[@type='submit']") 
  private WebElement submit;
  @FindBy(xpath="//p[text()='Dashboard']")
  private WebElement dashboard;
  @FindBy(xpath="//b[text()='7rmart supermarket']")
  private WebElement text;
  
  public LoginPage enterUsername(String usernamevalue) {
	  username.sendKeys(usernamevalue);
	  return this;
  } 
 public LoginPage enterPassword(String passwordvalue) {
	  password.sendKeys(passwordvalue);
	  return this;
 }
  public HomePage clicksubmit () {
	  utility.waitUntilElementToBeClickable(driver, submit);
	  submit.click();
	  return new HomePage(driver);
  }
  public boolean isDashboardDisplayed() {
	  return dashboard.isDisplayed();
  }
  public String gettext() {
	  return text.getText();
  }
	  
  }
  
