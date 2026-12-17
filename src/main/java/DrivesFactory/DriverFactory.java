package DrivesFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
	
	
	   private DriverFactory() {
	    }

	    public static WebDriver getDriver(String browser) {

	        WebDriver driver;

	        switch (browser.toLowerCase()) {

	            case "firefox":

	                WebDriverManager.firefoxdriver().setup();

	                driver = new FirefoxDriver();

	                break;

	            case "edge":

	                WebDriverManager.edgedriver().setup();

	                driver = new EdgeDriver();

	                break;

	            case "chrome":

	            default:

	                WebDriverManager.chromedriver().setup();

	               ChromeOptions options = new ChromeOptions();

                   if (System.getenv("CI") != null) {
                   options.addArguments("--headless=new");
                   options.addArguments("--window-size=1920,1080");
                                                                     }

                  driver = new ChromeDriver(options);

	                break;

	        }

	        return driver;

	    }

}

	
		 
