package Kaleeswaran.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportNG {
	
	public static ExtentReports extentConfig()
	{
		// ExtentReports and ExtentSparkReporter
		
		String path = System.getProperty("user.dir") + "\\reports\\index.html";
		
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		
		reporter.config().setReportName("Web Automation Practice");
		reporter.config().setDocumentTitle("Results");
		
		ExtentReports extent = new ExtentReports();
		
		extent.attachReporter(reporter);
		extent.setSystemInfo("TesterName", "Kaleeswaran S");
		
		return extent;
	}
	
}
