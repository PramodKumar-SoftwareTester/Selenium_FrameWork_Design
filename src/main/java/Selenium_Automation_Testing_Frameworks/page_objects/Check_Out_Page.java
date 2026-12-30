package Selenium_Automation_Testing_Frameworks.page_objects;

import Selenium_Automation_Testing_Frameworks.AbstractComponents.Utility_AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class Check_Out_Page extends Utility_AbstractComponent {

    WebDriver driver;

    public Check_Out_Page(WebDriver driver)
    {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//input[@placeholder='Select Country']")
    WebElement country;

    @FindBy(xpath = "//section[contains(@class,'ta-results')]//button")
    List<WebElement> countryList;

    @FindBy(css = ".action__submit")
    WebElement Submit;

    By countryResults = By.xpath("//section[contains(@class,'ta-results')]");


    public void selectCountry(String Country_Name)
    {
        Actions act = new Actions(driver);
        act.sendKeys(country,Country_Name).build().perform();
        waitForElementToAppear(countryResults);
        for(WebElement op:countryList)
        {
            if (op.getText().equalsIgnoreCase(Country_Name))
            {
                op.click();
                break;
            }
        }
    }


    public Confirmation_Page submitOrder()
    {
        Actions act = new Actions(driver);
        act.scrollToElement(Submit).perform();
        Submit.click();
        return new Confirmation_Page(driver);
    }
}
