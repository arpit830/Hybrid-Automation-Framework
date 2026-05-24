package stepDefinations;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;
import utils.BrowserUtility;
import utils.WaitUtility;

public class HomeStep {
	HomePage HP;
	
	WaitUtility wait=new WaitUtility(BrowserUtility.getDriver());
	
	@When("user click on the Home page")
	public void user_click_on_the_home_page() {
		HP=new HomePage(BrowserUtility.getDriver());
	  HP.clickonHome();
	}
	@Then("Verify the {string} text")
	public void verify_the_text(String string) {
	    HP.automationText(string);
	}

	@When("User checks the category section")
	public void user_checks_the_category_section() {
		HP.categorySection();
		
	}

	@Then("{string}, {string}, and {string} categories should be displayed")
	public void and_categories_should_be_displayed(String men, String womens, String children) {
		
		HP.categoryAllsection(men,womens,children);
	    
	}
	
	@When("Click on the Add to Cart option")
	public void click_on_the_add_to_cart_option() {
		
		HP.addToCart();
	}




	
	
	
}
