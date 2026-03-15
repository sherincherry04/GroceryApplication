package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageContactPage {
	
	public WebDriver driver;
	//declare WEbDriver 
	public ManageContactPage(WebDriver driver) 
	{     
		  this.driver=driver;
		  //class     //initialise the elements of page factory
		  PageFactory.initElements(driver, this); 
	}

	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/contact/edit_contact?edit=1']")
	private WebElement clickeditbutton;
	
	@FindBy(id="phone")
	private WebElement phonefield;
	
	@FindBy(id="email")
	private WebElement emailfield;
	
	@FindBy(xpath="//button[@class='btn btn-block-sm btn-info']")
	private WebElement updatebutton;
	
	//assertion
	@FindBy(xpath="//h5[text()=' Alert!']")
		private WebElement alertsuccess;
	
	public ManageContactPage actionEditbutton() {
		clickeditbutton.click();
		return this;
	}
		
    public ManageContactPage enterphonefield(String phonevalue) {
	   phonefield.clear();
	   phonefield.sendKeys(phonevalue);  
	   return this;
   }
    public ManageContactPage enteremailfield(String emailvalue) {
	   emailfield.clear();
	   emailfield.sendKeys(emailvalue);  
	   return this;
   }
    public ManageContactPage clickupdateButton() {
	   
    JavascriptExecutor js=(JavascriptExecutor)driver;
    
    js.executeScript("arguments[0].click();",updatebutton);
    return this;
	
   }
    public String getalert() {
    	  return alertsuccess.getText();
}
    }