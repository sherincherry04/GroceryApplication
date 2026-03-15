package utility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtility {
	public static int EXPLICITWAIT = 5;
public void waitUntilElementToBeClickable(WebDriver driver, WebElement element) {
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(EXPLICITWAIT));
	wait.until(ExpectedConditions.elementToBeClickable(element));
}
public void waitUntilAlertIsPresent(WebDriver driver, WebElement element) {
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(EXPLICITWAIT));
	wait.until(ExpectedConditions.alertIsPresent());
}
public void waitUntilelementToBeSelected(WebDriver driver, WebElement element) {
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(EXPLICITWAIT));
	wait.until(ExpectedConditions.elementToBeSelected(element));
	
}
public void waitUntilattributeToBeNotEmpty(WebDriver driver, WebElement element) {
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(EXPLICITWAIT));
	wait.until(ExpectedConditions.attributeToBeNotEmpty(element, null));
		
}
public void waitUntilframeToBeAvailableAndSwitchToIt(WebDriver driver, WebElement element) {
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(EXPLICITWAIT));
	wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(EXPLICITWAIT));
	
	
}
public void waitUntilinvisibilityOfAllElements(WebDriver driver, WebElement element) {
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(EXPLICITWAIT));
	wait.until(ExpectedConditions.invisibilityOfAllElements());
	
	
}


}
