package ecom_sample_automation.ecom_sample_automation_final_Reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtendreportNG {
	

public static ExtentReports getReportData() {
	
	// ExtentSparkReporter is a helper class which is help for some configuration and this is report it its main class which is "ExtentReports"
	
		String path = System.getProperty("user.dir")+ "\\reports\\index.html";   // this is the path where report store or save
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);            // This line creates an HTML report generator for ExtentReports.
		reporter.config().setReportName("Sanny Automation Results");             // this is change the report name
		reporter.config().setDocumentTitle("TestCases Results");                 // this is change the report title name
		
		ExtentReports extent = new ExtentReports();           // This is responsible for all reporting execution 
		extent.attachReporter(reporter);                      // this is attach the ExtentSparkReporter in to the ExtentReports
		extent.setSystemInfo("Tester", "Sanny Kumar");        // This will add tester name in to the report
		return extent;

}


}
