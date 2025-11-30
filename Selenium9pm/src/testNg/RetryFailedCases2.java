package testNg;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryFailedCases2 implements IRetryAnalyzer {
	
	
	int it=0;
	int ct=2;


	@Override
	public boolean retry(ITestResult result) {
		
		
		if (it<ct) {
			
			it++;
			
			return true;
		}
		
		return false;
	}

}
