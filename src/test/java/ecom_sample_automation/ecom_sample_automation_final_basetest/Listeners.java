package ecom_sample_automation.ecom_sample_automation_final_basetest;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import ecom_sample_automation.ecom_sample_automation_final_Reports.ExtendreportNG;

public class Listeners extends baseTest implements ITestListener {
	

	ExtentTest test;
	ExtentReports extent = ExtendreportNG.getReportData();
	ThreadLocal <ExtentTest> extentTest = new ThreadLocal<ExtentTest>();
	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		test = extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test); // this will assign unique thread id to the testcases 
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		extentTest.get().log(Status.PASS, "TestCases is Pass");
	
	}

	@Override
	public void onTestFailure(ITestResult result) {

		extentTest.get().fail(result.getThrowable()); // logs failure reason

	    try {
	        driver = (WebDriver) result.getTestClass()
	                .getRealClass()
	                .getField("driver")
	                .get(result.getInstance());
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    String filePath = null;

	    try {
	        filePath = getScreenshot(result.getMethod().getMethodName(), driver);
	    } catch (IOException e) {
	        e.printStackTrace();
	    }

	    if (filePath != null) {
	    	extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
	    }
	}

	
//	@Override
//	public void onTestFailure(ITestResult result) {
//		// TODO Auto-generated method stub
//		extentTest.get().fail(result.getThrowable());   // This will give us the error MSG like why test cases fail
//		try {
//			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
//		} catch (Exception e1) {
//			// TODO Auto-generated catch block
//			e1.printStackTrace();
//			
//			
//		String filePath = null;
//		try {
//			filePath = getScreenshot(result.getMethod().getMethodName(), driver);
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
//		}
//	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
	
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
	
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		extent.flush();
	}
	
	

}
