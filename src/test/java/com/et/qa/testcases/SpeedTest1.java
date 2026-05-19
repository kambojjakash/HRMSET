package com.et.qa.testcases;

import java.awt.AWTException;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.et.qa.base.Base;
import com.et.qa.pages.AdministrationPage;
import com.et.qa.pages.HelpPage;
import com.et.qa.pages.HomePage;
import com.et.qa.pages.LoginPage;
import com.et.qa.pages.SettingsPage;
import com.et.qa.utils.Utilities;

public class SpeedTest1 extends Base {
	
	public WebDriver driver;

	LoginPage login;
	HelpPage helppage;
	SettingsPage setpage;
	AdministrationPage admpage;
	HomePage home;

	public SpeedTest1() {

		super();

	}

	public SpeedTest1(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@BeforeMethod
	public void Setup() {

		driver = initializeBrowserAndOpenApplicationURL(prop.getProperty("browserName"));

	}

	@AfterMethod
	public void Quit_Browser() {

		driver = Quit();
	}

	public void toSettingsPage()
	{
		login = new LoginPage(driver);
	    setpage = login.MoveToSettingsPage();
	    
	    
	}

	public void toHomePage()
	{
		login = new LoginPage(driver);
		home = login.MoveToHomePage();
		
	}

	public void toAdministrationPage()
	{
		login = new LoginPage(driver);
		admpage = login.MoveToAdministrationPage();
	
	}

	public void toReportsPage()
	{
		login = new LoginPage(driver);
		home = login.MoveToHomePage();
		report = login.MoveToReportsPage();
	

	}
	
	
//	@Test(priority=1,dataProvider = "GeneralSettings")
//	public void Login_As_Admin_And_Configure_Genral_Settings(String DateFormat,String CurrencyFormat,String Language) throws InterruptedException, IOException, AWTException {
//		
//        login = new LoginPage(driver);
//        login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
//        setpage = login.MoveToSettingsPage();
//        setpage.OpenSettingsPage();
//        Thread.sleep(4000);
//        setpage.SelectCurrency(CurrencyFormat);
//        Thread.sleep(4000);
//        setpage.IndianSeparator();
//        Thread.sleep(4000);
////        setpage.HideCustomcolumns();
////        Thread.sleep(4000);
//        setpage.SetFutureDays();
//        Thread.sleep(4000);
//        setpage.SetTrackingNumber();
//        Thread.sleep(4000);
//        setpage.DisableProjectname();
//   
//        Thread.sleep(4000);
//        setpage.DisableReimbursable();
//	}
//	@DataProvider(name = "GeneralSettings")
//	public Object[][] supplyTestData0() {
//
//		Object[][] data = Utilities.getTestDataFromExcelOf_SpeedTest1("GeneralSettings");
//		return data;
//	}
//	
//	@Test(dataProvider = "AddAppUsers", priority=2)
//	public void Login_As_Admin_And_Add_AppRoles(String UserMailID, String UserRole, String CC,String UserMailID2,String UserRole2,String CC2,String UserMailID3,String UserRole3,String CC3,String UserMailID4,String UserRole4,String CC4,String UserMailID5,String UserRole5,String CC5,String UserMailID6,String UserRole6,String CC6)
//			throws InterruptedException, IOException {
//
//		login = new LoginPage(driver);
//		login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
//		setpage = login.MoveToSettingsPage();
//		setpage.OpenSettingsPage();
//		setpage.OpenUsersPanel();
//		Thread.sleep(2222);
//		setpage.AddUser(UserMailID, UserRole, CC);
//		setpage.ClearSearch();
//		setpage.AddUser(UserMailID2, UserRole2, CC2);
//		setpage.ClearSearch();
//		setpage.AddUser(UserMailID3, UserRole3, CC3);
//		setpage.ClearSearch();
//		setpage.AddUser(UserMailID4, UserRole4, CC4);
//		setpage.ClearSearch();
//		setpage.AddUser(UserMailID5, UserRole5, CC5);
//		setpage.ClearSearch();
//		setpage.AddUser(UserMailID6, UserRole6, CC6);
//		setpage.ClearSearch();
//	}

	@DataProvider(name = "AddAppUsers")
	public Object[][] supplyTestData1() {

		Object[][] data = Utilities.getTestDataFromExcelOf_SpeedTest1("AddAppUsers");
		return data;
	}
	
	@Test(dataProvider="Expense1")		
	public void Login_As_Admin_And_Create_An_Expense_With_Mandatory_Fields(String ExpenseTitle,String ExpenseType,String StartYear,String StartMonth,String StartDate,String ExpenseDepartment,String ExpenseCC,String ExpenseAmount) throws InterruptedException {
		
        login = new LoginPage(driver);
        login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
        home = login.MoveToHomePage();
        home.Create_An_Expense_Only_With_Mandatory_Fields(ExpenseTitle, ExpenseType, StartYear, StartMonth, StartDate, ExpenseDepartment, ExpenseCC, ExpenseAmount); 
        home.Submit_Expensee(ExpenseTitle);
	}
	@DataProvider(name = "Expense1")
	public Object[][] supplyTestData2() {

		Object[][] data = Utilities.getTestDataFromExcelOf_SpeedTest1("Expense1");
		return data;
	}
	
	
	
	@Test(dataProvider = "Expense2")
	public void Login_As_Admin_And_Create_An_Expense_With_Project_And_Approve_the_Expense(String ExpenseTitle,String ExpenseType,String StartYear,String StartMonth,String StartDate,String ExpenseDepartment,String ExpenseCC,String ExpenseProject, String ExpenseAmount) throws InterruptedException, IOException {
		
		login = new LoginPage(driver);
		login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
		home = login.MoveToHomePage();
		home.Create_An_Expense_With_Project(ExpenseTitle, ExpenseType, StartYear, StartMonth, StartDate, ExpenseDepartment, ExpenseCC, ExpenseProject, ExpenseAmount); 
		home.Submit_Expensee(ExpenseTitle);
		home.Approve_the_Expense(ExpenseTitle);
	}
	
	
	@DataProvider(name = "Expense2")
	public Object[][] supplyTestData22() {
		Object[][] data = Utilities.getTestDataFromExcelOf_SpeedTest1("Expense2");
		return data;
	}
	
	@Test(dataProvider = "Expense3")
	public void Login_As_Admin_And_Create_An_Expense_with_Location_And_Approve_the_Expense(String ExpenseTitle,String ExpenseType,String StartYear,String StartMonth,String StartDate,String ExpenseDepartment,String ExpenseCC,String ExpenseLocation, String ExpenseAmount, String ExpenseCurrency) throws InterruptedException, IOException {
		
		login = new LoginPage(driver);
		login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
		home = login.MoveToHomePage();
		home.Create_An_Expense_with_location_without_project(ExpenseTitle, ExpenseType, StartYear, StartMonth, StartDate, ExpenseDepartment, ExpenseCC, ExpenseLocation, ExpenseAmount, ExpenseCurrency); 
		home.Submit_Expensee(ExpenseTitle);
		home.Approve_the_Expense(ExpenseTitle);
	}
	
	@DataProvider(name = "Expense3")
	public Object[][] supplyTestData33() {
		
		Object[][] data = Utilities.getTestDataFromExcelOf_SpeedTest1("Expense3");
		return data;
		
	}
	
	

	
	
	
	
	@Test(dataProvider = "MultipleExpense1")
	public void Login_As_Admin_And_Create_An_Multiple_Expense_with_Mandatory_Fields(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate,String EndYear,
			String EndMonth, String EndDate, String ExpenseDepartment, String ExpenseCC, String CurrencyFormat) throws InterruptedException {
		
		
		loginAsAdmin();
		toHomePage();
		home.Create_A_Multiple_Expense_With_Mandatory_Fields(ExpenseTitle, StartYear, StartMonth, StartDate, EndYear, EndMonth, EndDate, ExpenseDepartment, ExpenseCC, CurrencyFormat);
		home.Submit_Expense();
		
	}
	
	@DataProvider(name = "MultipleExpense1")
	public Object[][] supplyTestData() {
		
		Object[][] data = Utilities.getTestDataFromExcelOf_SpeedTest1("MultipleExpense1");
		return data;
		
	}
	
	@Test(dataProvider = "MultipleExpense2")
	public void Login_As_Admin_And_Create_An_Multiple_Expense_With_Project(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate,String EndYear,
			String EndMonth, String EndDate, String ExpenseDepartment, String ExpenseCC,String ExpenseProject, String CurrencyFormat) throws InterruptedException {
		
		loginAsAdmin();
		toHomePage();
		home.Create_A_Multiple_Expense_With_Project(ExpenseTitle, ExpenseType, StartYear, StartMonth, StartDate, EndYear, EndMonth, EndDate, ExpenseDepartment, ExpenseCC, ExpenseProject, CurrencyFormat);
		home.Submit_Expense();
	}
	
	@DataProvider(name = "MultipleExpense2")
	public Object[][] supplyTestData3(){
		
		Object[][] data = Utilities.getTestDataFromExcelOf_SpeedTest1("MultipleExpense2");
		return data;
		
	}
	
	
	
	
	@Test(dataProvider = "DefaultExpense1")
	public void Login_As_Admin_And_Create_A_Default_Expense_With_Description(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String ExpenseAmount,
			String ExpenseDescription) throws InterruptedException {
		
		loginAsAdmin();
		toHomePage();
		home.Create_A_Default_Expense_With_Description(ExpenseTitle, ExpenseType, StartYear, StartMonth, StartDate, ExpenseDepartment, ExpenseCC, ExpenseAmount, ExpenseDescription);
		home.Submit_Expense();
		
	}
	
	@DataProvider(name = "DefaultExpense1")
	public Object[][] supplyTestData4(){
		
		Object[][] data = Utilities.getTestDataFromExcelOf_SpeedTest1("DefaultExpense1");
		return data;
		
	}
	
	
	@Test(dataProvider = "ApproveExpense1")
	public void Login_As_Admin_And_Add_Expense_Type_And_Approve_Expense(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String ExpenseAmount) throws InterruptedException, AWTException {
		
		loginAsAdmin();
		toHomePage();
		home.Create_An_Expense_Only_With_Mandatory_Fields(ExpenseTitle, ExpenseType,StartYear,
				StartMonth, StartDate, ExpenseDepartment,ExpenseCC, ExpenseAmount);
		
		home.Submit_Expense();
		
		home.Approve_the_Expense(ExpenseTitle);
	
	
}
	
	@DataProvider(name = "ApproveExpense1")
	public Object[][] supplyTestData5(){
		
		Object[][] data = Utilities.getTestDataFromExcelOf_SpeedTest1("ApproveExpense1");
		return data;
		
	}
	
	
	@Test(dataProvider = "ApproveMultipleExpense1", priority=6)
	public void Login_As_Admin_And_Approve_Multiple_Expenses(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate,String EndYear, String EndMonth, String EndDate,  String ExpenseDepartment, String ExpenseCC, String ExpenseAmount, String StartYear1, String StartMonth1, String StartDate1, String ExpenseCC1, String ExpenseType1, String ExpenseAmount1,
			String StartYear2, String StartMonth2, String StartDate2, String ExpenseCC2, String ExpenseType2, String ExpenseAmount2, String StartYear3, String StartMonth3, String StartDate3, String ExpenseCC3, String ExpenseType3, String ExpenseAmount3) throws InterruptedException, AWTException {
		
		login = new LoginPage(driver);
		login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
		home = login.MoveToHomePage();
		home.Create_A_Multiple_Expense_With_Mandatory_Fields(ExpenseTitle, StartYear,
				StartMonth, StartDate, EndYear, EndMonth, EndDate, ExpenseDepartment,ExpenseCC, ExpenseAmount);
		home.Add_MultipleExpense1(StartYear1, StartMonth1, StartDate1, ExpenseCC1, ExpenseType1, ExpenseAmount1);
		home.AddMoreExpense();
		home.Add_MultipleExpense2(StartYear2, StartMonth2, StartDate2, ExpenseCC2, ExpenseType2, ExpenseAmount2);
		home.AddMoreExpense();
		home.Add_MultipleExpense3(StartYear3, StartMonth3, StartDate3, ExpenseCC3, ExpenseType3, ExpenseAmount3);
		home.Submit_Expense();
		home.Approve_Multiple_Expenses(ExpenseTitle);
	
	}
	
	@DataProvider(name = "ApproveMultipleExpense1")
	
	public Object[][] supplyTestData6(){
		
		Object[][] data = Utilities.getTestDataFromExcelOf_SpeedTest1("ApproveMultipleExpense1");
		return data;
		
	}
		
}

