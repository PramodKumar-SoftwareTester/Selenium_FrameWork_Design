package Selenium_Automation_Testing_Frameworks.page_objects;

import Selenium_Automation_Testing_Frameworks.AbstractComponents.Utility_AbstractComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Confirmation_Page extends Utility_AbstractComponent {

    WebDriver driver;

    public Confirmation_Page(WebDriver driver)
    {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(css = ".hero-primary")
    WebElement confirmationMessage;

    public String grtConfrmationMessage()
    {
        String ConfirmMessage = confirmationMessage.getText();
        System.out.println("The Confirmation Message is: "+ConfirmMessage);
        return ConfirmMessage;
    }
}
