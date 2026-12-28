package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import utilities.Elementutils;

public class CoursesPage {
	private  WebDriver driver;
	private Elementutils utils;
	
	
	private By coursemodule=By.xpath("//button[contains(text(),'Courses')][1]");
	private By coursesPageHeading = By.xpath("//h1[contains(text(),'Explore Accredited')]");
	private By disciplineDropdown = By.xpath("//h4[normalize-space()='Discipline']/following::select[1]");
	 private By courseCards = By.xpath("//main//a[contains(@class,'group')]");
	public CoursesPage(WebDriver driver) {
		this.driver = driver;
        this.utils = new Elementutils(driver);
    }
    public void clickCoursesModule() {
        utils.click(coursemodule);
    }
    public boolean isCoursesPageDisplayed() {
        return utils.isDisplayed(coursesPageHeading);
    }
    public void selectDiscipline(String discipline) {
        utils.selectByVisibleText(disciplineDropdown, discipline);
    }
   public boolean verifyReleventCoursesDisplayed() {
        return utils.isDisplayed(courseCards);
    }
   public String getSelectedDiscipline() {
	    Select select = new Select(driver.findElement(disciplineDropdown));
	    return select.getFirstSelectedOption().getText();
	}
    // Delivery format
    public void selectDeliveryFormats() {
        // Implement after confirming checkbox locators
    }

    public boolean verifyDeliveryFormatSelection() {
        // Implement after confirming checkbox behaviour
        return false;
    }

    // Program duration
    public void selectProgramDurations() {
        // Implement after confirming dropdown locator and options
    }

    public boolean verifyProgramDurationSelection() {
        // Implement after confirming expected filter behaviour
        return false;
    }

    // Free enrollment
    public void selectFreeEnrollment() {
        // Implement after confirming checkbox locator
    }

    public boolean verifyFreeEnrollmentSelection() {
        // Implement after confirming expected filter behaviour
        return false;
    }

    // Course sorting
    public void selectSortOption(String sortValue) {
        // Implement after confirming sort dropdown locator
    }

    public boolean verifyCourseSorting(String sortValue) {
        // Implement after confirming course card details
        return false;
    }

    // Course, skill and institute search
    public void searchCourses(String searchType, String searchText) {
        // Implement after confirming search field and search-type locators
    }

    public boolean verifySearchResult(
            String searchType,
            String searchText,
            String expectedResult) {
        // Implement after confirming the actual result/empty-state locators
        return false;
    }	
}
