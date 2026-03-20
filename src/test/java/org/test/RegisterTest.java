package org.test;

import org.base.BaseTest;
import org.pages.HomePage;
import org.pages.SignupPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegisterTest extends BaseTest
{
	@Test
    public void registerUserTest() 
	{
		HomePage home = new HomePage(driver);
		//home.clickSignupLogin();
		
		SignupPage signup = new SignupPage(driver);
        signup.signup("Bala", "bala123@test.com");

        Assert.assertTrue(signup.isAccountInfoDisplayed());
        
    }
}
