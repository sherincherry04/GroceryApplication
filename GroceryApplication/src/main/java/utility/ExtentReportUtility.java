package utility;

import com.aventstack.extentreports.ExtentReports; 
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportUtility {

    // Static instance shared across the application
    public static final ExtentReports extentReports = new ExtentReports();
    //be shared accross the application

    public synchronized static ExtentReports createExtentReports() {

        ExtentSparkReporter reporter = new ExtentSparkReporter("./extent-reports/extent-report.html");// /. to get local path

        reporter.config().setReportName("7RMart Supermarket Project");

        extentReports.attachReporter(reporter);
        extentReports.setSystemInfo("Organization", "Obsqura");//
        extentReports.setSystemInfo("Name", "Sherin");//provide context of the report

        return extentReports;
    }
}