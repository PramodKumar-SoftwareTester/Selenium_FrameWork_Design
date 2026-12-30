package Selenium_Automation_Testing_Frameworks.page_objects;

import Selenium_Automation_Testing_Frameworks.AbstractComponents.Utility_AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class Product_Catalogue extends Utility_AbstractComponent {

    WebDriver driver;

    public Product_Catalogue(WebDriver driver)
    {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    //Page Factory - when we have web elements
    @FindBy (xpath = "//div[contains(@class,'mb-3')]")
    List<WebElement> products;

    //these are used when only has locators not web elements
    By productsBy = By.xpath("//div[contains(@class,'mb-3')]");
    By addToCart = By.cssSelector(".card-body button:last-of-type");
    By ToastContainer = By.xpath("//div[@id='toast-container']");

    //By ToastMsgText = By.xpath("//div[contains(@class,'toast-message')]");
    @FindBy(xpath = "//div[contains(@class,'toast-message')]")
    WebElement Text_of_Toast;

    @FindBy(css = ".ng-animating")
    WebElement disappeared;

    public List<WebElement> get_ProductList()
    {
        waitForElementToAppear(productsBy);
        return products;
    }

    public WebElement getProductByName(String ProductName)
    {
        WebElement prod = get_ProductList().stream().filter(p->p.findElement(By.cssSelector("b")).getText().
                equals(ProductName)).findFirst().orElse(null);
        return prod;
    }

    public void addProductToCart(String ProductName)
    {
        WebElement prod = getProductByName(ProductName);
        prod.findElement(addToCart).click();
        waitForElementToAppear(ToastContainer);
        System.out.println("The Toaster Message is: "+ Text_of_Toast.getText());
        waitForElementToDisappear(disappeared);
    }


}
