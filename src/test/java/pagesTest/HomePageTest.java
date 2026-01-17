package pagesTest;

import org.testng.annotations.Test;

import baseUtil.BaseClass;
import pages.DashboardPage;

public class HomePageTest extends BaseClass {
	

	
		
	
	
	
	@Test
public void fillOutSubmitFormTest() throws InterruptedException {
		
	    driver.get("https://enthrallit.com/course/dashboard/enrolls/");
    Thread.sleep(2000);
	homePage.useOfDoubleClickAction();}
		
		
		
	

}
