package pages;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import constants.* ;

import static common.CommonActions.*;

public class HomePage {
	WebDriver driver;

	public HomePage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//a[@href='/course/dashboard/view-course-materials/']")
	WebElement viewcourse;
	@FindBy(xpath = "//button[contains(text(),'Automation')]")
	WebElement automation;

	@FindBy(xpath = "//span[contains(text(),'Enroll')]")
	WebElement enroll;

	@FindBy(xpath = "//a[contains(text(),'Enroll')]")
	WebElement enrollInTab;

	// first name
	@FindBy(xpath = "//input[@name='f_name']")
	WebElement firstName;
	
	@FindBy(xpath = "//small[contains(text(), ' Must be alphabetic characters. ')]")
	WebElement alphabeticCharactersErrorMessageUnderTheField;
	
	@FindBy(xpath = "//small[@id='id_f_name_error']")
	WebElement fNameRequiredFiledErrorMesssage;

	// middle name
	@FindBy(xpath = "//input[@name='m_name']")
	WebElement middleName;

	// last name
	@FindBy(xpath = "//input[@name='l_name']")
	WebElement lastName;

	// select profession
	@FindBy(xpath = "//select[@name='i_am']")
	WebElement selectProfession;

	@FindBy(xpath = "//select[@name='i_am']/option")
	List<WebElement> selectProfessionlist;

	// select course
	@FindBy(xpath = "//select[@name='course_wish_to_enroll']")
	WebElement selectCourse;

	@FindBy(xpath = "//select[@name='course_wish_to_enroll']/option")
	List<WebElement> selectCourseList;

	//phone number
	@FindBy(xpath = "//input[@name='phone']")
	WebElement phoneNum;

	// email address
	@FindBy(xpath = "//input[@name='email']")
	WebElement emailAdd;

	// password
	@FindBy(xpath = "//input[@name='password']")
	WebElement pass;

	// select gender
	@FindBy(xpath = "//select[@id='id_gender']")
	WebElement selectGender;

	@FindBy(xpath = "//select[@id='id_gender']/option")
	List<WebElement> selectGenderList;

	@FindBy(xpath = "//option[text()='Female']")
	WebElement enterGender;

	// personal image
	@FindBy(xpath = "//input[@name='image']")
	WebElement chooseImage;

	// photoId
	@FindBy(xpath = "//input[@name='photo_id']")
	WebElement choosePhotoId;

	// birth year
	@FindBy(xpath = "//select[@name='birth_year']")
	WebElement selectBirthYear;

	// birth year
	@FindBy(xpath = "//select[@name='birth_month']")
	WebElement selectBirthMonth;

	@FindBy(xpath = "//select[@name='birth_month']/option")
	List<WebElement> selectBirthMonthList;

	// birth year
	@FindBy(xpath = "//select[@name='birth_date']")
	WebElement selectBirthDate;

	// home address
	@FindBy(xpath = "//input[@name='home_address_line_1']")
	WebElement homeAdd1;

	@FindBy(xpath = "//input[@name='home_address_line_2']")
	WebElement homeAdd2;

	// city
	@FindBy(xpath = "//input[@name='city']")
	WebElement enterCity;

	// state status
	@FindBy(xpath = "//select[@id='id_state']")
	WebElement selectState;

	@FindBy(xpath = "//select[@id='id_state']/option")
	List<WebElement> selectStateList;

	@FindBy(xpath = "//option[text()='Maryland']")
	WebElement enterState;

	// zipcode
	@FindBy(xpath = "//input[@name='zip_code']")
	WebElement enterZipcode;

	// Immigration status
	@FindBy(xpath = "//select[@id='id_immigration_status']")
	WebElement selectImmigrationStatus;

	@FindBy(xpath = "//select[@id='id_immigration_status']/option")
	List<WebElement> selectImmigrationStatusList;

	// date of arrival
	@FindBy(xpath = "//input[@id='id_arrival_date']")
	WebElement enterDateOfArriVal;

	// emergency contact
	@FindBy(xpath = "//input[@id='id_emergency_contact']")
	WebElement enterEmergencyContact;

	// know about us
	@FindBy(xpath = "//input[@id='id_know_us']")
	WebElement knowus;

	// higher education
	@FindBy(xpath = "//select[@id='id_highest_education']")
	WebElement selectHigherEducation;

	@FindBy(xpath = "//select[@id='id_highest_education']/option")
	List<WebElement> selectHigherEducationList;

	@FindBy(xpath = "//option[text()='Graduate']")
	WebElement enterHigherEducation;

	// origin of country
	@FindBy(xpath = "//select[@id='id_country_of_origin']")
	WebElement selectOriginCountry;

	// primary language
	@FindBy(xpath = "//input[@id='selected_language']")
	WebElement selectPrimaryLanguage;
	
	@FindBy(xpath ="//div[text()='Bengali']")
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

	public void firstNameValidation() {
		verifyLengthOfTheFieldContent(firstName, Attribute.MAX_LENGTH, "25");
		pause(3000);
		elementSelected(firstName);
		inputText(firstName, "&$%*&$#^");
		
		pause(3000);
		verifyErrorMessageUnderTheField(alphabeticCharactersErrorMessageUnderTheField, Attribute.INNER_HTML,
				" Must be alphabetic characters. ");
		pause(3000);
		clearTextFromTheField(firstName);
		pause(3000);
		
		verifyErrorMessageUnderTheField(fNameRequiredFiledErrorMesssage, Attribute.INNER_HTML,
				" First Name is a required field. ");
		pause(3000);
		inputText(firstName, "4568346587436");
		pause(3000);
		verifyErrorMessageUnderTheField(alphabeticCharactersErrorMessageUnderTheField, Attribute.INNER_HTML,
				" Must be alphabetic characters. ");
		pause(3000);
		clearTextFromTheField(firstName);
		pause(3000);
		inputText(firstName, "Moh'am-mad Mo"); // expected First Name with allowed character
		pause(3000);

	}

	public void fillOutSubmitForm() {

		clickElement(firstName);

		inputTextThenClickTab(firstName, "Tania");
		pause(2000);
		inputTextThenClickTab(middleName, "");
		inputTextThenClickTab(lastName, "Sultana");
		pause(2000);
		selectElelementFromDropdownOnebyOne(selectProfession, selectProfessionlist);
		pause(2000);
		selectDropdown(selectProfession, "a Student");
		pause(2000);
		selectElelementFromDropdownOnebyOne(selectCourse, selectCourseList);
		pause(2000);
		selectDropdown(selectCourse, "Python");
		pause(2000);
		inputTextThenClickTab(phoneNum, "6467342981");
		pause(2000);
		inputTextThenClickTab(emailAdd, "jarinabibi18@gmail.com");
		pause(2000);
		inputTextThenClickTab(pass, "Tansul1971@");
		pause(2000);

		selectElelementFromDropdownOnebyOne(selectGender, selectGenderList);
		pause(2000);
		selectDropdown(selectGender, "Female");
		pause(2000);
		uploadPhotoImage(chooseImage, "./image/personalImage.jpg");
		pause(2000);
		uploadPhotoImage(choosePhotoId, "./image/photoId.png");
		pause(2000);

		scrollIntoViewTheElementUsingJavascriptExecutor(driver, submitButton);

		// (selectBirthYear, selectBirthYearList);
		pause(2000);
		selectDropdown(selectBirthYear, "1978");
		pause(2000);

		selectElelementFromDropdownOnebyOne(selectBirthMonth, selectBirthMonthList);
		pause(2000);
		selectDropdown(selectBirthMonth, "January");
		pause(2000);

		// selectElelementFromDropdownOnebyOne(selectBirthDate, selectBirthDateList);
		// pause(2000);
		selectDropdown(selectBirthDate, "1");
		pause(2000);

		inputTextThenClickTab(homeAdd1, "7405 Lesada drive");
		pause(2000);
		inputTextThenClickTab(homeAdd2, "");
		pause(2000);
		inputTextThenClickTab(enterCity, "Windsor Mill");
		pause(2000);

		inputTextThenClickTab(selectState, "Maryland");
		pause(2000);
		inputTextThenClickTab(enterZipcode, "21244");
		pause(2000);
		inputTextThenClickTab(selectImmigrationStatus, "Citizen");
		pause(2000);
		inputTextThenClickTab(enterDateOfArriVal, "10/20/2015");
		pause(2000);
		inputTextThenClickTab(enterEmergencyContact, "Sharif");
		pause(2000);

		inputTextThenClickTab(knowus, "Facebook");
		pause(2000);
		selectElelementFromDropdownOnebyOne(selectHigherEducation, selectHigherEducationList);
		pause(2000);
		selectDropdown(selectHigherEducation, "Graduate");
		pause(2000);
		inputTextThenClickTab(selectOriginCountry, "Bangladesh");
		pause(2000);

		//hoverOverAction(driver, doubleclickElement)
		inputTextThenClickTab(enterPrimaryLanguage, "Bengali");
		pause(2000);

		inputTextThenClickTab(signatureField, "Tania Sultana");
		pause(2000);
		clickElement(doubleclickElement); 
	
		clickElement(submitButton);
		
	}
		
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
