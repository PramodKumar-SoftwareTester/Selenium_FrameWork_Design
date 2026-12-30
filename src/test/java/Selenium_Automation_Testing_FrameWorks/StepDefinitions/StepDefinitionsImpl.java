package Selenium_Automation_Testing_FrameWorks.StepDefinitions;

import Selenium_Automation_Testing_FrameWorks.Test_Components.Base_Test;
import Selenium_Automation_Testing_Frameworks.page_objects.*;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;
import org.openqa.selenium.WebElement;

import java.io.IOException;
import java.util.List;

public class StepDefinitionsImpl extends Base_Test {

    public Landing_Page landingPage;
    public Product_Catalogue Product_s;
    public Confirmation_Page confirmationPage;


    @Given("I landed on Ecommmerce Page") // Background
    public void I_Landed_On_Ecommerce_Page() throws IOException {
        //Calling the Landing Page Block
        landingPage =launchApplication();
    }

    @Given("^Logged in with Username (.+) and password (.+)$") //(.+) - is Regular Expression directly track the input
    public void Logged_in_With_UserName_Password(String userName, String Password)
    {
        Product_s = landingPage.loginpage_submit(userName,Password);
    }

    //need to use ^ - starting and $ at the end when used regular Expression

    @When("^I added product (.+) to Cart$")
    public void Added_product_to_Cart(String productName)
    {
        List<WebElement> products = Product_s.get_ProductList();
        Product_s.addProductToCart(productName);
    }

    @And("^Checkout (.+) and submit the order$")
    public void Checkout_and_Submit_Order(String productName)
    {
        Cart_Page Carts = Product_s.goToCartPage();
        Boolean match = Carts.VerifyProductsDisplay(productName);
        Assert.assertTrue(match);

        //check out Page
        Check_Out_Page checkOutPage = Carts.goToCheckOut();
        checkOutPage.selectCountry("India");
        confirmationPage = checkOutPage.submitOrder();
    }

    @Then("{string} message is displayed on Confirmation Page")
    public void Confirmtion_Message(String string)
    {
        String ConfirmMessage = confirmationPage.grtConfrmationMessage();
        Assert.assertTrue(ConfirmMessage.equalsIgnoreCase(string));
    }

    @Then("{string} error message is displayed on Login Page")
    public void Error_Validation_on_Login_Page(String string)
    {
      Assert.assertEquals(string,landingPage.getErrorMessage());
    }
}
