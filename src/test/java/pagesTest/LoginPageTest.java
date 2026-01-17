package pagesTest;

import org.testng.annotations.Test;

import baseUtil.BaseClass;

public class LoginPageTest extends BaseClass {
	
	@Test
	public void clickLogoTest(){
		loginPage.clickLogo();

		
	}
	@Test
	public void clickLoginOrSignupTest(){
		loginPage.clickLoginOrSignup();;
		
		
	}
	
	@Test
	public void LoginButtonTest() throws InterruptedException {
		loginPage.loginButton();
		

	}
}
