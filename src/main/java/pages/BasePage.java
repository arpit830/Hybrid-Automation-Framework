package pages;

import static org.testng.AssertJUnit.assertEquals;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.util.Assert;

import utils.WaitUtility;

public class BasePage {

	protected WebDriver driver;
	protected WaitUtility wait;
	
	//constructor of base page class
	public BasePage(WebDriver driver)
	{
		this.driver= driver;
		this.wait= new WaitUtility(driver);
	}
	
	
	public void sendKeys(By locator, String text)
	{
		wait.visibleElement(locator).sendKeys(text);
	}
	
	public void click(By locator)
	{
		wait.visibleElement(locator).click();
	}
	
	public Boolean visiblityOfElement(By locator)
	{
	return	wait.visibleElement(locator).isDisplayed();
	}
	
	public void verifyText(String actual, String expected)
	{
		assertEquals(actual, expected);
	}
	
	public String getText(By element)
	{
		return wait.visibleElement(element).getText();
		
	}
}
