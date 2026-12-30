package Selenium_Automation_Testing_Frameworks.page_objects;

import Selenium_Automation_Testing_Frameworks.AbstractComponents.Utility_AbstractComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class Order_Page extends Utility_AbstractComponent {

    WebDriver driver;

    public Order_Page(WebDriver driver)
    {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//tr/td[2]")
    List<WebElement> Ordered_ProductNames;


    public boolean VerifyOrderDisplay(String ProductName)
    {
        boolean match=Ordered_ProductNames.stream().anyMatch(Order_s->Order_s.getText().equalsIgnoreCase(ProductName));
        return match;
    }

}
