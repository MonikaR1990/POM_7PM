package org.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignupPage 
{
	public WebDriver driver;

    @FindBy(name = "name")
    WebElement nameInput;

    @FindBy(xpath = "//input[@data-qa='signup-email']")
    WebElement emailInput;

    @FindBy(xpath = "//button[text()='Signup']")
    WebElement signupBtn;

    @FindBy(xpath = "//b[text()='Enter Account Information']")
    WebElement accountInfoText;
    
    @FindBy(xpath = "//p[contains(text(),'Email Address already exist')]")
    WebElement existingEmailMsg;
    
    public SignupPage(WebDriver driver)
    {
    	this.driver = driver;
    	PageFactory.initElements(driver, this);
    }
    
    public void signup(String name, String email)
    {
    	nameInput.sendKeys(name);
    	emailInput.sendKeys(email);
    	signupBtn.click();
    }
    public boolean isAccountInfoDisplayed()
    {
    	return accountInfoText.isDisplayed();
    }
    
    public String getExistingErrorMsg()
    {
    	return existingEmailMsg.getText();
    }
    
}
