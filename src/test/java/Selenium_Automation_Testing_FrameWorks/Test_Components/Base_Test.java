package Selenium_Automation_Testing_FrameWorks.Test_Components;

import Selenium_Automation_Testing_Frameworks.page_objects.Application_URL;
import Selenium_Automation_Testing_Frameworks.page_objects.Landing_Page;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

public class Base_Test {

    public WebDriver driver;
    public Landing_Page landingPage;

    public WebDriver initializeDriver() throws IOException {

        //Properties Class
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\java\\Selenium_Automation_Testing_FrameWorks\\Resources\\GlobalData.properties");
        prop.load(fis);

        String browserName = System.getProperty("browser")!=null? System.getProperty("browser"): prop.getProperty("browser");

        if(browserName.contains("chrome"))
        {
            //Chrome
            ChromeOptions options = new ChromeOptions();
            WebDriverManager.chromedriver().setup();
            if(browserName.contains("headless"))
            {
                options.addArguments("--headless=new");
                options.addArguments("window-size=1440,900");
            }
            driver = new ChromeDriver(options);
            if(!browserName.contains("headless"))
            {
                driver.manage().window().maximize(); //dont mention while headless, for normal mode we can mention
            }

        }

        else if(browserName.equalsIgnoreCase("edge"))
        {
            //Edge
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        }

        else if(browserName.equalsIgnoreCase("firefox"))
        {
            //Firofox
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        }

        //driver.manage().window().maximize(); //dont mention while headless, for normal mode we can mention
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        return driver;
    }

    public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException {
        //Read Json to String
        String jsonContent = FileUtils.readFileToString(new File(filePath),
                StandardCharsets.UTF_8);

        //String to Hash Map
        ObjectMapper mapper = new ObjectMapper();
        List<HashMap<String,String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {
        });
        return data;
    }

    /*********** Screen shot Capturing
     * @return**************/

    public String getScreenShot(String testCaseName) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File Source = ts.getScreenshotAs(OutputType.FILE);
        File destini = new File(System.getProperty("user.dir") + "\\Reports\\" + testCaseName + ".png");
        FileUtils.copyFile(Source,destini);
        return System.getProperty("user.dir") + "\\Reports\\" + testCaseName + ".png";
    }

    @BeforeMethod(alwaysRun = true)
    public Landing_Page launchApplication() throws IOException
    {
        driver = initializeDriver();
        Application_URL app_url = new Application_URL(driver);
        landingPage = app_url.App_URLs();
        return landingPage;
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser()
    {
        driver.close();
    }
}
