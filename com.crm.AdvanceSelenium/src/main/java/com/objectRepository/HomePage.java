package com.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement profileelement;
	
	@FindBy(linkText="Sign Out")
	private WebElement signoutlink;
	
	@FindBy(linkText="Calendar")
	private WebElement calenderLink;
	
	@FindBy(linkText="Leads")
	private WebElement leadsLink;
	
	@FindBy(linkText="Organizations")
	private WebElement organizationsLink;
	
	@FindBy(linkText="Contacts")
	private WebElement contactsLink;
	
	@FindBy(linkText="Opportunities")
	private WebElement opportunitiesLink;
	
	@FindBy(linkText="Products")
	private WebElement productsLink;
	
	@FindBy(linkText="Documents")
	private WebElement documentsLink;
	
	@FindBy(linkText="Email")
	private WebElement emailLink;
	
	@FindBy(linkText="Trouble Tickets")
	private WebElement troubleTicketsLink;
	
	@FindBy(linkText="Dashboard")
	private WebElement dashboardLink;
	
	@FindBy(linkText="More")
	private WebElement moreLink;
	
	
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}

	public WebElement getProfileelement() {
		return profileelement;
	}

	public WebElement getSignoutlink() {
		return signoutlink;
	}

	public WebElement getCalenderLink() {
		return calenderLink;
	}

	public WebElement getLeadsLink() {
		return leadsLink;
	}

	public WebElement getOrganizationsLink() {
		return organizationsLink;
	}

	public WebElement getContactsLink() {
		return contactsLink;
	}

	public WebElement getOpportunitiesLink() {
		return opportunitiesLink;
	}

	public WebElement getProductsLink() {
		return productsLink;
	}

	public WebElement getDocumentsLink() {
		return documentsLink;
	}

	public WebElement getEmailLink() {
		return emailLink;
	}

	public WebElement getTroubleTicketsLink() {
		return troubleTicketsLink;
	}

	public WebElement getDashboardLink() {
		return dashboardLink;
	}

	public WebElement getMoreLink() {
		return moreLink;
	}
	
	
	

}
