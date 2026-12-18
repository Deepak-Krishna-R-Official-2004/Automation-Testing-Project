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
                   options.addArguments("--no-sandbox");
                   options.addArguments("--disable-dev-shm-usage");
                   options.addArguments("--disable-gpu");
                   // Headless Chrome announces itself as "HeadlessChrome" in the user agent.
                   // Some sites serve a different page (or no data) to that, so look like normal Chrome.
                   options.addArguments("--user-agent=Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 "
                           + "(KHTML, like Gecko) Chrome/130.0.0.0 Safari/537.36");
                                                                     }

                   // Lets us read the browser console when a test fails (see BaseTest.tearDown)
                   java.util.Map<String, Object> logPrefs = new java.util.HashMap<>();
                   logPrefs.put("browser", "ALL");
                   options.setCapability("goog:loggingPrefs", logPrefs);

                  driver = new ChromeDriver(options);

	                break;

	        }

	        return driver;

	    }

}
