package com.demoQA.qa.pages;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.demoQA.qa.base.TestBase;

public class LoginPage extends TestBase {
	
	
	//PageFactory - OBject Reposatory
	@FindBy(name="username")
	WebElement username;
	
	@FindBy(name="password")
	WebElement password;
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement loginBtn;
	
	
	public LoginPage()
	{
		PageFactory.initElements(driver, this);
	}
		
	
	public String validatePagetitle() {
		return driver.getTitle();
	}
	
	public DashboardPage userLogin(String usnm, String pwd)
	{
		username.sendKeys(usnm);
		password.sendKeys(pwd);
		loginBtn.click();
		return new DashboardPage();
	}
}
