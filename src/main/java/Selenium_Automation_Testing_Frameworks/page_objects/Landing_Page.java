package Selenium_Automation_Testing_Frameworks.page_objects;

import Selenium_Automation_Testing_Frameworks.AbstractComponents.Utility_AbstractComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Landing_Page extends Utility_AbstractComponent {

    WebDriver driver;

    public Landing_Page(WebDriver driver)
    {
        //to send to Parent class
        super(driver);

        //to get from Actual Scrit
        this.driver=driver;
        PageFactory.initElements(driver,this);

    }

    //WebElement ele = driver.findElement(By.xpath("//input[@id='userEmail']"));

    //Page Factory
    @FindBy(xpath = "//input[@id='userEmail']")
    WebElement User_Email;

    @FindBy(xpath = "//input[@id='userPassword']")
    WebElement Password;

    @FindBy(xpath = "//input[@id='login']")
    WebElement Submit;

    @FindBy(css = "[class*='flyInOut']")
    WebElement errorMsg;

    //Actions to Perform
    public Product_Catalogue loginpage_submit(String Email, String Pswrd)
    {
        User_Email.sendKeys(Email);
        Password.sendKeys(Pswrd);
        Submit.click();
        Product_Catalogue Product_s = new Product_Catalogue(driver);
        return Product_s;
    }

    public String getErrorMessage()
    {
        waitWebElementToAppear(errorMsg);
        String Error_Msg = errorMsg.getText();
        return Error_Msg;
    }
}
