package stepDefinations;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utils.BrowserUtility;

public class LoginStep {

	private static final Logger log = LogManager.getLogger(LoginStep.class);
	LoginPage lp;

	@Given("User in login page")
	public void user_in_login_page() {
		  System.out.println("Driver in LoginStep: "
			        + BrowserUtility.getDriver());
		  System.out.println("Hook Thread: "
				    + Thread.currentThread().getId());
		lp= new LoginPage(BrowserUtility.getDriver());
	}
	
	@When("User enter user name {string} and password {string}")
	public void user_enter_user_name_and_password(String string, String string2) {
	   lp.enterEmail(string);
	   lp.enterPassword(string2);
	}
	@When("Click on the Login button")
	public void click_on_the_login_button() {
	   lp.clikOnLogin();
	}



}
