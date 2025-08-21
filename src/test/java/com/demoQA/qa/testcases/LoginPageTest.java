package com.demoQA.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.demoQA.qa.base.TestBase;
import com.demoQA.qa.pages.DashboardPage;
import com.demoQA.qa.pages.LoginPage;

public class LoginPageTest extends TestBase {
	
	LoginPage loginPage;
	DashboardPage dashboardPage;
	
	public LoginPageTest()
	{
		super();
	}
	
	@BeforeMethod
	public void setUp()
	{
		initialization();
		loginPage = new LoginPage();

	}
	
	@Test(priority = 1)
	public void loginPageTitleTest()
	{
		String title=loginPage.validatePagetitle();
		Assert.assertEquals(title, "OrangeHRM");
	}
	
	@Test(priority = 2)
	public void userLoginTest()
	{
		dashboardPage=loginPage.userLogin(prop.getProperty("p_username"), prop.getProperty("p_password"));
		//dashboardPage=loginPage.userLogin("Admin","admin123");
	}
	
	
	@AfterMethod
	public void tearDonw()
	{
		driver.quit();
	}
	

}
