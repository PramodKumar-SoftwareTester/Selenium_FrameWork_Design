package Selenium_Automation_Testing_FrameWorks.Resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportsNG {

   public static ExtentReports getReportObject()
   {
       //Extent Spark Reporter
       String path = System.getProperty("user.dir")+"\\Reports\\Framework_Extent_Reports.html";
       ExtentSparkReporter reporter = new ExtentSparkReporter(path);
       reporter.config().setReportName("Web Automation Reports");
       reporter.config().setDocumentTitle("Test Results");

       //Extent Reports
       ExtentReports extent = new ExtentReports();
       extent.attachReporter(reporter);
       extent.setSystemInfo("Tester","Pramod");
       return extent;
   }

}
