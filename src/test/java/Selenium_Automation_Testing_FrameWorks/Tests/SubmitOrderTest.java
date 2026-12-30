package Selenium_Automation_Testing_FrameWorks.Tests;

import Selenium_Automation_Testing_FrameWorks.Test_Components.Base_Test;
import Selenium_Automation_Testing_Frameworks.page_objects.*;
import junit.framework.Assert;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class SubmitOrderTest extends Base_Test

{
//    String ProductName = "ZARA COAT 3";
//    String Email = "pramodkumar@gmail.com";
//    String Password = "Pk1234567890@";
    String CountryName = "india";

        @Test (dataProvider = "getData",groups="Purchase")
        public void SubmitOrder(HashMap<String,String> Input) throws IOException, InterruptedException {

            //Launch Application
            //Selecting the Products from Product Catalogue
            Product_Catalogue Product_s = landingPage.loginpage_submit(Input.get("Email"), Input.get("Password"));
            List<WebElement> products = Product_s.get_ProductList();
            Product_s.addProductToCart(Input.get("ProductName"));

            //Handling Cart
            Cart_Page Carts = Product_s.goToCartPage();
            Boolean match = Carts.VerifyProductsDisplay(Input.get("ProductName"));
            Assert.assertTrue(match);

            //check out Page
            Check_Out_Page checkOutPage = Carts.goToCheckOut();
            checkOutPage.selectCountry(CountryName);
            Confirmation_Page confirmationPage = checkOutPage.submitOrder();
            String ConfirmMessage = confirmationPage.grtConfrmationMessage();
            Assert.assertTrue(ConfirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
        }

        //We have to verify that ZARA COAT 3 Product in Orders
    @Test(dependsOnMethods = {"SubmitOrder"},dataProvider = "getData")
    public void OrderHistoryTest(HashMap<String,String> Input)
    {
        Product_Catalogue Product_s = landingPage.loginpage_submit(Input.get("Email"), Input.get("Password"));
        Order_Page ordersPage = Product_s.goToOrderPage();
        Boolean match = ordersPage.VerifyOrderDisplay(Input.get("ProductName"));
        Assert.assertTrue(match);

    }


    /****** Data Provider *****/
//    @DataProvider
//    public Object[][] getData()
//    {
//        return new Object [][] {{"pramodkumar@gmail.com","Pk1234567890@","ZARA COAT 3"},{"pramodkumar@gmail.com","Pk1234567890@","ADIDAS ORIGINAL"}};
//    }

    @DataProvider
    public Object[][] getData() throws IOException {
//        HashMap<String,String> map = new HashMap<String,String>();
//        map.put("Email","pramodkumar@gmail.com");
//        map.put("Password","Pk1234567890@");
//        map.put("ProductName","ZARA COAT 3");
//
//        HashMap<String,String> map1 = new HashMap<String,String>();
//        map1.put("Email","pramodkumar@gmail.com");
//        map1.put("Password","Pk1234567890@");
//        map1.put("ProductName","ADIDAS ORIGINAL");

        // return new Object [][] {{map},{map1}};

        //by jaon File, using Hash Map class and utility and Base Test
        List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\Selenium_Automation_Testing_FrameWorks\\Data\\PurchaseOrder.json");
        return new Object [][] {{data.get(0)},{data.get(1)}};
    }

}
