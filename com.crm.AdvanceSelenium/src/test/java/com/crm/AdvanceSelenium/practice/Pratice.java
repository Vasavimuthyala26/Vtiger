package com.crm.AdvanceSelenium.practice;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.crm.AdvanceSelenium.GenericLibrary.BaseClass;
import com.objectRepository.HomePage;
import com.objectRepository.OrganizationPage;

public class Pratice extends BaseClass {
	
	@Test
	public void create()
	{
		HomePage hp=new HomePage(driver);
		hp.getOrganizationsLink().click();
		//driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		OrganizationPage o=new OrganizationPage(driver);
		o.getPlusIcon().click();
		//OrganizationPage o=new OrganizationPage(driver);
		//o.getPlusIcon().click();
		
	}

}
