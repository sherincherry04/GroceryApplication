package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ManageNewsPage {
		public WebDriver driver;
		
		public ManageNewsPage(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver,this);
		}

@FindBy(xpath="//a[@class='btn btn-rounded btn-danger'and @href='https://groceryapp.uniqassosiates.com/admin/news/add']")
private WebElement newsActionButton;

@FindBy(id="news")
private WebElement newsvalue;

@FindBy(name="create")
private WebElement savenews;

@FindBy(xpath="//a[@class='btn btn-rounded btn-primary']")
private WebElement searchActionButton;

@FindBy(name="un")
private WebElement search;

@FindBy(name="Search")
private WebElement searchSubmitbutton;

@FindBy(xpath="//button[@class='btn btn-danger btn-fix']")
private WebElement clicksearch;

//assertion
@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']") 
private WebElement successalert;

@FindBy(xpath="//table[@class='table table-bordered table-hover table-sm']/tbody/tr[1]")
private WebElement tableassertion;

public ManageNewsPage actionNewsbutton() {
	newsActionButton.click();
	return this;
}
public ManageNewsPage enternews(String addnewsinput) {
	newsvalue.sendKeys(addnewsinput);
	return this;
	
}
public ManageNewsPage clicksave() {
	savenews.click();
	return this;
}
public boolean isNewsDisplayed() {
	
	return successalert.isDisplayed();
}
public ManageNewsPage clickSearch() {
	searchActionButton.click();	
	return this;
}
public ManageNewsPage enterSearch(String searchvalue) {
	search.sendKeys(searchvalue);
	return this;
		
}
public ManageNewsPage searchSubmit() {
	clicksearch.click();
	return this;
}

public boolean istableisEmpty() {
	
	return tableassertion.isDisplayed();
}


}

