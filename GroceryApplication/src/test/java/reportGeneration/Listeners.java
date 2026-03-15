package reportGeneration;


import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import utility.ExtentReportUtility;

public class Listeners implements ITestListener{

	ExtentTest test;
	ExtentReports extent = ExtentReportUtility.createExtentReports();
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();

	public void onTestStart(ITestResult result) {

	ITestListener.super.onTestStart(result);  //RUN BEFORE TEST CASE 
	test = extent.createTest(result.getMethod().getMethodName()); //TEST CASE METHOD NAME FETCHED 
	extentTest.set(test);

	}
 
	public void onTestSuccess(ITestResult result) {

	ITestListener.super.onTestSuccess(result); //AUTOMATICALLY RUN WHEN TEST CASE PASS
	extentTest.get().log(Status.PASS, "Test Passed"); //REPORT - STATUS PASS AND DESCRIPTION 

	}

	public void onTestFailure(ITestResult result) {

	ITestListener.super.onTestFailure(result); // AUTOMATIVALLY RUN WHEN TEST CASE FAILS

	extentTest.get().log(Status.FAIL, "Test Failed"); //STATUS AND DECSRIPTION
	extentTest.get().fail(result.getThrowable());

	WebDriver driver = null;

	String testMethodName = result.getMethod().getMethodName();

	try {

	driver = (WebDriver) result.getTestClass().getRealClass().getDeclaredField("driver")
	.get(result.getInstance());
	} catch (IllegalArgumentException e) {

	e.printStackTrace();  // PRINT THE ERROR 
	} catch (IllegalAccessException e) {

	e.printStackTrace();
	} catch (NoSuchFieldException e) {

	e.printStackTrace();
	} catch (SecurityException e) {

	e.printStackTrace();
	}

	try {
	driver = (WebDriver) result.getTestClass().getRealClass().getDeclaredField("driver")
	.get(result.getInstance());
	} catch (Exception e) {
	}
	}

	public void onTestSkipped(ITestResult result) {

	ITestListener.super.onTestSkipped(result); // WHEN TEST CASE IS SKIP
	extentTest.get().log(Status.SKIP, "Test Skipped");
	
	String testMethodName = result.getMethod().getMethodName();

	}

	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

	ITestListener.super.onTestFailedButWithinSuccessPercentage(result); //INVOKE WHEN - BEFORE SUCCESS PERCENTAGE TEST CASE FAILS
	}

	public void onTestFailedWithTimeout(ITestResult result) { // TIMEOUT FAIL

	ITestListener.super.onTestFailedWithTimeout(result);
	}

	public void onStart(ITestContext context) {

	ITestListener.super.onStart(context);// EXECUTE BEFORE ALL
	}

	public void onFinish(ITestContext context) {

	ITestListener.super.onFinish(context); // EXECUTE AFTER ALL METHOD RUN 
	extent.flush(); // LOG THE DATA  INTO THE REPORT
	}

}
