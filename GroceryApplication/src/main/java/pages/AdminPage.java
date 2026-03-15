package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import utility.PageUtility;

public class AdminPage{
	public WebDriver driver; //declare WEbDriver
	PageUtility page = new  PageUtility();
	
	public AdminPage(WebDriver driver) 
	{     
		  this.driver=driver;
		  //class     //initialise the elements of page factory
		  PageFactory.initElements(driver, this); 
	}

	@FindBy(xpath="//a[@class='btn btn-rounded btn-danger' and @onclick='click_button(1)']")
	private WebElement addnewUser;

	
	@FindBy(id="username")
	private WebElement Username;

	@FindBy(id="password")
	private WebElement Password;

	@FindBy(id="user_type")
	private WebElement Usertype;

//	@FindBy(xpath="//button[@type='submit' and @name='Create']")
//	private WebElement Submit;
			
	@FindBy(xpath="//a[@class='btn btn-rounded btn-primary'and @href='javascript:void(0)']")
	private WebElement SearchButton;

	@FindBy(id="un")
	private WebElement SearchUsername;	

	@FindBy(id="ut")
	private WebElement Roletype;

	@FindBy(xpath="//button[@class='btn btn-block-sm btn-danger' and @name='Search']")
	private WebElement Search;
	
	//assertion
	
	@FindBy(xpath="//table[@class='table table-bordered table-hover table-sm']/tbody/tr[1]")
	  private WebElement adminnewuser;
	
	
	@FindBy(xpath="//table[@class='table table-bordered table-hover table-sm']/tbody/tr[1]")
	private WebElement tablevalue;
	
	@FindBy(name="Create")
	private WebElement save;
	
	public AdminPage clickNewUser() {
		addnewUser.click();
		return this;
	}
	public AdminPage enterUsername(String usernamevalue) {
		Username.sendKeys(usernamevalue);
		return this;
	}
	public AdminPage enterPassword(String password) {
		Password.sendKeys(password);
		return this;
	}
//resuing page utility class
	public AdminPage selectUsertype() { 
		page.selectDragDropWithValue(Usertype, "admin");
		return this;
	}

	public AdminPage clicksavebutton() {
		save.click();
		return this;
	}
	public AdminPage clickSearch() {
		SearchButton.click();
		return this;
	}

	public AdminPage searchUsername(String usernamevalue) {
		SearchUsername.sendKeys(usernamevalue);
		return this;
	}
//resuing page utility class
	public AdminPage selectroleforsearch() 
	{   page.selectDragDropWithValue(Roletype,"admin");
	return this;
		
	}
    public AdminPage searchsubmit() {
		Search.click();
		return this;
	}
    //assertion 
    public boolean gettext() {
    	return adminnewuser.isDisplayed() ;
  	 // return adminnewuser.getText();
  	  
    }
    public boolean istableisEmptyorNot() {
    	
    	return tablevalue.isDisplayed();
    }

    
}