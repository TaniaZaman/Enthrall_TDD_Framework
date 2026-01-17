package pagesTest;

import org.testng.annotations.Test;

import baseUtil.BaseClass;

public class DashboardPageTest extends BaseClass {

	@Test
	public void clickViewCourseTest() {
		loginPage.loginButton();
		dashboardPage.clickViewCourseMaterials();
		dashboardPage.clickAutomation();
		dashboardPage.hoverActionsOnEnrollNow();
		// dashboardPage.firstNameValidation();
		// homePage.fillOutSubmitForm();
	}

//	@Test
//	public void clickViewCourseTest1()  {
//		loginPage.loginButton();
//		dashboardPage.clickViewCourseMaterials();
//		dashboardPage.clickAutomation();
//		dashboardPage.hoverActionsOnEnrollNow();
//	}
// tested by MIzi.

	@Test
	public void firstNameValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.firstNameValidation();
	}

	@Test
	public void middleNameValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.middleNameValidation();
	}
	

	@Test
	public void lastNameValidationTest() throws InterruptedException {

		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.lastNameValidation();

	}
	

	@Test
	public void iAmValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.professionValidation();

	}
	

	@Test
	public void courseValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.courseValidation();

	}
	

	@Test
	public void phoneNumberValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.phoneNumberValidation();

	}
	

	@Test
	public void emailAddressValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.emailAddressValidation();

	}

	
	@Test
	public void passwordValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.passwordValidation();

	}
	
	@Test
	public void genderValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.gendervalidation();
		
	}
	
	@Test
	public void choosePersonalImageValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.choosePersonalImagevalidation();
		
	}
	
	
	@Test
	public void choosePhotoIdValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.choosePhotoIdvalidation();
		
	}
	

	@Test
	public void dateOfBirthValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.dateOfBirthValidation();

	}
	

	@Test
	public void homeAddressValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.homeAddressLine1Validation();
		dashboardPage.homeAddressLine2Validation();

	}
	

	@Test
	public void cityValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.cityValidation();

	}
	
	
	@Test
	public void stateValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.stateValidation();
		
	}
	

	@Test
	public void zipCodeValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.zipCodeValidation();

	}
	
	
	@Test
	public void immigrationStatusValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.immigrationValidation();
		
	}
	
	
	@Test
	public void dateOfArrivalValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.dateOfArrivalValidation();
		
	}
	
	
	@Test
	public void emergencyContactValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.emergencyContactValidation();
		
	}
	
	
	@Test
	public void knowAboutUsValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.knowAboutUsValidation();
		
	}
	
	
	@Test
	public void higherEducationValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.higherEducationValidation();
		
	}
	
	
	@Test
	public void oringinCountryValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.originCountryValidation();
		
	}

	
	@Test
	public void primaryLanguageValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.primaryLanguageValidation();
	}
	
	
	@Test
	public void signatureValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.signatureValidation();

	}
	
	
	@Test
	public void doubleClickValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.useOfDoubleClickAction();
		
		
	}
	
	
	@Test
	public void SubmitFormValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.submitvalidation();
		
	}
	
	@Test
	public void rightClickBackCancelValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.rightClickBackCancelValidation();
		
	}
	
	@Test
	public void rightClickBackOkValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.rightClickBackOkValidation();
		
	}
	@Test
	public void rightClickCancelOkValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.rightClickCancelOkValidation();
		
	}
	
	@Test
	public void rightClickCancel2ValidationTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.rightClickcancel2Validation();
		
	}
	
	@Test
	public void happyPathOfSubmitFormTest() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		Thread.sleep(2000);
		dashboardPage.happyPathOfSubmitForm();
		
	}
}
