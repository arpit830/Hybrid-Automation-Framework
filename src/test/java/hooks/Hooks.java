package hooks;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import reports.ExtentManager;
import utils.BrowserUtility;
import utils.ScreenshotUtility;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import io.cucumber.java.After;
public class Hooks {
	
	private static final Logger log = LogManager.getLogger(Hooks.class);
	private static ExtentReports extent =
            ExtentManager.getInstance();
	
	 private static ThreadLocal<ExtentTest> test =
	            new ThreadLocal<>();
	
	@Before
	public void init(Scenario scenario) {
		//System.out.println("Thread ID: " + Thread.currentThread().getId());
		 log.info("========== Test Started ==========");
		BrowserUtility.inItBrowser();
		System.out.println("Driver in Step: " + BrowserUtility.getDriver());
		 log.info("Browser Initialized Successfully");
		   ExtentTest extentTest =
	                extent.createTest(scenario.getName());

	        test.set(extentTest);
		
	}
	
	@After
	public void teardown(Scenario scenario)
	{
		String screenshotPath =
	            ScreenshotUtility.captureScreenshot(
	                    BrowserUtility.getDriver(),
	                    scenario.getName());
		
		if(scenario.isFailed())
	    {		 
			  // Save screenshot physically
			    screenshotPath =
			            ScreenshotUtility.captureScreenshot(
			                    BrowserUtility.getDriver(),
			                    scenario.getName());

			    System.out.println(
			            "Screenshot saved at: "
			                    + screenshotPath);

			    // Attach screenshot to cucumber report
			    byte[] screenshot =
			            ((TakesScreenshot)
			                    BrowserUtility.getDriver())
			                    .getScreenshotAs(
			                            OutputType.BYTES);

			    scenario.attach(
			            screenshot,
			            "image/png",
			            "Failure Screenshot");
			    
				 test.get().log(Status.FAIL,
		                    "Test Failed").addScreenCaptureFromPath(screenshotPath);

			    System.out.println("Scenario Failed");
	    }
		else
		{

            test.get().log(Status.PASS,
                    "Test Passed").addScreenCaptureFromPath(screenshotPath);
		}
		BrowserUtility.quitDriver();
		log.info("Browser Closed");
		extent.flush();
        log.info("========== Test Finished ==========");
	}
	
}
