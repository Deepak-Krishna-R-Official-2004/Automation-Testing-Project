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
	                 logFailureDiagnostics(testName);
	             }

	            driver.quit();

	        }

	    }

 
	    // Prints what the browser actually saw, so a CI-only failure can be diagnosed from the log
	    private void logFailureDiagnostics(String testName) {
	        try {
	            String body = driver.findElement(org.openqa.selenium.By.tagName("body")).getText();
	            System.out.println("=== DIAG [" + testName + "] ===");
	            System.out.println("URL   : " + driver.getCurrentUrl());
	            System.out.println("TITLE : " + driver.getTitle());
	            System.out.println("BODY  : " + body.substring(0, Math.min(body.length(), 600)).replace("\n", " | "));
	            for (org.openqa.selenium.logging.LogEntry e :
	                    driver.manage().logs().get(org.openqa.selenium.logging.LogType.BROWSER)) {
	                System.out.println("CONSOLE " + e.getLevel() + ": " + e.getMessage());
	            }
	            System.out.println("=== END DIAG ===");
	        } catch (Exception ex) {
	            System.out.println("DIAG failed: " + ex.getMessage());
	        }
	    }

 }
