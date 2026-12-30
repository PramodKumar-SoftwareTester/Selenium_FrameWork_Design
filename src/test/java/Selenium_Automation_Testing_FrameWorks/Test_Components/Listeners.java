package Selenium_Automation_Testing_FrameWorks.Test_Components;

import Selenium_Automation_Testing_FrameWorks.Resources.ExtentReportsNG;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;

public class Listeners extends Base_Test implements ITestListener {

    ExtentTest Test;
    ExtentReports extent = ExtentReportsNG.getReportObject();
    ThreadLocal<ExtentTest> extent_Test = new ThreadLocal<ExtentTest>();//Thread safe
    @Override
    public void onTestStart(ITestResult result) {
        Test= extent.createTest(result.getMethod().getMethodName());
        extent_Test.set(Test);//putting teh Test into Thread safe
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        extent_Test.get().log(Status.PASS,"Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        extent_Test.get().fail(result.getThrowable());

        try{
            driver=(WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
        } catch (Exception e1) {
            e1.printStackTrace();
        }

        String filePath = null;
        try{
            filePath = getScreenShot(result.getMethod().getMethodName());
        } catch (IOException e) {
            e.printStackTrace();
        }
        extent_Test.get().addScreenCaptureFromPath(filePath,result.getMethod().getMethodName());

    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}
