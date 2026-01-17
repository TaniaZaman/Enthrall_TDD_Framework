package pages;


import static common.CommonActions.*;
import static common.CommonWaits.*;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	WebDriver driver;
	WebDriverWait wait;

	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	}

	@FindBy(xpath = "//img[@id='site_logo']")
	WebElement logo;
	@FindBy(xpath = "//a[@id='login-signup']")
	WebElement login;
	@FindBy(xpath = "//input[@name='username']")
	WebElement userId;
	@FindBy(xpath = "//input[@id='password']")
	WebElement password;
	@FindBy(xpath = "//button[@id='loginBtn']")
	WebElement loginButton;

	public void clickLogo() {
		logo.click();
		pause(4000);

	}

	public void clickLoginOrSignup() {
		clickElement(login);
		pause(4000);
	}

	public void loginPageTitleValidation() {
		pause(2000);
		verifyTitle(driver, "Enthrall");

	}

	public void loginPageUrlValidation() {
		pause(2000);
		verifyCurrentUrl(driver, "https://enthrallit.com/accounts/login/");

	}
		
	public void loginButton() {
		clickElement(login);
		elementEnabled(userId);
		clickElement(userId);
		inputTextThenClickTab(userId, "s.tania28@gmail.com");
		pause(2000);
		elementEnabled(password);
		inputText(password, "19711952A");
		pause(2000);
		elementEnabled(loginButton);
		clickElement(loginButton);
		verifyTitle(driver, "Enthrall");
		verifyCurrentUrl(driver, "https://enthrallit.com/dashboard/");

	}

}
