package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.CoursesPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CoursesSteps {
	 private CoursesPage page;

	    public CoursesSteps() {
	        WebDriver driver = driverFactory.getDriver();
	        page = new CoursesPage(driver);
	    }

	    @When("user click the courses module")
	    public void user_click_the_courses_module() {
	        page.clickCoursesModule();
	    }

	    @Then("user successfully navigate to the courses detailed page")
	    public void user_successfully_navigate_to_courses_detailed_page() {
	        Assert.assertTrue(page.isCoursesPageDisplayed());
	    }
	    @Then("discipline dropdown should display {string}")
	    public void discipline_dropdown_should_display(String expectedValue) {

	        String actualValue = page.getSelectedDiscipline();

	        Assert.assertEquals(actualValue, expectedValue,
	                "Default discipline dropdown value is incorrect");
	    }

	    @When("user selects discipline {string}")
	    public void user_selects_discipline(String discipline) {

	        page.selectDiscipline(discipline);
	    }

	    @Then("user should see relevant courses")
	    public void user_should_see_relevant_courses() {

	        Assert.assertTrue(page.verifyReleventCoursesDisplayed(),
	                "Relevant courses are not displayed");
	    }
	    

}
