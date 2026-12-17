package Base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import DrivesFactory.DriverFactory;
import Utilities.ConfigReader;
import Utilities.ScreenshotUtils;


public class BaseTest {
	 
	protected WebDriver driver;

	    protected ConfigReader config;

	    @BeforeMethod

	    public void setUp() {

	        config = new ConfigReader();

	        driver = DriverFactory.getDriver(
	                config.getProperty("browser"));

	       if (System.getenv("CI") == null && Boolean.parseBoolean(
        config.getProperty("maximize"))) {
	            driver.manage().window().maximize();

	        }

	        driver.manage().timeouts().implicitlyWait(

	                Duration.ofSeconds(

	                        Long.parseLong(

	                                config.getProperty("implicitWait")

	                        )

	                )

	        );

	        driver.get(config.getProperty("baseUrl"));

	    }

	    // Used by the report listener to attach a screenshot when a test fails
	    public WebDriver getDriver() {
	        return driver;
	    }

	    @AfterMethod

	    public void tearDown(ITestResult result) {

	    	 if (driver != null) {
	    		 
	             if (result.getStatus() == ITestResult.FAILURE) {
	  
	                 String testName = result.getMethod().getMethodName();
	  
	                 ScreenshotUtils.captureScreenshot(driver, testName);
	             }

	            driver.quit();

	        }

	    }

 }


