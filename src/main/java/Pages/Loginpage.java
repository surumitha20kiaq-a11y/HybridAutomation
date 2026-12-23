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

		public boolean sendopt() {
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

	}

