package com.crm.AdvanceSelenium.GenericLibrary;

import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.objectRepository.HomePage;
import com.objectRepository.LoginPage;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BaseClass {
	
	public static WebDriver driver;
	FileUtility f=new FileUtility();
	SeleniumUtility s=new SeleniumUtility();
	
	//precondition
	@BeforeSuite
	public void connectToDataBase()
	{
		Reporter.log("connected to data base successfully",true);
	}
	
	@BeforeTest
	public void lanuchBrowser() throws IOException
	{
		driver=new ChromeDriver();
		s.maximizeBrowser(driver);
		s.implicitWait(driver);
		String url = f.readDataFromPropeetyFile("url");
		s.navigateToApplication(driver, url);
		
		Reporter.log("browser lanuched successfully", true);
	}
	
	@BeforeMethod
	public void logIntoVtiger() throws IOException
	{
		LoginPage lp=new LoginPage(driver);
		String us = f.readDataFromPropeetyFile("username");
		lp.getUstbx().sendKeys(us);
		String pw = f.readDataFromPropeetyFile("password");
		lp.getPwtbx().sendKeys(pw);
		lp.getLgbtn().click();
		Reporter.log("successfully log in to the vtiger application", true);
	}
	
	//postcondition
	@AfterMethod
	public void logoutFromVtiger()
	{
		HomePage hp=new HomePage(driver);
		WebElement element = hp.getProfileelement();
		s.mouseHover(driver, element);
		hp.getSignoutlink().click();
		Reporter.log("successfully logout from the vtiger application", true);
	}
	
	@AfterTest
	public void closeBrowser()
	{
		s.closeBrowser(driver);
		Reporter.log("closed browser successfully", true);
	}
	
	@AfterSuite
	public void disconnectDataBase()
	{
		Reporter.log("successfully disconnected the data base", true);
	}
	
	

}
