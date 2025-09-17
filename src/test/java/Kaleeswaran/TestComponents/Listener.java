package Kaleeswaran.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import Kaleeswaran.resources.ExtentReportNG;

public class Listener extends BaseTest implements ITestListener{
	ExtentTest test;
	
	ExtentReports extent = ExtentReportNG.extentConfig();
	
	ThreadLocal <ExtentTest>extentTest = new ThreadLocal<ExtentTest>(); // thread safe
	
	 @Override
	    public void onTestStart(ITestResult result) {
               test = extent.createTest(result.getMethod().getMethodName());
               extentTest.set(test);
	    }

	    @Override
	    public void onTestSuccess(ITestResult result) {
	        // Code to run when a test passes
	    	
	    	extentTest.get().log(Status.PASS, "Test is passed");
	    }

	    @Override
	    public void onTestFailure(ITestResult result) {
	        // Code to run when a test fails
	    	
	    	test.log(Status.FAIL, "Test is failed");
	    	extentTest.get().fail(result.getThrowable());
	    	
	    	try {
				driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			
	    	String filePath = null;
			try {
				filePath = getScreenshot(result.getMethod().getMethodName(), driver);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
				
				extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
				
			
	    }

	    @Override
	    public void onTestSkipped(ITestResult result) {
	        // Code to run when a test is skipped
	    }

	    @Override
	    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
	        // Rarely used
	    }

	    @Override
	    public void onTestFailedWithTimeout(ITestResult result) {
	        // Handle timeout failures
	    }

	    @Override
	    public void onStart(ITestContext context) {
	        // Before <test> tag in testng.xml starts
	    }

	    @Override
	    public void onFinish(ITestContext context) {
	        extent.flush();
	    }

}
