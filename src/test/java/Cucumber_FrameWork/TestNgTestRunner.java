package Cucumber_FrameWork;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//Cucumber -> TestNg, JUnit
@CucumberOptions(features="src/test/java/Cucumber_FrameWork",glue="Selenium_Automation_Testing_FrameWorks.StepDefinitions",
monochrome=true,tags="@ErrorValidation",plugin={"html:target/cucumber.html"})
public class TestNgTestRunner extends AbstractTestNGCucumberTests {

}
