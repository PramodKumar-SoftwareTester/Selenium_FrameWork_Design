package Selenium_Automation_Testing_FrameWorks.Tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import junit.framework.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Stand_anlone_Test {
    public static void main(String[] args) {

        //WebdriverManager -> to get the chrome version we using directly from browser and will install for our Project
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://rahulshettyacademy.com/client");

        //Object for Page Object Class
        //Landing_Page landingpage = new Landing_Page(driver);

        //Login to Web APP
        driver.findElement(By.xpath("//input[@id='userEmail']")).sendKeys("pramodkumar@gmail.com");
        driver.findElement(By.xpath("//input[@id='userPassword']")).sendKeys("Pk1234567890@");
        driver.findElement(By.xpath("//input[@id='login']")).click();

        //Selecting the Products
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'mb-3')]")));
        List<WebElement> Products = driver.findElements(By.xpath("//div[contains(@class,'mb-3')]"));

        WebElement prod = Products.stream().filter(p->p.findElement(By.cssSelector("b")).getText().
                        equals("ZARA COAT 3")).findFirst().orElse(null);//if need to use xpath use (".//b")
        prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
        //we can use last() - at x path if 2 same web element present - use - ".//dive[@class='card-body']/button[last()]"
        // in CSS select we use like - .card-body button:last-of-type

        //before click on Cart we will get toast message and loading also
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='toast-container']")));
        System.out.println("The Toaster Message is: "+ driver.findElement(By.xpath("//div[contains(@class,'toast-message')]")).getText());
        wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
        driver.findElement(By.cssSelector("[routerlink*='cart']")).click();

        //handling cart
        List<WebElement>CartProducts=driver.findElements(By.xpath("//*[@class='cartSection']/h3"));
        boolean match=CartProducts.stream().anyMatch(cart->cart.getText().equalsIgnoreCase("ZARA COAT 3"));
        //anymatch - any thing matching with teh Text and returns boolean
        Assert.assertTrue(match);

        //enter the Country and Proceed wit Order
        driver.findElement(By.cssSelector(".totalRow button")).click();//xpath - //li[contains(@class,'totalRow')]//button

        Actions act = new Actions(driver);
        act.sendKeys(driver.findElement(By.xpath("//input[@placeholder='Select Country']")),"india").build().perform();
        wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//section[contains(@class,'ta-results')]"))));
        List<WebElement> ddvalues = driver.findElements(By.xpath("//section[contains(@class,'ta-results')]//button"));
        for(WebElement op:ddvalues)
        {
            if (op.getText().equalsIgnoreCase("india"))
            {
                op.click();
                break;
            }
        }
        //we can use below also
        //driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
        //CSS - .ta-item:nth-of-type(2)

        // The Place Holder is slightly out of the lower Page so performed through actions
        WebElement submitBtn = driver.findElement(By.cssSelector(".action__submit"));
        act.scrollToElement(submitBtn).perform(); // Native Selenium 4 scroll
        submitBtn.click();
        //wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.cssSelector(".action__submit"))));
        //driver.findElement(By.cssSelector(".action__submit")).click();

        String ConfirmMessg = driver.findElement(By.cssSelector(".hero-primary")).getText();
        System.out.println("The Confirmation Message is: "+ConfirmMessg);
        Assert.assertTrue(ConfirmMessg.equalsIgnoreCase("Thankyou for the order."));
        driver.close();
    }
}
