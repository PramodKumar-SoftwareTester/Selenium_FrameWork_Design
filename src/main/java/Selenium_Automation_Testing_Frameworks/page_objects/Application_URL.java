package Selenium_Automation_Testing_Frameworks.page_objects;

import Selenium_Automation_Testing_Frameworks.AbstractComponents.Utility_AbstractComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Application_URL extends Utility_AbstractComponent {
    WebDriver driver;

    public Application_URL(WebDriver driver)
    {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    public Landing_Page App_URLs()
    {
        driver.get("https://rahulshettyacademy.com/client");
        Landing_Page landingpage = new Landing_Page(driver);
        return landingpage;
    }
}
