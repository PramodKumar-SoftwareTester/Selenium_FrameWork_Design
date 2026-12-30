package Selenium_Automation_Testing_Frameworks.page_objects;

import Selenium_Automation_Testing_Frameworks.AbstractComponents.Utility_AbstractComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class Cart_Page extends Utility_AbstractComponent {

    WebDriver driver;

    public Cart_Page(WebDriver driver)
    {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//*[@class='cartSection']/h3")
    List<WebElement> Cart_Products;

    @FindBy(css = ".totalRow button")
    WebElement checkoutEle;

//    public List<WebElement> cartProducts()
//    {
//        return Cart_Products;
//
//    }

    public boolean VerifyProductsDisplay(String ProductName)
    {
        boolean match=Cart_Products.stream().anyMatch(cart->cart.getText().equalsIgnoreCase(ProductName));
        return match;
    }

    public Check_Out_Page goToCheckOut()
    {
        checkoutEle.click();
        return new Check_Out_Page(driver);

    }

}
