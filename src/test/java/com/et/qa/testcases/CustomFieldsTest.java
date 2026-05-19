package com.et.qa.testcases;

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

public class CustomFieldsTest extends Base {
	
	
	public WebDriver driver;

	LoginPage login;
	HelpPage helppage;
	SettingsPage setpage;
	AdministrationPage admpage;
	HomePage home;

	public CustomFieldsTest() {

		super();

	}
	
	public CustomFieldsTest(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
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
		admin = login.MoveToAdministrationPage();
	
	}

	public void toReportsPage()
	{
		login = new LoginPage(driver);
		home = login.MoveToHomePage();
		report = login.MoveToReportsPage();

	}


	@BeforeMethod
	public void Setup() {

		driver = initializeBrowserAndOpenApplicationURL(prop.getProperty("browserName"));

	}

	@AfterMethod
	public void Quit_Browser() {

		if (driver != null) {
		 try {
             driver.quit();
         } catch (org.openqa.selenium.WebDriverException e) {
             System.out.println("Teardown warning: " + e.getMessage());
         } finally {
             driver = null;
         }

}

	}

	
	
	
	
	@Test(dataProvider="CFE1")
	public void Login_As_Admin_And_Add_A_SingleLineType_Custom_Column_For_Expense_Module(String ColumnCategory,String FieldName,String ColumnType,String FieldTooltip, String ChoiceOptions) throws InterruptedException, IOException {
		
        login = new LoginPage(driver);
        login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
        page = login.MoveToSettingsPage();
        page.OpenSettingsPage();
        page.AddCustomField_Active_And_Required(ColumnCategory,FieldName,ColumnType,FieldTooltip,ChoiceOptions);
	}
	
	@DataProvider(name = "CFE1")
	public Object[][] supplyTestData4() {

		Object[][] data = Utilities.getTestDataFromExcelOf_CustomFieldsTest("CFE1");
		return data;
	}
	
	
	@Test(dataProvider="ExpenseWithCustomField1")
	public void Login_As_Admin_And_Add_Expense_with_Custom_Field(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String ExpenseAmount, String CurrencyFormat, String CustomField,
			String ExpenseDescription) throws InterruptedException, IOException {
		
		login = new LoginPage(driver);
		login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
		home = login.MoveToHomePage();
		home.Add_Expense_With_Custom_Field_Text(ExpenseTitle,ExpenseType, StartYear, StartMonth, StartDate, ExpenseDepartment, ExpenseCC, ExpenseAmount, CurrencyFormat, CustomField, ExpenseDescription);
		home.Submit_Expense();
	}
	
	@DataProvider(name = "ExpenseWithCustomField1")
	public Object[][] supplyTestData_Expense_With_Custom_Field() {

		Object[][] data = Utilities.getTestDataFromExcelOf_CustomFieldsTest("ExpenseWithCustomField");
		return data;
	}
	
	@Test(dataProvider="CFE2")
	public void Login_As_Admin_And_Add_A_MultipleLineType_Custom_Column_For_Expense_Module(String ColumnCategory,String FieldName,String ColumnType,String FieldTooltip, String ChoiceOptions) throws InterruptedException, IOException {
		
        login = new LoginPage(driver);
        login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
        page = login.MoveToSettingsPage();
        page.OpenSettingsPage();
        page.AddCustomField_Active_And_Required(ColumnCategory,FieldName,ColumnType,FieldTooltip,ChoiceOptions);
        
	}
	
	@DataProvider(name = "CFE2")
	public Object[][] supplyTestData5() {

		Object[][] data = Utilities.getTestDataFromExcelOf_CustomFieldsTest("CFE2");
		return data;
	}
	
	
	@Test(dataProvider="ExpenseWithCustomField2")
	public void Login_As_Admin_and_Add_Expense_with_Custom_Field_Multiline(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String ExpenseAmount, String CurrencyFormat, String CustomField,
			String ExpenseDescription) throws InterruptedException, IOException {
		
		login = new LoginPage(driver);
		login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
		home = login.MoveToHomePage();
		home.Add_Expense_With_Custom_Field_Text(ExpenseTitle,ExpenseType, StartYear, StartMonth, StartDate, ExpenseDepartment, ExpenseCC, ExpenseAmount, CurrencyFormat, CustomField, ExpenseDescription);
		home.Submit_Expense();
	}
	
	@DataProvider(name = "ExpenseWithCustomField2")
	public Object[][] supplyTestData_Expense_With_Custom_Field_Multiline() {

		Object[][] data = Utilities.getTestDataFromExcelOf_CustomFieldsTest("ExpenseWithCustomField2");
		return data;
	}
	
	
	@Test(dataProvider="CFE3")
	public void Login_As_Admin_And_Add_A_NumberType_Custom_Column_For_Expense_Module(String ColumnCategory,String FieldName,String ColumnType,String FieldTooltip, String ChoiceOptions) throws InterruptedException, IOException {
		
        login = new LoginPage(driver);
        login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
        page = login.MoveToSettingsPage();
        page.OpenSettingsPage();
        page.AddCustomField_Active_And_Required(ColumnCategory,FieldName,ColumnType,FieldTooltip,ChoiceOptions);
	}
	
	@DataProvider(name = "CFE3")
	public Object[][] supplyTestData6() {

		Object[][] data = Utilities.getTestDataFromExcelOf_CustomFieldsTest("CFE3");
		return data;
	}
	
	@Test(dataProvider="ExpenseWithCustomField3")
	public void Login_As_Admin_And_Add_And_Verify_Expense_with_Custom_Field_Number(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String ExpenseAmount, String CurrencyFormat, String CustomField,
			String ExpenseDescription) throws InterruptedException, IOException {
		
		login = new LoginPage(driver);
		login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
		home = login.MoveToHomePage();
		home.Add_Expense_With_Custom_Field_Text(ExpenseTitle,ExpenseType, StartYear, StartMonth, StartDate, ExpenseDepartment, ExpenseCC, ExpenseAmount, CurrencyFormat, CustomField, ExpenseDescription);
		home.Submit_Expense();
	}
	
	@DataProvider(name = "ExpenseWithCustomField3")
	public Object[][] supplyTestData_Expense_With_Custom_Field_Number() {

		Object[][] data = Utilities.getTestDataFromExcelOf_CustomFieldsTest("ExpenseWithCustomField3");
		return data;
	}
	
	@Test(dataProvider="CFE4")
	public void Login_As_Admin_And_Add_A_DateType_Custom_Column_For_Expense_Module(String ColumnCategory,String FieldName,String ColumnType,String FieldTooltip, String ChoiceOptions) throws InterruptedException, IOException {
		
        login = new LoginPage(driver);
        login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
        page = login.MoveToSettingsPage();
        page.OpenSettingsPage();
        page.AddCustomField_Active_And_Required(ColumnCategory,FieldName,ColumnType,FieldTooltip,ChoiceOptions);
	}
	
	@DataProvider(name = "CFE4")
	public Object[][] supplyTestData7() {

		Object[][] data = Utilities.getTestDataFromExcelOf_CustomFieldsTest("CFE4");
		return data;
	}
	
	
	@Test(dataProvider="ExpenseWithCustomField4")
	public void Login_As_Admin_And_Add_And_Verify_Expense_with_Custom_Field_Date(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String ExpenseAmount, String CurrencyFormat, String CustomFieldStartYear, String CustomFieldStartMonth, String CustomFieldStartDate,
			String ExpenseDescription) throws InterruptedException, IOException {
		
		login = new LoginPage(driver);
		login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
		home = login.MoveToHomePage();
		home.Add_Expense_with_Custom_Field_Date(ExpenseTitle, ExpenseType, StartYear, StartMonth, StartDate, ExpenseDepartment, ExpenseCC, ExpenseAmount, CurrencyFormat, CustomFieldStartYear, CustomFieldStartMonth, CustomFieldStartDate, ExpenseDescription);
		home.Submit_Expense();
	}
	
	@DataProvider(name = "ExpenseWithCustomField4")
	public Object[][] supplyTestData_Expense_With_Custom_Field_Date() {

		Object[][] data = Utilities.getTestDataFromExcelOf_CustomFieldsTest("ExpenseWithCustomField4");
		return data;
	}
	
	
	@Test(dataProvider="CFE5")
	public void Login_As_Admin_And_Add_A_ChoiceType_Custom_Column_For_Expense_Module(String ColumnCategory,String FieldName,String ColumnType,String FieldTooltip, String ChoiceOptions) throws InterruptedException, IOException {
		
        login = new LoginPage(driver);
        login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
        page = login.MoveToSettingsPage();
        page.OpenSettingsPage();
        page.AddCustomField_Active_And_Required(ColumnCategory,FieldName,ColumnType,FieldTooltip,ChoiceOptions);
	}
	
	@DataProvider(name = "CFE5")
	public Object[][] supplyTestData8() {

		Object[][] data = Utilities.getTestDataFromExcelOf_CustomFieldsTest("CFE5");
		return data;
	}
	
	@Test(dataProvider="ExpenseWithCustomField5")
	public void Login_As_Admin_And_Add_And_Verify_Expense_with_Custom_Field_Choice(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String ExpenseAmount, String CurrencyFormat, String CustomFieldOption,
			String ExpenseDescription) throws InterruptedException, IOException {
		
		login = new LoginPage(driver);
		login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
		home = login.MoveToHomePage();
		home.Add_Expense_with_Custom_Field_Choice(ExpenseTitle,ExpenseType, StartYear, StartMonth, StartDate, ExpenseDepartment, ExpenseCC, ExpenseAmount, CurrencyFormat, CustomFieldOption, ExpenseDescription);
		home.Submit_Expense();
	}
	
	@DataProvider(name = "ExpenseWithCustomField5")
	public Object[][] supplyTestData_Expense_With_Custom_Field_Choice() {

		Object[][] data = Utilities.getTestDataFromExcelOf_CustomFieldsTest("ExpenseWithCustomField5");
		return data;
	}
	
	@Test(dataProvider="CFE6")
	public void Login_As_Admin_And_Add_A_DropdownType_Custom_Column_For_Expense_Module(String ColumnCategory,String FieldName,String ColumnType,String FieldTooltip, String ChoiceOptions) throws InterruptedException, IOException {
		
        login = new LoginPage(driver);
        login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
        page = login.MoveToSettingsPage();
        page.OpenSettingsPage();
        page.AddCustomField_Active_And_Required(ColumnCategory,FieldName,ColumnType,FieldTooltip,ChoiceOptions);
	}
	
	@DataProvider(name = "CFE6")
	public Object[][] supplyTestData9() {

		Object[][] data = Utilities.getTestDataFromExcelOf_CustomFieldsTest("CFE6");
		return data;
	}
	
	
	@Test(dataProvider="ExpenseWithCustomField6")
	public void Login_As_Admin_And_Add_And_Verify_Expense_with_Custom_Field_Dropdown(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String ExpenseAmount, String CurrencyFormat, String CustomFieldOption,
			String ExpenseDescription) throws InterruptedException, IOException {
		
		login = new LoginPage(driver);
		login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
		home = login.MoveToHomePage();
		home.Add_Expense_with_Custom_Field_Dropdown(ExpenseTitle,ExpenseType, StartYear, StartMonth, StartDate, ExpenseDepartment, ExpenseCC, ExpenseAmount, CurrencyFormat, CustomFieldOption, ExpenseDescription);
		home.Submit_Expense();
	}
	
	@DataProvider(name = "ExpenseWithCustomField6")
	public Object[][] supplyTestData_Expense_With_Custom_Field_Dropdown() {

		Object[][] data = Utilities.getTestDataFromExcelOf_CustomFieldsTest("ExpenseWithCustomField6");
		return data;
	}
	
	@Test(dataProvider="CFE7")
	public void Login_As_Admin_And_Add_A_UserType_Custom_Column_For_Expense_Module(String ColumnCategory,String FieldName,String ColumnType,String FieldTooltip, String ChoiceOptions) throws InterruptedException, IOException {
		
        login = new LoginPage(driver);
        login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
        page = login.MoveToSettingsPage();
        page.OpenSettingsPage();
        page.AddCustomField_Active_And_Required(ColumnCategory,FieldName,ColumnType,FieldTooltip,ChoiceOptions);
	}
	
	@DataProvider(name = "CFE7")
	public Object[][] supplyTestData10() {

		Object[][] data = Utilities.getTestDataFromExcelOf_CustomFieldsTest("CFE7");
		return data;
	}
	
	@Test(dataProvider="ExpenseWithCustomField7")
	public void Login_As_Admin_And_Add_And_Verify_Expense_with_Custom_Field_User(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String ExpenseAmount, String CurrencyFormat, String CustomFieldUser,
			String ExpenseDescription) throws InterruptedException, IOException {
		
		login = new LoginPage(driver);
		login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
		home = login.MoveToHomePage();
		home.Add_Expense_with_Custom_Field_User(ExpenseTitle,ExpenseType, StartYear, StartMonth, StartDate, ExpenseDepartment, ExpenseCC, ExpenseAmount, CurrencyFormat, CustomFieldUser, ExpenseDescription);
		home.Submit_Expense();
	}
	
	@DataProvider(name = "ExpenseWithCustomField7")
	public Object[][] supplyTestData_Expense_With_Custom_Field_User() {

		Object[][] data = Utilities.getTestDataFromExcelOf_CustomFieldsTest("ExpenseWithCustomField7");
		return data;
	}
	
	@Test(dataProvider="CFU1")
	public void Login_As_Admin_And_Add_A_SingleLineType_Custom_Column_For_User_Module(String ColumnCategory,String FieldName,String ColumnType,String FieldTooltip, String ChoiceOptions) throws InterruptedException, IOException {
		
        login = new LoginPage(driver);
        login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
        page = login.MoveToSettingsPage();
        page.OpenSettingsPage();
        page.AddCustomField_Active_And_Required(ColumnCategory,FieldName,ColumnType,FieldTooltip,ChoiceOptions);
	}
	
	@DataProvider(name = "CFU1")
	public Object[][] supplyTestData11() {

		Object[][] data = Utilities.getTestDataFromExcelOf_CustomFieldsTest("CFU1");
		return data;
	}
	
	@Test(dataProvider="CFU2")
	public void Login_As_Admin_And_Add_A_MultipleLineType_Custom_Column_For_User_Module(String ColumnCategory,String FieldName,String ColumnType,String FieldTooltip, String ChoiceOptions) throws InterruptedException, IOException {
		
        login = new LoginPage(driver);
        login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
        page = login.MoveToSettingsPage();
        page.OpenSettingsPage();
        page.AddCustomField_Active_And_Required(ColumnCategory,FieldName,ColumnType,FieldTooltip,ChoiceOptions);
	}
	
	@DataProvider(name = "CFU2")
	public Object[][] supplyTestData12() {

		Object[][] data = Utilities.getTestDataFromExcelOf_CustomFieldsTest("CFU2");
		return data;
	}
	
	@Test(dataProvider="CFU3")
	public void Login_As_Admin_And_Add_A_NumberType_Custom_Column_For_User_Module(String ColumnCategory,String FieldName,String ColumnType,String FieldTooltip, String ChoiceOptions) throws InterruptedException, IOException {
		
        login = new LoginPage(driver);
        login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
        page = login.MoveToSettingsPage();
        page.OpenSettingsPage();
        page.AddCustomField_Active_And_Required(ColumnCategory,FieldName,ColumnType,FieldTooltip,ChoiceOptions);
	}
	
	@DataProvider(name = "CFU3")
	public Object[][] supplyTestData13() {

		Object[][] data = Utilities.getTestDataFromExcelOf_CustomFieldsTest("CFU3");
		return data;
	}
	
	@Test(dataProvider="CFU4")
	public void Login_As_Admin_And_Add_A_DateType_Custom_Column_For_User_Module(String ColumnCategory,String FieldName,String ColumnType,String FieldTooltip, String ChoiceOptions) throws InterruptedException, IOException {
		
        login = new LoginPage(driver);
        login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
        page = login.MoveToSettingsPage();
        page.OpenSettingsPage();
        page.AddCustomField_Active_And_Required(ColumnCategory,FieldName,ColumnType,FieldTooltip,ChoiceOptions);
	}
	
	@DataProvider(name = "CFU4")
	public Object[][] supplyTestData14() {

		Object[][] data = Utilities.getTestDataFromExcelOf_CustomFieldsTest("CFU4");
		return data;
	}
	
	@Test(dataProvider="CFU5")
	public void Login_As_Admin_And_Add_A_ChoiceType_Custom_Column_For_User_Module(String ColumnCategory,String FieldName,String ColumnType,String FieldTooltip, String ChoiceOptions) throws InterruptedException, IOException {
		
        login = new LoginPage(driver);
        login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
        page = login.MoveToSettingsPage();
        page.OpenSettingsPage();
        page.AddCustomField_Active_And_Required(ColumnCategory,FieldName,ColumnType,FieldTooltip,ChoiceOptions);
	}
	
	@DataProvider(name = "CFU5")
	public Object[][] supplyTestData15() {

		Object[][] data = Utilities.getTestDataFromExcelOf_CustomFieldsTest("CFU5");
		return data;
	}
	
	@Test(dataProvider="CFU6")
	public void Login_As_Admin_And_Add_A_DropdownType_Custom_Column_For_User_Module(String ColumnCategory,String FieldName,String ColumnType,String FieldTooltip, String ChoiceOptions) throws InterruptedException, IOException {
		
        login = new LoginPage(driver);
        login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
        page = login.MoveToSettingsPage();
        page.OpenSettingsPage();
        page.AddCustomField_Active_And_Required(ColumnCategory,FieldName,ColumnType,FieldTooltip,ChoiceOptions);
	}
	
	@DataProvider(name = "CFU6")
	public Object[][] supplyTestData16() {

		Object[][] data = Utilities.getTestDataFromExcelOf_CustomFieldsTest("CFU6");
		return data;
	}
	
	@Test(dataProvider="CFU7")
	public void Login_As_Admin_And_Add_A_UserType_Custom_Column_For_User_Module(String ColumnCategory,String FieldName,String ColumnType,String FieldTooltip, String ChoiceOptions) throws InterruptedException, IOException {
		
        login = new LoginPage(driver);
        login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
        page = login.MoveToSettingsPage();
        page.OpenSettingsPage();
        page.AddCustomField_Active_And_Required(ColumnCategory,FieldName,ColumnType,FieldTooltip,ChoiceOptions);
	}
	
	@DataProvider(name = "CFU7")
	public Object[][] supplyTestData17() {

		Object[][] data = Utilities.getTestDataFromExcelOf_CustomFieldsTest("CFU7");
		return data;
	}
	
	@Test(dataProvider="EditCF1")
	public void Login_As_Admin_And_Add_And_Edit_A_Custom_Column(String ColumnCategory,String FieldName,String ColumnType,String FieldTooltip, String ChoiceOptions, String EditColumnCategory, String EditFieldName, String EditFieldTooltip, String EditChoiceOptions) throws InterruptedException, IOException {
		
        login = new LoginPage(driver);
        login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
        page = login.MoveToSettingsPage();
        page.OpenSettingsPage();
        page.AddCustomField_Active_And_Required(ColumnCategory,FieldName,ColumnType,FieldTooltip,ChoiceOptions);
        Thread.sleep(1789);
        page.ClearSearch();
        Thread.sleep(1789);
        page.Edit_Custom_Column(FieldName,EditColumnCategory, EditFieldName, EditFieldTooltip, EditChoiceOptions);
	}
	
	@DataProvider(name = "EditCF1")
	public Object[][] supplyTestData18() {

		Object[][] data = Utilities.getTestDataFromExcelOf_CustomFieldsTest("EditCF1");
		return data;
	}
	
	@Test(dataProvider="DeleteCF1")
	public void Login_As_Admin_And_Delete_A_Custom_Column(String DeleteFieldName) throws InterruptedException, IOException {
		
        login = new LoginPage(driver);
        login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
        page = login.MoveToSettingsPage();
        page.OpenSettingsPage();
        page.Delete_Custom_Column(DeleteFieldName);
	}
	
	@DataProvider(name = "DeleteCF1")
	public Object[][] supplyTestData19() {

		Object[][] data = Utilities.getTestDataFromExcelOf_CustomFieldsTest("DeleteCF1");
		return data;
	}
	

}
