package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest{
	
	
	@Test
	public void testValidLogin() {
		LoginPage loginPage=new LoginPage(driver);
		loginPage.enterUserName("admin@yourstore.com");
		loginPage.enterPassword("admin");
		loginPage.clickLogIn();
		
		System.out.println("Title of the page is: "+driver.getTitle());
		
	}

}
