package com.et.qa.testcases;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.et.qa.base.Base;
import com.et.qa.pages.HelpPage;
import com.et.qa.pages.LoginPage;
import com.et.qa.pages.SettingsPage;
import com.et.qa.utils.Utilities;

//@Listeners(com.et.qa.listeners.MyListeners.class)
public class SettingsPageTest extends Base {

		

		public WebDriver driver;

		LoginPage login;
		HelpPage helppage;
		SettingsPage page;
		public SettingsPageTest() {

			super();

		}
		public SettingsPageTest(WebDriver driver) {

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
		
		@Test		
		public void Login_As_Admin_And_ChangeTo_DarkTheme() throws InterruptedException {
			
            login = new LoginPage(driver);
            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
            page = login.MoveToSettingsPage();
            page.OpenSettingsPage();
            page.DarkTheme();
		}
		
		@Test
		public void Login_As_Admin_And_ChangeTo_LightTheme() throws InterruptedException {
			
            login = new LoginPage(driver);
            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
            page = login.MoveToSettingsPage();
            page.OpenSettingsPage();
            page.LightTheme();
		}
		
		@Test
		public void Login_As_Admin_And_ChangeTo_SiteTheme() throws InterruptedException {
				
	            login = new LoginPage(driver);
	            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
	            page = login.MoveToSettingsPage();
	            page.OpenSettingsPage();
	            page.LightTheme();
			}
		
//		@Test(dataProvider = "dateformat1")
//		public void Login_As_Admin_And_Change_DateFormat(String DateFormat) throws InterruptedException {
//				
//	            login = new LoginPage(driver);
//	            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
//	            page = login.MoveToSettingsPage();
//	            page.OpenSettingsPage();
//	            page.SelectDateFormat(DateFormat);
//			}
		
		@DataProvider(name = "dateformat1")
		public Object[][] supplyTestData1() {

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("dateformat1");
			return data;
		}
		
		@Test(dataProvider = "CurrencyFormat1")
		public void Login_As_Admin_And_Change_Currency(String CurrencyFormat) throws InterruptedException {
				
	            login = new LoginPage(driver);
	            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
	            page = login.MoveToSettingsPage();
	            page.OpenSettingsPage();
	            page.SelectCurrency(CurrencyFormat);
			}
		
		@DataProvider(name = "CurrencyFormat1")
		public Object[][] supplyTestData2() {

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("CurrencyFormat1");
			return data;
		}
		
		@Test
		public void Login_As_Admin_And_ChangeTo_NoSeperator() throws InterruptedException {
				
	            login = new LoginPage(driver);
	            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
	            page = login.MoveToSettingsPage();
	            page.OpenSettingsPage();
	            Thread.sleep(1000);
	            page.NoSeparator();
			
		}
		@Test
		public void Login_As_Admin_And_ChangeTo_InternationalSeperator() throws InterruptedException {
			
            login = new LoginPage(driver);
            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
            page = login.MoveToSettingsPage();
            page.OpenSettingsPage();
            page.InternationalSeparator();
		}
		
		@Test
		public void Login_As_Admin_And_ChangeTo_IndianSeperator() throws InterruptedException {
			
            login = new LoginPage(driver);
            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
            page = login.MoveToSettingsPage();
            page.OpenSettingsPage();
            page.IndianSeparator();
		}
		
		
		
		
		
		@Test
		public void Login_As_Admin_And_Display_Customcolumns() throws InterruptedException {
			
            login = new LoginPage(driver);
            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
            page = login.MoveToSettingsPage();
            page.OpenSettingsPage();
            page.DisplayCustomcolumns();
		}
		
		@Test
		public void Login_As_Admin_And_Hide_Customcolumns() throws InterruptedException {
			
            login = new LoginPage(driver);
            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
            page = login.MoveToSettingsPage();
            page.OpenSettingsPage();
            page.HideCustomcolumns();
		}
		
//		@Test
//		public void Login_As_Admin_And_EnableAI() throws InterruptedException {
//			
//            login = new LoginPage(driver);
//            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
//            page = login.MoveToSettingsPage();
//            page.OpenSettingsPage();
//            page.EnableAI();
//		}
//		
//		@Test
//		public void Login_As_Admin_And_DisableAI() throws InterruptedException {
//			
//            login = new LoginPage(driver);
//            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
//            page = login.MoveToSettingsPage();
//            page.OpenSettingsPage();
//            page.DisableAI();
//		}
		
		@Test
		public void Login_As_Admin_And_SetFutureDays() throws InterruptedException {
			
            login = new LoginPage(driver);
            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
            page = login.MoveToSettingsPage();
            page.OpenSettingsPage();
            page.SetFutureDays();
		}
		
		@Test
		public void Login_As_Admin_And_EnableProjectName() throws InterruptedException {
			
            login = new LoginPage(driver);
            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
            page = login.MoveToSettingsPage();
            page.OpenSettingsPage();
            Thread.sleep(4444);
            page.EnableProjectname();
		}
		
		@Test
		public void Login_As_Admin_And_DisableProjectName() throws InterruptedException {
			
            login = new LoginPage(driver);
            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
            page = login.MoveToSettingsPage();
            page.OpenSettingsPage();
            page.DisableProjectname();
		}
		
		@Test
		public void Login_As_Admin_And_Change_TrackingNumber() throws InterruptedException {
			
            login = new LoginPage(driver);
            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
            page = login.MoveToSettingsPage();
            page.OpenSettingsPage();
            page.SetTrackingNumber();
		}
		
//		@Test
//		public void Login_As_Admin_And_Hide_Sharepoint_Components() throws InterruptedException {
//			
//            login = new LoginPage(driver);
//            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
//            page = login.MoveToSettingsPage();
//            page.OpenSettingsPage();
//            page.HideSharepointComponents();
//		}
		
		@Test
		public void Login_As_Admin_And_Show_Sharepoint_Components() throws InterruptedException {
			
            login = new LoginPage(driver);
            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
            page = login.MoveToSettingsPage();
            page.OpenSettingsPage();
            page.ShowSharepointComponents();
		}
		
//		@Test
//		public void Login_As_Admin_And_Upload_New_Logo() throws InterruptedException, IOException {
//			
//            login = new LoginPage(driver);
//            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
//            page = login.MoveToSettingsPage();
//            page.OpenSettingsPage();
//            page.Uploadlogo();
//		}
//		
//		@Test
//		public void Login_As_Admin_And_Upload_New_Logo_And_ResetLogo_And_UploadNewLogo() throws InterruptedException, IOException {
//			
//            login = new LoginPage(driver);
//            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
//            page = login.MoveToSettingsPage();
//            page.OpenSettingsPage();
//            page.Uploadlogo();
//            page.Resetlogo_and_UploadLogo();
//		}
		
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

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("CFE1");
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

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("CFE2");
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

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("CFE3");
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

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("CFE4");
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

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("CFE5");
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

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("CFE6");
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

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("CFE7");
			return data;
		}
		
	
		
		@DataProvider(name = "CFU1")
		public Object[][] supplyTestData11() {

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("CFU1");
			return data;
		}
		
	
		
		@DataProvider(name = "CFU6")
		public Object[][] supplyTestData16() {

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("CFU6");
			return data;
		}
		
		@Test(dataProvider="CFU7")
		public void Login_As_Admin_And_Add_A_UserType_Custom_Column_For_Expnse_Module(String ColumnCategory,String FieldName,String ColumnType,String FieldTooltip, String ChoiceOptions) throws InterruptedException, IOException {
			
            login = new LoginPage(driver);
            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
            page = login.MoveToSettingsPage();
            page.OpenSettingsPage();
            page.AddCustomField_Active_And_Required(ColumnCategory,FieldName,ColumnType,FieldTooltip,ChoiceOptions);
		}
		
		@DataProvider(name = "CFU7")
		public Object[][] supplyTestData17() {

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("CFU7");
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

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("EditCF1");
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

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("DeleteCF1");
			return data;
		}
//		This test case is running twice 
//		@Test(dataProvider="CC1")
//		public void Login_As_Admin_And_Add_A_Cost_Center(String CCName, String CCCode, String CCDescription)  throws InterruptedException{
//			
//            login = new LoginPage(driver);
//            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
//            page = login.MoveToSettingsPage();
//            page.OpenSettingsPage();
//            page.AddCostCenter(CCName, CCCode, CCDescription);
//		}
//		
//		@DataProvider(name = "CC1")
//		public Object[][] supplyTestData20() {
//
//			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("CC1");
//			return data;
//		}
		
		@Test(dataProvider="EditCC1")
		public void Login_As_Admin_And_Add_And_Edit_A_Cost_Center(String CCName, String CCCode,String CCDescription, String EditCCName, String EditCCCode, String EditCCDescription)  throws InterruptedException{
			
            login = new LoginPage(driver);
            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
            page = login.MoveToSettingsPage();
            page.OpenSettingsPage();
            page.openCostCenter();
            page.AddCostCenter(CCName, CCCode, CCDescription);
            page.ClearSearch();
            page.EditCostCenter(CCName, EditCCName, EditCCCode, EditCCDescription);
		}
		
		@DataProvider(name = "EditCC1")
		public Object[][] supplyTestData21() {

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("EditCC1");
			return data;
		}
		
		@Test(dataProvider="DeleteCC1",dependsOnMethods="Login_As_Admin_And_Add_And_Edit_A_Cost_Center")
		public void Login_As_Admin_And_Delete_A_Cost_Center(String EditCCName)  throws InterruptedException{
			
            login = new LoginPage(driver);
            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
            page = login.MoveToSettingsPage();
            page.OpenSettingsPage();
            page.DeleteCostCenter(EditCCName);
		}
		
		@DataProvider(name = "DeleteCC1")
		public Object[][] supplyTestData22() {

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("DeleteCC1");
			return data;
		}
		

		
//		@Test(dataProvider="DeleteDepartment1", groups="Department")
//		public void Login_As_Admin_And_Delete_Department(String Department)  throws InterruptedException{
//			
//            login = new LoginPage(driver);
//            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
//            page = login.MoveToSettingsPage();
//            page.OpenSettingsPage();
//            page.Delete_Department(Department);
//		}
		
		@DataProvider(name = "DeleteDepartment1")
		public Object[][] supplyTestData25() {

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("DeleteDepartment1");
			return data;
		}
		
//		@Test(groups="Department")
//		public void Login_As_Admin_And_Add_Bulk_Department()  throws InterruptedException, IOException{
//			
//            login = new LoginPage(driver);
//            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
//            page = login.MoveToSettingsPage();
//            page.OpenSettingsPage();
//            page.Add_Bulk_Department();
//		}
		
		
//		@Test(dataProvider="AddJobTitle1", groups="Jobtitle")
//		public void Login_As_Admin_And_Add_JobTitle(String Jobtitle)  throws InterruptedException{
//			
//            login = new LoginPage(driver);
//            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
//            page = login.MoveToSettingsPage();
//            page.OpenSettingsPage();
//            page.Add_JobTitle(Jobtitle);
//		}
		
		@DataProvider(name = "AddJobTitle1")
		public Object[][] supplyTestData26() {

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("AddJobTitle1");
			return data;
		}
		
//		@Test(dataProvider="EditJobTitle1", groups="Jobtitle")
//		public void Login_As_Admin_And_Add_And_Edit_JobTitle(String Jobtitle, String EditJobtitle)  throws InterruptedException{
//			
//            login = new LoginPage(driver);
//            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
//            page = login.MoveToSettingsPage();
//            page.OpenSettingsPage();
//            page.Add_JobTitle(EditJobtitle);
//            Thread.sleep(2222);
//            page.ClearSearch();
//            page.Edit_JobTitle(Jobtitle, EditJobtitle);
//		}
//		
//		@DataProvider(name = "EditJobTitle1")
//		public Object[][] supplyTestData27() {
//
//			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("EditJobTitle1");
//			return data;
//		}
//		
//		@Test(dataProvider="DeleteJobTitle1", groups="Jobtitle", dependsOnMethods="Login_As_Admin_And_Add_And_Edit_JobTitle")
//		public void Login_As_Admin_And_Delete_JobTitle(String Jobtitle)  throws InterruptedException{
//			
//            login = new LoginPage(driver);
//            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
//            page = login.MoveToSettingsPage();
//            page.OpenSettingsPage();
//            page.Delete_Jobtitle(Jobtitle);
//		}
		
		@DataProvider(name = "DeleteJobTitle1")
		public Object[][] supplyTestData28() {

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("DeleteJobTitle1");
			return data;
		}
		
//		@Test(groups="Jobtitle")
//		public void Login_As_Admin_And_Add_Bulk_JobTitle()  throws InterruptedException, IOException{
//			
//            login = new LoginPage(driver);
//            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
//            page = login.MoveToSettingsPage();
//            page.OpenSettingsPage();
//            page.Add_Bulk_JobTitle();
//		}
		
//		@Test(groups="Jobtitle")
//		public void Login_As_Admin_And_SyncM365_JobTitle()  throws InterruptedException, IOException{
//			
//            login = new LoginPage(driver);
//            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
//            page = login.MoveToSettingsPage();
//            page.OpenSettingsPage();
//            page.Sync_JobTitle();
//		}
		
//		@Test(dataProvider="AddLocation1", groups="Location")
//		public void Login_As_Admin_And_Add_Location(String Location)  throws InterruptedException{
//			
//            login = new LoginPage(driver);
//            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
//            page = login.MoveToSettingsPage();
//            page.OpenSettingsPage();
//            page.Add_Location(Location);
//		}
		
		@DataProvider(name = "AddLocation1")
		public Object[][] supplyTestData29() {

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("AddLocation1");
			return data;
		}
		
		@Test(dataProvider="EditLocation1", groups="Location")
		public void Login_As_Admin_And_Add_And_Edit_Location(String Location, String EditLocation)  throws InterruptedException{
			
            login = new LoginPage(driver);
            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
            page = login.MoveToSettingsPage();
            page.OpenSettingsPage();
            page.Add_Location(EditLocation);
            Thread.sleep(2222);
            page.ClearSearch();
            page.Edit_Location(Location, EditLocation);
		}
		
		@DataProvider(name = "EditLocation1")
		public Object[][] supplyTestData30() {

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("EditLocation1");
			return data;
		}
		
//		@Test(dataProvider="DeleteLocation1", groups="Location", dependsOnMethods="Login_As_Admin_And_Add_And_Edit_Location")
//		public void Login_As_Admin_And_Delete_Location(String Location)  throws InterruptedException{
//			
//            login = new LoginPage(driver);
//            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
//            page = login.MoveToSettingsPage();
//            page.OpenSettingsPage();
//            page.Delete_Location(Location);
//		}
		
		@DataProvider(name = "DeleteLocation1")
		public Object[][] supplyTestData31() {

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("DeleteLocation1");
			return data;
		}
		
//		@Test(groups="Location")
//		public void Login_As_Admin_And_Add_Bulk_Location()  throws InterruptedException, IOException{
//			
//            login = new LoginPage(driver);
//            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
//            page = login.MoveToSettingsPage();
//            page.OpenSettingsPage();
//            page.Add_Bulk_Location();
//		}
		
//		@Test(groups="Location")
//		public void Login_As_Admin_And_SyncM365_Location()  throws InterruptedException, IOException{
//			
//            login = new LoginPage(driver);
//            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
//            page = login.MoveToSettingsPage();
//            page.OpenSettingsPage();
//            page.Sync_Location();
//		}
		
		@Test(dataProvider="AddAdmin1")
		public void Login_As_Admin_And_Add_AdminRole(String UserMailID, String UserRole, String CC)  throws InterruptedException, IOException{
			
            login = new LoginPage(driver);
            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
            page = login.MoveToSettingsPage();
            page.OpenSettingsPage();
            page.AddUser(UserMailID, UserRole, CC);
		}
		@DataProvider(name = "AddAdmin1")
		public Object[][] supplyTestData32() {

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("AddAdmin1");
			return data;
		}
		
		@Test(dataProvider="AddFinance1")
		public void Login_As_Admin_And_Add_FinanceRole(String UserMailID, String UserRole, String CC)  throws InterruptedException, IOException{
			
            login = new LoginPage(driver);
            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
            page = login.MoveToSettingsPage();
            page.OpenSettingsPage();
            page.AddUser(UserMailID, UserRole, CC);
		}
		@DataProvider(name = "AddFinance1")
		public Object[][] supplyTestData33() {

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("AddFinance1");
			return data;
		}
		
		@Test(dataProvider="AddFinanceHead1")
		public void Login_As_Admin_And_Add_FinanceHeadRole(String UserMailID, String UserRole, String CC)  throws InterruptedException, IOException{
			
            login = new LoginPage(driver);
            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
            page = login.MoveToSettingsPage();
            page.OpenSettingsPage();
            page.AddUser(UserMailID, UserRole, CC);
		}
		@DataProvider(name = "AddFinanceHead1")
		public Object[][] supplyTestData34() {

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("AddFinanceHead1");
			return data;
		}
		
		@Test(dataProvider="AddHR1")
		public void Login_As_Admin_And_Add_HRRole(String UserMailID, String UserRole, String CC)  throws InterruptedException, IOException{
			
            login = new LoginPage(driver);
            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
            page = login.MoveToSettingsPage();
            page.OpenSettingsPage();
            page.AddUser(UserMailID, UserRole, CC);
		}
		@DataProvider(name = "AddHR1")
		public Object[][] supplyTestData35() {

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("AddHR1");
			return data;
		}
		
		@Test(dataProvider="AddHRHead1")
		public void Login_As_Admin_And_Add_HRHeadRole(String UserMailID, String UserRole, String CC)  throws InterruptedException, IOException{
			
            login = new LoginPage(driver);
            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
            page = login.MoveToSettingsPage();
            page.OpenSettingsPage();
            page.AddUser(UserMailID, UserRole, CC);
		}
		@DataProvider(name = "AddHRHead1")
		public Object[][] supplyTestData36() {

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("AddHRHead1");
			return data;
		}
		
		@Test(dataProvider="AddUser1")
		public void Login_As_Admin_And_Add_UserRole(String UserMailID, String UserRole, String CC)  throws InterruptedException, IOException{
			
            login = new LoginPage(driver);
            login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
            page = login.MoveToSettingsPage();
            page.OpenSettingsPage();
            page.AddUser(UserMailID, UserRole, CC);
		}
		@DataProvider(name = "AddUser1")
		public Object[][] supplyTestData37() {

			Object[][] data = Utilities.getTestDataFromExcelOf_Settings("AddUser1");
			return data;
		}

}
