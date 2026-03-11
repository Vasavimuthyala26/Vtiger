package com.crm.AdvanceSelenium.Organization;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.crm.AdvanceSelenium.GenericLibrary.BaseClass;
import com.crm.AdvanceSelenium.GenericLibrary.FileUtility;
import com.crm.AdvanceSelenium.GenericLibrary.ListenerImplementation;
import com.crm.AdvanceSelenium.GenericLibrary.SeleniumUtility;
import com.objectRepository.HomePage;
import com.objectRepository.OrganizationPage;
@Listeners(ListenerImplementation.class)
public class CreateOrganization extends BaseClass {
	
	
	@Test
	public void createOrganization() throws EncryptedDocumentException, IOException, InterruptedException
	{
		HomePage hp=new HomePage(driver);
		hp.getOrganizationsLink().click();
		OrganizationPage org=new OrganizationPage(driver);
		org.getPlusIcon().click();
		FileUtility f=new FileUtility();
		String expected = "Creating New Organization";
		String Actual = driver.findElement(By.xpath("//span[text()='Creating New Organization']")).getText();
		SoftAssert soft=new SoftAssert();
		soft.assertEquals(Actual, expected);
		String name = f.readStringDataFromExcelFile("OrganizaionCreateData", 1, 1);
		org.getOrgName().sendKeys(name);
		String email = f.readStringDataFromExcelFile("OrganizaionCreateData", 1, 2);
		org.getEmailtxtbx().sendKeys(email);
		WebElement element = org.getIndustryDropdown();
		SeleniumUtility su=new SeleniumUtility();
		su.selectOptionFromDrop(element,"Engineering");
		soft.assertAll();
	}

}
