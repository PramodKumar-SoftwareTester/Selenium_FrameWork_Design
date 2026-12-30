package Selenium_Automation_Testing_FrameWorks.Tests;

import Selenium_Automation_Testing_FrameWorks.Test_Components.Base_Test;
import Selenium_Automation_Testing_FrameWorks.Test_Components.Retry;
import Selenium_Automation_Testing_Frameworks.page_objects.Cart_Page;
import Selenium_Automation_Testing_Frameworks.page_objects.Product_Catalogue;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.List;

public class ErrorValidationsTests extends Base_Test {

    @Test(groups = {"ErrorHandlingTests"},retryAnalyzer = Retry.class)
    public void Submit_Order_Login_Error() throws IOException, InterruptedException
    {
        //Getting the Error Message and Comparing
        landingPage.loginpage_submit("Pramod12345@gmail.com","1233456");
        String ErrorMessageText = landingPage.getErrorMessage();
        System.out.println("The Error Message is: "+ErrorMessageText);
        Assert.assertEquals("Incorrect email or password.",ErrorMessageText);

    }

    @Test
    public void productErrorValidation()
    {
        String ProductName = "ZARA COAT 3";
        String Email = "pramodkumar@gmail.com";
        String Password = "Pk1234567890@";

        //Launch Application
        //Selecting the Products from Product Catalogue
        Product_Catalogue Product_s = landingPage.loginpage_submit(Email, Password);
        List<WebElement> products = Product_s.get_ProductList();
        Product_s.addProductToCart(ProductName);

        //Handling Cart
        Cart_Page Carts = Product_s.goToCartPage();
        Boolean match = Carts.VerifyProductsDisplay("ZARA COAT 333");
        Assert.assertFalse(match);
    }
}
