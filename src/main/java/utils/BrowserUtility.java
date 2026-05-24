package utils;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowserUtility {
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<WebDriver>();
	private static final Logger log = LogManager.getLogger(BrowserUtility.class);

//initialize browser
	public static void inItBrowser() {
		
		String browser = ConfigReader.getProperty("browser");
			switch (browser.toLowerCase()) {
			case "chrome":
				log.info("Launching Chrome browser...");
				WebDriverManager.chromedriver().setup(); 
				ChromeOptions option=new ChromeOptions();
                option.addArguments("--start-maximized");
				driver.set(new ChromeDriver(option));
                log.info("Browser launched Successfully");
				break;

			case "edge":
				log.info("Launching Edge browser...");
			    WebDriverManager.edgedriver().setup();
                driver.set(new EdgeDriver());
                driver.get().manage().window().maximize();
                log.info("Browser launched Successfully");
				break;
				
			default:
                throw new RuntimeException("Invalid browser: " + browser);
			}
			  String url = ConfigReader.getProperty("URL_Login");
		        log.info("Opening URL: {}", url);
		        getDriver().get(url);
		
	}
	
	//get driver
	public static WebDriver getDriver() {
		return driver.get();}
	
	//quit driver
	public static void quitDriver() {
		  if (driver.get() != null) {
	            driver.get().quit();
	            driver.remove();
	            log.info("Browser closed");
	}
}
}
