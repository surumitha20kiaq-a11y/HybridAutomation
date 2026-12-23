package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.Loginpage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
	WebDriver driver= driverFactory.getDriver();
Loginpage page=new Loginpage(driver);

@Given("user is on the Corzaar learner sign in page")
public void user_is_on_the_corzaar_learner_sign_in_page() {
    page.clicksigninbutton();
}
@Then("learner sign in page should be displayed")
public void learner_sign_in_page_should_be_displayed() {
   Assert.assertTrue(page.displaylearner(),"Login page is not displayed");
}

@When("user enter mobile numbers {string}")
public void user_enter_mobile_numbers(String string) {
   page.enterMobilenumber(string);
}
@When("user clicks the one time passcode button")
public void user_clicks_the_one_time_passcode_button() {
   page.clicksendonetimepasscodebutton();
}
@Then("user should see mobile validation {string}")
public void user_should_see_mobile_validation(String string) {
   Assert.assertTrue(page.sendopt(),"OTP field is not displayed");
}

@When("user enters valid mobilenumber {string}")
public void user_enters_valid_mobile_number(String string) {
  page.enterMobilenumber(string); 
}
@When("User clicks onetime passcode button")
public void user_clicks_onetime_passcode_button() {
   page.clicksendonetimepasscodebutton();
}
@When("user enter name {string}")
public void user_enter_name(String string) {
   page.EnterName(string);
   page.clicksendonetimepasscodebutton();
}
@Then("User should see name validation {string}")
public void user_should_see_name_validation(String string) {
	   Assert.assertTrue(page.sendopt(),"OTP field is not displayed");

}
}
