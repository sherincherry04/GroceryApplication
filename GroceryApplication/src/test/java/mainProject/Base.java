package mainProject;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.hpsf.Property;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import constants.Constant;
import io.github.bonigarcia.wdm.WebDriverManager;
import utility.ScreenshotUtility;



public class Base {
	Properties prop;
	FileInputStream file;
	public WebDriver driver;
	
	@BeforeMethod (alwaysRun=true)//alwaysrun =true  is for grouping
	@Parameters("browsers")
	
	public void initialiseBrowser(String browsers) throws IOException {
		prop=new Properties();
		file=new FileInputStream(Constant.CONFIGFILE);
		prop.load(file);
	
	if(browsers.equalsIgnoreCase("firefox")){
		
		//browser launching
		driver=new FirefoxDriver();
	}
	else if(browsers.equalsIgnoreCase("chrome")){
		driver=new ChromeDriver();
		
	}
	else if(browsers.equalsIgnoreCase("edge")) {
		WebDriverManager.edgedriver().clearDriverCache().forceDownload().setup();
		driver=new EdgeDriver();
	}
		//Url launching using get method
		driver.get(prop.getProperty("URL"));
		
		//maximise the window
		driver.manage().window().maximize();
		//WAIT COMMANDS
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		//explicit wait
		//fluent wait
			
	}
	@AfterMethod(alwaysRun=true) //for grouping
	public void closeBrowser(ITestResult itestresult) throws IOException{ //parametrised 
		//testcase status return by itestresult - tesct case life cycle manage
		if(itestresult.getStatus()==ITestResult.FAILURE) { 
			ScreenshotUtility screenshotutility=new ScreenshotUtility();
			screenshotutility.getScreenshot(driver, itestresult.getName());
			
		}
		
		
	}

}
