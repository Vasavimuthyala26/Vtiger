package com.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationPage {
	
	@FindBy(xpath = "//img[@title='Create Organization...']")
	private WebElement plusIcon;
	
	@FindBy(name="accountname")
	private WebElement orgName;
	
	@FindBy(id="email1")
	private WebElement emailtxtbx;
	
	@FindBy(name="industry")
	private WebElement industryDropdown;
	
	@FindBy(name="bill_street")
	private WebElement billstreetAddress;
	
	@FindBy(name="ship_street")
	private WebElement shipstreetAddress;
	
	@FindBy(id="bill_city")
	private WebElement billcity;
	
	@FindBy(id="ship_city")
	private WebElement shippingcity;
	
	@FindBy(id="bill_state")
	private WebElement billingstate;
	
	@FindBy(id="ship_state")
	private WebElement shippingstate;
	
	@FindBy(id="bill_country")
	private WebElement billingcountry;
	
	@FindBy(id="ship_country")
	private WebElement shippingcountry;
	
	@FindBy(name="description")
	private WebElement description;
	
	@FindBy(className="crmbutton small save")
	private WebElement savebtn;
	
	@FindBy(className="crmbutton small cancel")
	private WebElement cancelbtn;
	
	
	public OrganizationPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}

	
	


	public WebElement getPlusIcon() {
		return plusIcon;
	}





	public WebElement getOrgName() {
		return orgName;
	}

	public WebElement getEmailtxtbx() {
		return emailtxtbx;
	}

	public WebElement getIndustryDropdown() {
		return industryDropdown;
	}

	public WebElement getBillstreetAddress() {
		return billstreetAddress;
	}

	public WebElement getShipstreetAddress() {
		return shipstreetAddress;
	}

	public WebElement getBillcity() {
		return billcity;
	}

	public WebElement getShippingcity() {
		return shippingcity;
	}

	public WebElement getBillingstate() {
		return billingstate;
	}

	public WebElement getShippingstate() {
		return shippingstate;
	}

	public WebElement getBillingcountry() {
		return billingcountry;
	}

	public WebElement getShippingcountry() {
		return shippingcountry;
	}

	public WebElement getDescription() {
		return description;
	}

	public WebElement getSavebtn() {
		return savebtn;
	}

	public WebElement getCancelbtn() {
		return cancelbtn;
	}
	
	
	

}
