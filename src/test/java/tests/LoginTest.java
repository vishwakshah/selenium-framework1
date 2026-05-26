package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import utils.Log;
import pages.LoginPage;

public class LoginTest extends BaseTest {

	@Test

	public void testValidLogin() {
		Log.info("Starting login test..");
		LoginPage logingPage = new LoginPage(driver);
		Log.info("Adding credentials..");
		logingPage.enterUsername(" admin@yourstore.com");
		logingPage.enterPassword("admin");
		logingPage.clickLogin();

		System.out.println("Title of the page is :" + driver.getTitle());
		Log.info("Verifying page title..");
		Assert.assertEquals(driver.getTitle(), "Just a moment...");
	}

}
