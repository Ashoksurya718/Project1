package Utility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Retrylogic implements IRetryAnalyzer

{
	
	int Intialvlaue =0;
	int Retryvalue =1;

	@Override
	public boolean retry(ITestResult result) {

    if(Intialvlaue<Retryvalue)
    {
    	Intialvlaue++;
    	return true;  //logic starts//
    }
		return false; //logic stops//
	}

}
