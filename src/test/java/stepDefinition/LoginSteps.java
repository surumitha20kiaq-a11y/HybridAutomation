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
    Assert.assertTrue(page.displaylearner(),"Learner sign in page is not displayed");
}
//Scenario Outline: verify mobile number and name field validation
//When user enters mobile numbers "<MobileNumber>"
//And user enters names "<Name>"
//And user click sendone timepasscode buttons
//Then user should see OTP page validation "<ExpectedResult>"
//
//Examples:
//|MobileNumber           | Name          |ExpectedResult|
//|123456                 | !@#$%^&       | Invalid      |
//|ABCDRESZCHUI           | 1234567       | Invalid      |
//|!@#$%^&                |123456789098765| Invalid      |
//|98765432               | Priya         |  valid       |
//|123456789              |  kathir       |  valid       |
//|123456789012345        | Ramkumar      |  valid       |
//|9080479635             | Rahul Sharma  |  Valid       |

//@When("user enters mobile numbers {string}")
//public void user_enters_mobile_numbers(String mobileNumber) {
//  page.enterMobilenumber(mobileNumber);
//}
//
//@When("user enters names {string}")
//public void user_enters_names(String name) {
//   page.EnterName(name);
//}
//
//@When("user click sendone timepasscode buttons")
//public void user_click_sendone_timepasscode_buttons() {
//  page.clicksendonetimepasscodebutton();
//}
//
//@Then("user should see OTP page validation {string}")
//public void user_should_see_otp_page_validation(String expectedResult) {
//    if (expectedResult.trim().equalsIgnoreCase("Valid")) {
//        Assert.assertTrue(page.isdisplayedOtpfield());
//    } else {
//        Assert.assertTrue(page.displaymobilevalidation());
//    }
//}

@When("user enters mobile number {string}")
public void user_enters_mobile_number(String mobileNumber) {
    page.enterMobilenumber(mobileNumber);
}

@When("user enters name {string}")
public void user_enters_name(String name) {
    page.EnterName(name);
}

@When("user click sendone timepasscode button")
public void user_click_sendone_timepasscode_button() {
    page.clicksendonetimepasscodebutton();
}

@When("user enter OTP in field {string}")
public void user_enter_otp_in_field(String otp) {
    page.sendopt(otp);
}

@When("user click verify & enter learning space button")
public void user_click_verify_enter_learning_space_button() {
    page.clickverifybutton();
}

@Then("learner successfully navigate to my learning space")
public void learner_successfully_navigate_to_my_learning_space() {
Assert.assertTrue(page.isdisplayedlearningspace(), "My learning space is not displayed");
}
}