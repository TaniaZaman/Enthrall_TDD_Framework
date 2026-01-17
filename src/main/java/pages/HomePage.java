package pages;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import constants.*;

import static common.CommonActions.*;

public class HomePage {
	WebDriver driver;

	public HomePage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	// primary language
	@FindBy(xpath = "//input[@id='selected_language']")
	WebElement selectPrimaryLanguage;

	@FindBy(xpath = "//div[text()='Bengali']")
	WebElement enterPrimaryLanguage;
	// signature
	@FindBy(xpath = "//input[@name='sign_by_name']")
	WebElement signatureField;

	@FindBy(xpath = "//input[@name='is_agree']")
	WebElement doubleclickElement;

	@FindBy(xpath = "//button[@id='acceptButton']")
	WebElement acceptButton;

	@FindBy(xpath = "//a[@id='termsLink']")
	WebElement termsAndConditions;

	@FindBy(xpath = "//button[@id='submit_button']")
	WebElement submitButton;

	// method

	public void useOfDoubleClickAction() {
		afterHoverOverClickToAnEelement(driver, selectPrimaryLanguage, enterPrimaryLanguage);
		pause(2000);
		Actions actions = new Actions(driver);
		actions.doubleClick(termsAndConditions).build().perform();
		pause(3000);

		clickElement(acceptButton);
		pause(3000);
		clickElement(doubleclickElement);
		clickElement(submitButton);
	}

}
