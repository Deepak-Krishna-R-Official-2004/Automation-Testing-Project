package listeners;

import java.util.Arrays;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import Base.BaseTest;

/**
 * Builds an HTML report of every test run at reports/Kartly-Test-Report.html.
 * Failed tests get the error message and a screenshot of the browser.
 */
public class ExtentReportListener implements ITestListener {

    private static final String REPORT_PATH = "reports/Kartly-Test-Report.html";

    private static ExtentReports extent;

    private static final ThreadLocal<ExtentTest> currentTest = new ThreadLocal<>();

    private static synchronized ExtentReports getExtent() {

        if (extent == null) {

            ExtentSparkReporter spark = new ExtentSparkReporter(REPORT_PATH);
            spark.config().setDocumentTitle("Kartly Automation Report");
            spark.config().setReportName("Kartly E-commerce Test Automation");
            spark.config().setTheme(Theme.STANDARD);

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Tester", "Deepak Krishna R");
            extent.setSystemInfo("Framework", "Selenium WebDriver + TestNG (POM)");
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Java", System.getProperty("java.version"));
        }

        return extent;
    }

    @Override
    public void onTestStart(ITestResult result) {

        String name = result.getMethod().getMethodName();

        // Show data-driven inputs in the test name, e.g. searchProduct [Laptop]
        if (result.getParameters().length > 0) {
            name = name + " " + Arrays.toString(result.getParameters());
        }

        ExtentTest test = getExtent()
                .createTest(name, result.getMethod().getDescription())
                .assignCategory(result.getTestClass().getRealClass().getSimpleName());

        currentTest.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        currentTest.get().pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        ExtentTest test = currentTest.get();

        test.fail(result.getThrowable());

        Object instance = result.getInstance();

        if (instance instanceof BaseTest) {

            WebDriver driver = ((BaseTest) instance).getDriver();

            if (driver != null) {
                try {
                    String screenshot =
                            ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);

                    test.fail("Screenshot at failure",
                            MediaEntityBuilder.createScreenCaptureFromBase64String(screenshot).build());

                } catch (Exception e) {
                    test.warning("Could not capture screenshot: " + e.getMessage());
                }
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        if (currentTest.get() == null) {
            onTestStart(result);
        }

        currentTest.get().skip(result.getThrowable() != null
                ? result.getThrowable().getMessage()
                : "Test skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        getExtent().flush();
    }
}
