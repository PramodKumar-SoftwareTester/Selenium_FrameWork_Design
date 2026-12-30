package Selenium_Automation_Testing_Frameworks.AbstractComponents;

import Selenium_Automation_Testing_Frameworks.page_objects.Cart_Page;
import Selenium_Automation_Testing_Frameworks.page_objects.Order_Page;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Utility_AbstractComponent {


    WebDriver driver;
    public Utility_AbstractComponent(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver,this);

    }

    @FindBy(css = "[routerlink*='cart']")
    WebElement CartPage;

    @FindBy(css = "[routerlink*='myorders']")
    WebElement OrderHeader;

    public void waitForElementToAppear(By findby)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(findby));
    }

    public void waitWebElementToAppear(WebElement findBy)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(findBy));
    }

    public void waitForElementToDisappear(WebElement ele)
    {
        //we can use Thread.sleep(3000) if we need fast responce
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.invisibilityOf(ele));
    }

    public Cart_Page goToCartPage()
    {
        CartPage.click();
        Cart_Page Carts = new Cart_Page(driver);
        return Carts;
    }

    public Order_Page goToOrderPage()
    {
        OrderHeader.click();
        Order_Page Orders = new Order_Page(driver);
        return Orders;
    }

//    public void actionsOnWebElements(WebElement actionEle, String Keys)
//    {
//        Actions act = new Actions(driver);
//        act.sendKeys(actionEle,Keys).build().perform();
//    }
//
//    public void actionOnWebPageFeilds(WebElement field)
//    {
//        Actions act = new Actions(driver);
//        act.scrollToElement(field).perform();
//    }

}
