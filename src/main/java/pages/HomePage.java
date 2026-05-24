package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
	
	private static final Logger log = LogManager.getLogger(HomePage.class);
	public HomePage(WebDriver driver)
	{
		super(driver);
		}
//Locators
	private By homelink=By.xpath("//a[normalize-space()='Home']");
	private By categorySection= By.xpath("//div[@id='accordian']");
	private By men= By.xpath("//a[normalize-space()='Men']");
	private By women=By.xpath("//a[normalize-space()='Women']");
	private By children=By.xpath("//a[normalize-space()='Kids']");
	private By automationText= By.xpath("//span[text()='Automation']");
	private By addCart=By.xpath("//a[@data-product-id='1']");
	
	//actions
	public void clickonHome()
	{
		click(homelink);
	}
	
	public void categorySection()
	{
		visiblityOfElement(categorySection);
	}
	public void categoryAllsection(String Exmen, String Exwomen, String Exkids)
	{
		verifyText(getText(men), Exmen);
		verifyText(getText(women), Exwomen);
		verifyText(getText(children),Exkids);
	}
	
	public void automationText(String text)
	{
		verifyText(getText(automationText),text);
		log.info("Textttt"+getText(automationText));
	}
	
	public void addToCart()
	{
		click(addCart);
	}
	
	
	
}
