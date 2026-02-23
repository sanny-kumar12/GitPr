package ecom_sample_automation.ecom_sample_automation_final_basetest;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Retry implements IRetryAnalyzer {

	int count = 0;
	int maxtry = 1;
	@Override
	public boolean retry(ITestResult result) {
		// TODO Auto-generated method stub
		if(count<maxtry) {
			count++;
			return true;
		}
		return false;
	}

	
	
}
