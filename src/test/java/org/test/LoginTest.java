package org.test;



import org.base.BaseTest;
import org.pages.HomePage;
import org.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest
{
	@Test
	public void validLoginTest()
	{
		HomePage home = new HomePage(driver);
		home.clicklogin();
		
		LoginPage login = new LoginPage(driver);
		login.login("monicaselas2010@gmail.com", "Monika@1790");
		
		Assert.assertTrue(home.isLoggedInDisplayed());
		
		Assert.assertTrue(home.isLogoutVisible());
	}
	
}
