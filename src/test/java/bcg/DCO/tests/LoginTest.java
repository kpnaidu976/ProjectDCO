package bcg.DCO.tests;

import org.testng.annotations.Test;

import bcg.DCO.pageObjects.loginPage;
import bcg.DCO.testComponents.BaseTest;

public class LoginTest extends BaseTest {
	@Test
	public void testValidLogin() {
		
		loginPage LoginPage = new loginPage(driver);
		LoginPage.loginToApp( "admin", "12345678");
		 
	}
}
