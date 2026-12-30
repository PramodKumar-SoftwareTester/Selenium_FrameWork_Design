package Selenium_Automation_Testing_FrameWorks.Test_Components;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Retry implements IRetryAnalyzer {

    int count=0;
    int max_retry=1;

    @Override
    public boolean retry(ITestResult iTestResult) {

        if(count<max_retry)
        {
            count++;
            return true;
        }
        return false;
    }
}
