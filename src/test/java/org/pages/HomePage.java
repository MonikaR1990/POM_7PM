package org.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage 
{
	public WebDriver driver;
	
	@FindBy(xpath = "//a[@href='/login']")
	WebElement loginLink;
	
	@FindBy(xpath = "//a[@href='/logout']")
	WebElement logoutLink;
	
	
	@FindBy(xpath = "//a[contains(text(), 'Logged')]")
	WebElement loggedInText;
	
	public HomePage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void clicklogin()
	{
		loginLink.click();
	}
	
	public void ClickLogOut()
	{
		logoutLink.click();
	}
	
	public boolean isLoggedInDisplayed()
	{
		return loggedInText.isDisplayed();
	}
	
	public boolean isLogoutVisible()
	{
		return logoutLink.isDisplayed();
	}
	
	
	
}
