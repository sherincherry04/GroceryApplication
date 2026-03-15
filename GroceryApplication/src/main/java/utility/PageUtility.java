package utility;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PageUtility {
	
	//page helper class
public void selectDragDropWithValue(WebElement element, String value)
{ 
	Select object= new Select(element);
	object.selectByValue(value);
		
}
public void selectDragDropWithIndex(WebElement element,int index) {
	Select object=new Select(element);
	object.selectByIndex(index);
}

public void selectDragDropWithVisibleText(WebElement element,String text) {
	Select object=new Select(element);
	object.selectByVisibleText(text);
}

public void verifyDoubleClick() {
	
	Actions action = new Actions(null);
	action.doubleClick().build().perform();
	
}
public void verifysimplealert(WebDriver driver) {
	
	Alert a= driver.switchTo().alert();
	a.accept();
}

public void verifyconfirmAlert(WebElement confirmalert,WebDriver driver) {
	
	confirmalert.click();
	Alert a=driver.switchTo().alert();
	a.dismiss();
}
public void verifypromptalert(WebDriver driver,String textvalue) {
	
	Alert a=driver.switchTo().alert();
	a.sendKeys(textvalue);
	a.accept();
	
}
public void waitForElement(WebElement element, WebDriver driver) {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    wait.until(ExpectedConditions.visibilityOf(element));
}

}
