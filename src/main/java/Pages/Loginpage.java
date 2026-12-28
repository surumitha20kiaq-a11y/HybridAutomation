package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.Elementutils;

public class Loginpage {


	private Elementutils utils;
	private By signinbutton=By.xpath("//button[contains(text(),'Sign In')]");
    private By LoginLogo = By.xpath("//span[contains(text(),'C')][1]");
	private By Mobilenumber = By.xpath("//input[@type='tel']");
	private By Name = By.xpath("//input[@name='fullName']");
	private By sendonetimepasscodebutton= By.xpath("//button[contains(text(),'Send One-Time Passcode')]");
	private By otpfield=By.xpath("//input[@name='otp']");
	private By learnerportal=By.xpath("//h1[contains(text(),'Learner Portal')]");
	private By mobilevalidation=By.xpath("//p[contains(text(),'Enter a valid 10-digit mobile number')]");
	private By verifybutton=By.xpath("//button[contains(text(),'Verify & Enter Learning Space')]");
	private By mylerningspace=By.xpath("//h1[contains(text(),'My Learning Space')]");

	public Loginpage( WebDriver driver) {
			this.utils= new Elementutils(driver);
	}
	

	public void enterMobilenumber(String mobilenumber) {
		utils.sendKeys(Mobilenumber, mobilenumber);
	}
		public void EnterName(String name) {
			utils.sendKeys(Name, name);
		}
		public void clicksendonetimepasscodebutton() {
			utils.click(sendonetimepasscodebutton);
		}

		public boolean isdisplayedOtpfield() {
			return utils.isDisplayed(otpfield);
		}
		public void clicksigninbutton() {
			utils.click(signinbutton);
		}
		public boolean displaylearner() {
			return utils.isDisplayed(learnerportal);
		}
		public boolean displaylogo() {
			return utils.isDisplayed(LoginLogo);
		}
		public boolean displaymobilevalidation() {
			return utils.isDisplayed(mobilevalidation);
		}
		
		public void sendopt(String otp) {
			 utils.sendKeys(otpfield,otp);
		}
		public void clickverifybutton() {
			utils.click(verifybutton);
		}
		public boolean isdisplayedlearningspace() {
			return utils.isDisplayed(mylerningspace);
		}
	}

