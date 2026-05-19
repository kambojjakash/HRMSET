package com.et.qa.testcases;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.et.qa.base.Base;
import com.et.qa.pages.HelpPage;
import com.et.qa.pages.LoginPage;
import com.et.qa.pages.SettingsPage;

@Listeners(com.et.qa.listeners.MyListeners.class)
public class HelpPageTest extends Base {
	

	public WebDriver driver;

	LoginPage login;
	HelpPage page;
	SettingsPage setpage;
	public HelpPageTest() {

		super();

	}
	public HelpPageTest(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
		this.page = new HelpPage(driver);

	}

	@BeforeMethod
	public void Setup() {

		driver = initializeBrowserAndOpenApplicationURL(prop.getProperty("browserName"));

	}
	
	@AfterMethod
	public void Quit_Browser() {

		if (driver != null) {
			driver.quit();
			driver = null;
		}

	}

	@Test
	public void Login_As_Admin_And_Activate_The_Product() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.Productactivation();
	}

	@Test
	public void Login_As_Admin_And_Activate_The_Product_With_Wrong_License_Key() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.Productactivation_with_wrong_license_key();	
	}
	
	@Test
	public void Login_As_Admin_And_Validate_The_License() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.Licensevalidation();
		
	}
	

	
	@Test
	public void Login_As_Admin_And_Validate_The_Support_Page() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.Support();
	}
	
	@Test
	public void Login_As_FinanceHead_And_Validate_The_Support_Page() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("FinanceHeadEmail"), prop.getProperty("FinanceHeadPassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.Support();
	}
	
	@Test
	public void Login_As_Finance_And_Validate_The_Support_Page() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("FinanceEmail"), prop.getProperty("FinancePassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.Support();
	}
	
	@Test
	public void Login_As_HRHead_And_Validate_The_Support_Page() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("HRHeadEmail"), prop.getProperty("HRHeadPassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.Support();
	}
	@Test
	public void Login_As_HR_And_Validate_The_Support_Page() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("HREmail"), prop.getProperty("HRPassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.Support();
	}
	
	@Test
	public void Login_As_User_And_Validate_The_Support_Page() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("UserEmail"), prop.getProperty("UserPassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.Support();
	}
	
	@Test
	public void Login_As_Admin_And_Validate_The_PrivacyPolicy_Page() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.PrivacyPolicy();
	}
	
	@Test
	public void Login_As_FinanceHead_And_Validate_The_PrivacyPolicy_Page() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("FinanceHeadEmail"), prop.getProperty("FinanceHeadPassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.PrivacyPolicy();
	}
	
	@Test
	public void Login_As_Finance_And_Validate_The_PrivacyPolicy_Page() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("FinanceEmail"), prop.getProperty("FinancePassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.PrivacyPolicy();
	}
	
	@Test
	public void Login_As_HRHead_And_Validate_The_PrivacyPolicy_Page() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("HRHeadEmail"), prop.getProperty("HRHeadPassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.PrivacyPolicy();
	}
	@Test
	public void Login_As_HR_And_Validate_The_PrivacyPolicy_Page() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("HREmail"), prop.getProperty("HRPassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.PrivacyPolicy();
	}
	
	@Test
	public void Login_As_User_And_Validate_The_PrivacyPolicy_Page() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("UserEmail"), prop.getProperty("UserPassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.PrivacyPolicy();
	}
	
	@Test
	public void Login_As_Admin_And_Validate_The_FAQ_Page() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.FAQ();
	}
	
	@Test
	public void Login_As_FinanceHead_And_Validate_The_FAQ_Page() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("FinanceHeadEmail"), prop.getProperty("FinanceHeadPassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.FAQ();
	}
	
	@Test
	public void Login_As_Finance_And_Validate_The_FAQ_Page() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("FinanceEmail"), prop.getProperty("FinancePassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.FAQ();
	}
	
	@Test
	public void Login_As_HRHead_And_Validate_The_FAQ_Page() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("HREmail"), prop.getProperty("HRPassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.FAQ();
	}
	
	@Test
	public void Login_As_HR_And_Validate_The_FAQ_Page() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("HREmail"), prop.getProperty("HRPassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.FAQ();
	}
	
	@Test
	public void Login_As_User_And_Validate_The_FAQ_Page() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("UserEmail"), prop.getProperty("UserPassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.FAQ();
	}
	
	@Test
	public void Login_As_Admin_And_Validate_The_ReleaseNotes_Page() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.ReleaseNotes();
	}
	
	@Test
	public void Login_As_FinanceHead_And_Validate_The_ReleaseNotes_Page() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("FinanceHeadEmail"), prop.getProperty("FinanceHeadPassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.ReleaseNotes();
	}
	
	@Test
	public void Login_As_Finance_And_Validate_The_ReleaseNotes_Page() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("FinanceEmail"), prop.getProperty("FinancePassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.ReleaseNotes();
	}
	
	@Test
	public void Login_As_HRHead_And_Validate_The_ReleaseNotes_Page() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("HRHeadEmail"), prop.getProperty("HRHeadPassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.ReleaseNotes();
	}
	
	@Test
	public void Login_As_HR_And_Validate_The_ReleaseNotes_Page() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("HREmail"), prop.getProperty("HRPassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.ReleaseNotes();
	}
	
	@Test
	public void Login_As_User_And_Validate_The_ReleaseNotes_Page() throws InterruptedException {

		login = new LoginPage(driver);
		login.Login(prop.getProperty("UserEmail"), prop.getProperty("UserPassword"));
		page = login.MoveToHelpPage();
		page.Openhelppage();
		page.ReleaseNotes();
	}
}
