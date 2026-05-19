package com.et.qa.testcases;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.et.qa.base.Base;
import com.et.qa.pages.AdministrationPage;
import com.et.qa.pages.ApprovalPage;
import com.et.qa.pages.DebugUserContext;
import com.et.qa.pages.HelpPage;
import com.et.qa.pages.LoginPage;
import com.et.qa.pages.SettingsPage;
import com.et.qa.utils.Utilities;

@Listeners(com.et.qa.listeners.MyListeners.class)
public class AdministrationPageTest extends Base {

	public AdministrationPageTest() {

		super();

	}

	
	
	public void toSettingsPage()
	{
		login = new LoginPage(driver);
	    page = login.MoveToSettingsPage();
	    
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
//		 DebugUserContext.clear();

	}

//	@AfterMethod
//	public void Quit_Browser() {
//
//		driver = Quit();
//	}
	
	@AfterMethod
	public void ClosePanel() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(400));
		clickIfVisible(wait, By.xpath("//button[@aria-label='Close']"));
		clickIfVisible(wait, By.xpath("//button[text()='Confirm']"));

	}
	
	private void clickIfVisible(WebDriverWait wait, By locator) {

		WebDriverWait waiter = new WebDriverWait(driver, Duration.ofMillis(600));

		Actions actions = new Actions(driver);

		try {
			wait.ignoring(StaleElementReferenceException.class).until(driver -> {

				List<WebElement> elements = driver.findElements(locator);

				// ✅ Nothing found → ignore
				if (elements.isEmpty()) {
					return true;
				}

				for (WebElement element : elements) {
					try {
						if (element.isDisplayed()) {
							 // 🛑 wait for any potential animations
							actions.moveToElement(element).click(element).build().perform();
							return true; // ✅ clicked
						}
					} catch (StaleElementReferenceException e) {
						return false; // retry
					}
				}

				// ✅ Elements exist but none visible → ignore
				return true;
			});

		} catch (TimeoutException ignored) {
			// ✅ Safety net: panel not present, do nothing
		}
	}


	@Test(dataProvider = "AddProject1")
	public void Login_As_Admin_And_Add_Project(String ProjectName, String ProjectManager, String ProjectDescription,
			String ProjectBudget) throws InterruptedException {
		login = new LoginPage(driver);
	    login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
	    home = login.MoveToHomePage();
	    initPages();
	    Thread.sleep(2000);
		home.navigate_to_HomePage();
		page.searchProject();
		admin.Open_Projects();
		admin.Add_Projects(ProjectName, ProjectManager, ProjectDescription, ProjectBudget);
	}

	@DataProvider(name = "AddProject1")
	public Object[][] supplyTestData1() {

		Object[][] data = Utilities.getTestDataFromExcelOf_Administration("AddProject1");
		return data;
	}

	@Test(dataProvider = "EditProject1")
	public void Login_As_Admin_And_Edit_Project(String ProjectName, String EditProjectName, String EditProjectManager,
			String EditProjectDescription, String EditProjectBudget) throws InterruptedException {

		loginAsAdminDebugger();
		initPages();
		home.navigate_to_HomePage();
		page.searchProject();
		admin.Open_Projects();
		admin.Edit_Project(ProjectName, EditProjectName, EditProjectManager, EditProjectDescription, EditProjectBudget);
		
	}

	@DataProvider(name = "EditProject1")
	public Object[][] supplyTestData2() {

		Object[][] data = Utilities.getTestDataFromExcelOf_Administration("EditProject1");
		return data;
	}

	@Test(dataProvider = "DeleteProject1")
	public void Login_As_Admin_And_Delete_Project(String EditProjectName) throws InterruptedException {

		loginAsAdmin();
		initPages();
		home.navigate_to_HomePage();
		page.searchProject();
		admin.Open_Projects();
		admin.Delete_Project(EditProjectName);
	}

	@DataProvider(name = "DeleteProject1")
	public Object[][] supplyTestData3() {

		Object[][] data = Utilities.getTestDataFromExcelOf_Administration("DeleteProject1");
		return data;
	}

	@Test(dataProvider = "AddExpenseType1")
	public void Login_As_Admin_And_Add_ExpenseType(String ExpenseType, String ExpenseTypeDescription)
			throws InterruptedException {

		login = new LoginPage(driver);
	    login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
	    home = login.MoveToHomePage();
	    initPages();
	    Thread.sleep(2000);
		admin.OpenAdministration();
		admin.Add_ExpenseType(ExpenseType, ExpenseTypeDescription);
	}

	@DataProvider(name = "AddExpenseType1")
	public Object[][] supplyTestData4() {

		Object[][] data = Utilities.getTestDataFromExcelOf_Administration("AddExpenseType1");
		return data;
	}

	@Test(dataProvider = "EditExpenseType1")
	public void Login_As_Admin_And_Edit_ExpenseType(String ExpenseType, String EditExpenseTypeName,
			String EditExpenseTypeDescription) throws InterruptedException {

		login = new LoginPage(driver);
	    login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
	    home = login.MoveToHomePage();
	    initPages();
	    Thread.sleep(2000);
		admin.OpenAdministration();
		admin.Edit_ExpenseType(ExpenseType, EditExpenseTypeName, EditExpenseTypeDescription);
	}

	@DataProvider(name = "EditExpenseType1")
	public Object[][] supplyTestData5() {

		Object[][] data = Utilities.getTestDataFromExcelOf_Administration("EditExpenseType1");
		return data;
	}

	@Test(dataProvider = "DeleteExpenseType1")
	public void Login_As_Admin_And_Delete_ExpenseType(String EditExpenseTypeName) throws InterruptedException {

		login = new LoginPage(driver);
	    login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
	    home = login.MoveToHomePage();
	    initPages();
	    Thread.sleep(2000);
		admin.OpenAdministration();
		admin.DeleteExpenseType(EditExpenseTypeName);
	}

	@DataProvider(name = "DeleteExpenseType1")
	public Object[][] supplyTestData6() {

		Object[][] data = Utilities.getTestDataFromExcelOf_Administration("DeleteExpenseType1");
		return data;
	}

	@Test(dataProvider = "SeqFlow1", groups = "Workflow")
	public void Login_As_Admin_And_Add_SeqFlow_With_L1_Count1(String WorkflowName, String Description,
			String ProjectName, String DepartmentName, String CCName, String Status, String ApproverName,
			String DueDays) throws InterruptedException {

		login = new LoginPage(driver);
	    login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
	    home = login.MoveToHomePage();
	    initPages();
	    Thread.sleep(2000);
		admin.Open_Workflow();
		admin.Add_New_SeqFlow(WorkflowName, Description, ProjectName, DepartmentName, CCName, Status);
	
		admin.Add_ApproversType_Name(ApproverName, DueDays);
		admin.Save_Flow();
		Thread.sleep(3678);
//            page.ClearSearch();
		admin.Verify_Flow(WorkflowName);
	/*	} catch (Exception e) {

		//	System..println("The Approver workflow is already added");*/

	}

	@DataProvider(name = "SeqFlow1")
	public Object[][] supplyTestData7() {

		Object[][] data = Utilities.getTestDataFromExcelOf_Administration("SeqFlow1");
		return data;
	}
	
	
	@Test(dataProvider = "Workflowwithname")
	public void Login_As_Admin_And_Add_Workflow_without_Project_and_Location_with_approverName(String WorkflowName,
			String DepartmentName, String CCName, String ApproverName) throws InterruptedException {
		login = new LoginPage(driver);
	    login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
	    home = login.MoveToHomePage();
	    initPages();
	    Thread.sleep(2000);
		approval.Navigate_to_Approval_Flow_Page();
		boolean isApprovalFlowisCreated = approval.Create_Approval_Workflow_without_Project_and_Location(WorkflowName, DepartmentName, CCName);
		if(isApprovalFlowisCreated) return;
		approval.addApproverByName(ApproverName);
		approval.Save_Flow();
		
	}
	
	@DataProvider(name = "Workflowwithname")
	public Object[][] supplyTestData8() {

		Object[][] data = Utilities.getTestDataFromExcelOf_Administration("Workflowwithname");
		return data;
	}
	
	
	@Test(dataProvider = "Workflowwithrole")
	public void Login_As_Admin_And_Add_Workflow_without_Project_and_Location_with_role(String WorkflowName,
			String DepartmentName, String CCName, String RoleName) throws InterruptedException {
		login = new LoginPage(driver);
	    login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
	    home = login.MoveToHomePage();
	    initPages();
	    Thread.sleep(2000);
		approval.Navigate_to_Approval_Flow_Page();
		boolean isApprovalFlowisCreated =	approval.Create_Approval_Workflow_without_Project_and_Location(WorkflowName, DepartmentName, CCName);
		if(isApprovalFlowisCreated) return;
		approval.addApproverByRole(RoleName);
		approval.Save_Flow();
	}
	
	@DataProvider(name = "Workflowwithrole")
	public Object[][] supplyTestData9() {
		
		Object[][] data = Utilities.getTestDataFromExcelOf_Administration("Workflowwithrole");
		return data;
	}
	
	
	@Test(dataProvider = "Workflowwithusersmanagers")
	public void Login_As_Admin_And_Add_Workflow_without_Project_and_Location_with_UsersManagers(String WorkflowName,
			String DepartmentName, String CCName) throws InterruptedException {

		login = new LoginPage(driver);
	    login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
	    home = login.MoveToHomePage();
	    initPages();
	    Thread.sleep(2000);
		approval.Navigate_to_Approval_Flow_Page();
		boolean isApprovalFlowCreate =	approval.Create_Approval_Workflow_without_Project_and_Location(WorkflowName, DepartmentName, CCName);
	
		if(isApprovalFlowCreate)
			return;
		approval.addAllUsersManagersAsApprovers();
		approval.Save_Flow();
	}
	
	@DataProvider(name = "Workflowwithusersmanagers")
	public Object[][] supplyTestData10() {
		
		Object[][] data = Utilities.getTestDataFromExcelOf_Administration("Workflowwithusersmanagers");
		return data;
		
	}
	
	
	@Test(dataProvider = "Usersmanagersmanager")
	public void Login_As_Admin_And_Add_Workflow_without_project_and_Location_with_UsersManagersManager(String WorkflowName,
			String DepartmentName, String CCName) throws InterruptedException {

		login = new LoginPage(driver);
	    login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
	    home = login.MoveToHomePage();
	    initPages();
	    Thread.sleep(2000);
		approval.Navigate_to_Approval_Flow_Page();
		boolean isApprovalFlowCreated = approval.Create_Approval_Workflow_without_Project_and_Location(WorkflowName, DepartmentName,
				CCName);
		if(isApprovalFlowCreated) return;
		
		approval.addAllUsersManagersManagerApprovers();
		approval.Save_Flow();
		
	}
	
	@DataProvider(name = "Usersmanagersmanager")
	public Object[][] supplyTestData11() {
		
		Object[][] data = Utilities.getTestDataFromExcelOf_Administration("Usersmanagersmanager");
		return data;
	}
	
	
	@Test(dataProvider = "NextLevelApprover")
	public void Login_As_Admin_And_Add_Workflow_without_project_and_Location_with_NextLevel_Approver(String WorkflowName,
			String DepartmentName, String CCName) throws InterruptedException {
		login = new LoginPage(driver);
	    login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
	    home = login.MoveToHomePage();
	    initPages();
	    Thread.sleep(2000);
		approval.Navigate_to_Approval_Flow_Page();
		boolean isApprovalFlowCreated = approval.Create_Approval_Workflow_without_Project_and_Location(WorkflowName, DepartmentName,
				CCName);
		if(isApprovalFlowCreated) return;
		
		approval.addAllUsersManagersAsApprovers();
		approval.add_Next_Level();
		approval.addAllUsersManagersManagerApprovers();
		approval.Save_Flow();
		
	}
	
	
	@DataProvider(name = "NextLevelApprover")
	public Object[][] supplyTestData12() {
		
		Object[][] data = Utilities.getTestDataFromExcelOf_Administration("NextLevelApprover");
		return data;
	}
	
	
	@Test(dataProvider = "Workflowwithprojectandlocation")
	public void Login_As_Admin_And_Add_Workflow_with_Project_and_Location_with_approverName(String WorkflowName,
			String ProjectName, String LocationName, String DepartmentName, String CCName, String ApproverName)
			throws InterruptedException {

		login = new LoginPage(driver);
	    login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
	    home = login.MoveToHomePage();
	    initPages();
	    Thread.sleep(2000);
		page.EnableProjectname();
		page.Display_Location();
		approval = page.MoveToApprovalPage();
		approval.Navigate_to_Approval_Flow_Page();
		approval.Create_Approval_Workflow_with_Project_and_Location(WorkflowName, ProjectName, LocationName,
				DepartmentName, CCName);
		approval.addApproverByName(ApproverName);
		approval.Save_Flow();
		
	}
	
	@DataProvider(name = "Workflowwithprojectandlocation")
	public Object[][] supplyTestData13() {
		Object[][] data = Utilities.getTestDataFromExcelOf_Administration("Workflowwithprojectandlocation");
		return data;
	}
	
	
	@Test(dataProvider = "MileageVehicle")
	public void Login_As_Admin_And_Add_Mileage_for_Vehicle(String VehicleType, String Mileage) throws InterruptedException {

		login = new LoginPage(driver);
	    login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
	    home = login.MoveToHomePage();
	    initPages();
	    Thread.sleep(2000);
		admin.OpenAdministration();
		   Thread.sleep(2000);
		admin.Add_Mileage_For_Vehicle_Mode(VehicleType, Mileage);
	}
	
	
	@DataProvider(name = "MileageVehicle")
	public Object[][] supplyTestData14() {
		
		Object[][] data = Utilities.getTestDataFromExcelOf_Administration("MileageVehicle");
		return data;
	}
}
