package utility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryLogic implements IRetryAnalyzer {
	int initial_Count = 0;
	int finalCount = 2;

	@Override

	public boolean retry(ITestResult result) {

		if (initial_Count < finalCount) {

			initial_Count++;
			return true;

		}
		
		return false;
	}

}
