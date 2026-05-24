package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage{

	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
   //Locators
    private By emailField = By.xpath("//input[@data-qa='login-email']");
    private By passField = By.xpath("//input[@data-qa='login-password']");
    private By login_button= By.xpath("//button[normalize-space()='Login']");
   
    //actions
    public void enterEmail(String email)
    {
    	sendKeys(emailField, email);
    }
    public void enterPassword(String pass)
    {
    	sendKeys(passField, pass);
    }
     public void clikOnLogin()
    {
       click(login_button);
    }
    }
