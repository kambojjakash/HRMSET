package com.et.qa.testcases;

import java.awt.AWTException;
import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.et.qa.base.Base;
import com.et.qa.pages.AdministrationPage;
import com.et.qa.pages.DebugUserContext;
import com.et.qa.pages.HelpPage;
import com.et.qa.pages.HomePage;
import com.et.qa.pages.LoginPage;
import com.et.qa.pages.SettingsPage;
import com.et.qa.utils.Utilities;

public class HomePageTest extends Base{
	
	public HomePageTest() {

		super();

	}
	
	@BeforeMethod

	public void Setup() {

//		DebugUserContext.clear();
		driver = initializeBrowserAndOpenApplicationURL(prop.getProperty("browserName"));

	}
	
//	@AfterMethod
//	public void Quit_Browser() {
//
//		driver = Quit();
//	}
	
	@AfterMethod
	public void ClosePanel() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(400));

		clickIfVisible(wait, By.xpath("(//button[@aria-label='Close'])[2]"));
		clickIfVisible(wait, By.xpath("//button[text()='Confirm']"));

	}
	
	private void clickIfVisible(WebDriverWait wait, By locator) {

		 WebDriverWait waiter = new WebDriverWait(driver, Duration.ofMillis(600));
		    
		    waiter.ignoring(StaleElementReferenceException.class)
		        .until(d -> {
		            List<WebElement> list = d.findElements(locator);
		            if(!list.isEmpty() && list.get(0).isDisplayed()) {
		                try {
		                    list.get(0).click();
		                } catch (StaleElementReferenceException ignored) {
		                    return false;  // retry
		                }
		                return true;
		            }
		            return true; 
		        });

	}
	
	
	@Test(priority=1)		
	public void Login_As_Admin_And_Create_An_Expense_With_RquiredValidationCheck() throws InterruptedException {
		
        login = new LoginPage(driver);
        login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
        home = login.MoveToHomePage();
        home.navigate_to_HomePage();
        home.Create_An_Expense_Only_With_Mandatory_Fields_requiredFields(); 
        home.Submit_ForRquiredFields();
	}
	@Test(dataProvider="Expense1", priority=1)		
	public void Login_As_Admin_And_Create_An_Expense_With_Mandatory_Fields(String ExpenseTitle,String ExpenseType,String StartYear,String StartMonth,String StartDate,String ExpenseDepartment,String ExpenseCC, String ExpenseAmount) throws InterruptedException {
		
        login = new LoginPage(driver);
        login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
        home = login.MoveToHomePage();
        home.navigate_to_HomePage();
        home.Create_An_Expense_Only_With_Mandatory_Fields(ExpenseTitle, ExpenseType, StartYear, StartMonth, StartDate, ExpenseDepartment, ExpenseCC, ExpenseAmount); 
        home.Submit_Expense();
	}
	
	@DataProvider(name = "Expense1")
	public Object[][] supplyTestData1() {

		Object[][] data = Utilities.getTestDataFromExcelOf_HomePage("Expense1");
		return data;
	}
	
//	@Test(dataProvider="CE2", priority=2)	
//	public void Login_As_Admin_And_Create_An_Expense_With_Mandatory_Fields_And_Attachment(String ExpenseTitle,String ExpenseType,String StartYear,String StartMonth,String StartDate,String ExpenseDepartment,String ExpenseCC,String ExpenseAmount) throws InterruptedException, AWTException {
//		
//		login = new LoginPage(driver);
//	    login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
//	    home = login.MoveToHomePage();
//        home.navigate_to_HomePage();
//        home.Create_An_Expense_Only_With_Mandatory_Fields(ExpenseTitle, ExpenseType, StartYear, StartMonth, StartDate, ExpenseDepartment, ExpenseCC, ExpenseAmount); 
//        home.Add_PNG_Attachment_To_An_Expense();
//        home.Submit_Expense();
//	}
	
	@DataProvider(name = "CE2")
	public Object[][] supplyTestData2() {

		Object[][] data = Utilities.getTestDataFromExcelOf_HomePage("CE2");
		return data;
	}
	
	@Test(dataProvider="CE3", priority=3)	
	public void Login_As_Admin_And_Create_An_Expense_With_All_Fields(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String ExpenseAmount, String CurrencyFormat,
			String ExpenseDescription) throws InterruptedException, AWTException {
		
		login = new LoginPage(driver);
	    login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
	    home = login.MoveToHomePage();
        home.navigate_to_HomePage();
        home.Create_A_Single_Expense_With_All_The_Fields_Without_Project(ExpenseTitle, ExpenseType, StartYear, StartMonth, StartDate, ExpenseDepartment, ExpenseCC, ExpenseAmount, CurrencyFormat, ExpenseDescription);
        home.Submit_Expense();
	}
	
	@DataProvider(name = "CE3")
	public Object[][] supplyTestData3() {

		Object[][] data = Utilities.getTestDataFromExcelOf_HomePage("CE3");
		return data;
	}
	
	@Test(dataProvider="CE4", priority=4)	
	public void Login_As_Admin_And_Create_An_Expense_With_All_Fields_Without_Attachment(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String ExpenseAmount, String CurrencyFormat,
			String ExpenseDescription) throws InterruptedException, AWTException {
		
        // login = new LoginPage(driver);
		login = new LoginPage(driver);
	    login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
	    home = login.MoveToHomePage();
        home.navigate_to_HomePage();
        home.Create_A_Single_Expense_With_All_The_Fields_Without_Project(ExpenseTitle, ExpenseType, StartYear, StartMonth, StartDate, ExpenseDepartment, ExpenseCC, ExpenseAmount, CurrencyFormat, ExpenseDescription);
        home.Add_PDF_Attachment_To_An_Expense();
        home.Submit_Expense();
	}
	@DataProvider(name = "CE4")
	public Object[][] supplyTestData4() {

		Object[][] data = Utilities.getTestDataFromExcelOf_HomePage("CE4");
		return data;
	}
	
	@Test(dataProvider="CE5", priority=5)	
	public void Login_As_Admin_And_Create_A_Multiple_Expense_Count3_Without_Project(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate,String EndYear,
			String EndMonth, String EndDate, String ExpenseDepartment, String ExpenseCC, String CurrencyFormat,
			String Year1,String Month1,String Date1,String ExpenseDescription1,String ExpenseType1,String ExpenseAmount1,String Year2,String Month2,
			String Date2,String ExpenseDescription2,String ExpenseType2,String ExpenseAmount2,String Year3,String Month3,String Date3,String ExpenseDescription3,String ExpenseType3,String ExpenseAmount3) throws InterruptedException, AWTException {
		
        // login = new LoginPage(driver);
		login = new LoginPage(driver);
	    login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
	    home = login.MoveToHomePage();
        home.navigate_to_HomePage();
        home.Create_A_Multiple_Expense_With_Mandatory_Fields(ExpenseTitle, StartYear, StartMonth, StartDate, EndYear, EndMonth, EndDate, ExpenseDepartment, ExpenseCC, CurrencyFormat);
        Thread.sleep(1000);
        home.Add_MultipleExpense1(Year1, Month1, Date1, ExpenseDescription1, ExpenseType1, ExpenseAmount1);
//        Thread.sleep(1000);
//        home.AddMoreExpense();
//        Thread.sleep(1000);
//        home.Add_MultipleExpense2(Year2, Month2, Date2, ExpenseDescription2, ExpenseType2, ExpenseAmount2);
//        Thread.sleep(1000);
//        home.AddMoreExpense();
//        Thread.sleep(1000);
//        home.Add_MultipleExpense3(Year3, Month3, Date3, ExpenseDescription3, ExpenseType3, ExpenseAmount3);
//        Thread.sleep(1000);
        home.Submit_Expensee(ExpenseTitle);
	}
	
	@DataProvider(name = "CE5")
	public Object[][] supplyTestData5() {

		Object[][] data = Utilities.getTestDataFromExcelOf_HomePage("CE5");
		return data;
	}
	
	@Test(dataProvider="CE6", priority=6)	
	public void Login_As_Admin_And_Create_A_Multiple_Expense_Count3_With_Project(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate,String EndYear,
			String EndMonth, String EndDate, String ExpenseDepartment, String ExpenseCC,String ExpenseProject, String CurrencyFormat,
			String Year1,String Month1,String Date1,String ExpenseDescription1,String ExpenseType1,String ExpenseAmount1,String Year2,String Month2,
			String Date2,String ExpenseDescription2,String ExpenseType2,String ExpenseAmount2,String Year3,String Month3,String Date3,String ExpenseDescription3,String ExpenseType3,String ExpenseAmount3) throws InterruptedException, AWTException {
		
        // login = new LoginPage(driver);
		login = new LoginPage(driver);
	    login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
	    home = login.MoveToHomePage();
        home.navigate_to_HomePage();
        home.Create_A_Multiple_Expense_With_Project(ExpenseTitle, ExpenseType3, StartYear, StartMonth, StartDate, EndYear, EndMonth, EndDate, ExpenseDepartment, ExpenseCC, ExpenseProject, CurrencyFormat);
        Thread.sleep(1000);
        home.Add_MultipleExpense1(Year1, Month1, Date1, ExpenseDescription1, ExpenseType1, ExpenseAmount1);
//        home.AddNextExpense();
//        home.Add_MultipleExpense2(Year2, Month2, Date2, ExpenseDescription2, ExpenseType2, ExpenseAmount2);
//        home.AddMoreExpense();
//        home.Add_MultipleExpense3(Year3, Month3, Date3, ExpenseDescription3, ExpenseType3, ExpenseAmount3);
        home.Submit_Expense();
	}
	
	@Test(dataProvider = "MultipleExpenseReimbursement", priority=7)
	public void Create_A_Multiple_Expense_with_Reimbursement(String ExpenseTitle, String StartYear, String StartMonth, String StartDate, String EndYear, String EndMonth, String EndDate,String ExpenseDepartment, String CC, String CurrencyFormat, String StartYear1, String StartMonth1, String StartDate1, String Description1, String ExpenseType1, String CC1, String Totalamnt1, String Reimbursement1
			, String StartYear2, String StartMonth2, String StartDate2, String Description2, String ExpenseType2, String CC2, String Totalamnt2, String Reimbursement2, String StartYear3, String StartMonth3, String StartDate3, String Description3, String ExpenseType3, String CC3, String Totalamnt3, String Reimbursement3) throws InterruptedException, AWTException {
		
		// login = new LoginPage(driver);
		login = new LoginPage(driver);
	    login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
	    home = login.MoveToHomePage();
        home.navigate_to_HomePage();
		home.Create_A_Multiple_Expense_With_Mandatory_Fields(ExpenseTitle, StartYear, StartMonth, StartDate, EndYear, EndMonth, EndDate, ExpenseDepartment, CC, CurrencyFormat);
		home.Add_Multiple_Expense_with_Reimbursement1(StartYear1, StartMonth1, StartDate1, Description1, ExpenseType1, Totalamnt1, Reimbursement1);
//		home.AddMoreExpense();
//		home.Add_Multiple_Expense_with_Reimbursement2(StartYear2, StartMonth2, StartDate2, Description2, ExpenseType2, Totalamnt2, Reimbursement2);
//		home.AddMoreExpense();
//		home.Add_Multiple_Expense_with_Reimbursement3(StartYear3, StartMonth3, StartDate3, Description3, ExpenseType3, Totalamnt3, Reimbursement3);
		home.Submit_Expense();
		home.Approve_Multiple_Expenses(ExpenseTitle);
	}
	
	@DataProvider(name = "MultipleExpenseReimbursement")
	public Object[][] supplyTestData6() {

		Object[][] data = Utilities.getTestDataFromExcelOf_HomePage("MultipleExpenseReimbursement");
		return data;
	}
	
	@Test(dataProvider="Distance1", priority=8)
	public void Login_As_Admin_And_Create_An_Distance_with_Mandatory_Fields(String DistanceTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String DistanceInKM, String Amount) throws InterruptedException {
		
		// login = new LoginPage(driver);
		login = new LoginPage(driver);
	    login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
	    home = login.MoveToHomePage();
        home.navigate_to_HomePage();
        String Title=DistanceTitle+generateRandomWord(4);
        Random random = new Random();
        String randomNumber =  String.valueOf(random.nextInt(100) + 1);
		home.Create_A_Distance_with_Mandatory_Fields(Title, ExpenseType, StartYear, StartMonth, StartDate, ExpenseDepartment, ExpenseCC, randomNumber, Amount); 
		home.submit_Distance(Title);
		
	}
	
	@DataProvider(name = "Distance1")
	public Object[][] supplyTestData7() {

		Object[][] data = Utilities.getTestDataFromExcelOf_HomePage("Distance1");
		return data;
		
	}
    public static String generateRandomWord(int length) {
        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        StringBuilder word = new StringBuilder();
        Random random = new Random();
        
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(alphabet.length());
            word.append(alphabet.charAt(index));
        }
        return word.toString();
    }
	@Test(dataProvider="Distance2", priority=9)
	public void Login_As_Admin_And_Create_An_Distance_with_All_Fields(String DistanceTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String DistanceInKM, String Amount,
			String CurrencyFormat, String DistanceDescription) throws InterruptedException {
		
		// login = new LoginPage(driver);
		login = new LoginPage(driver);
	    login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));
	    home = login.MoveToHomePage();
        home.navigate_to_HomePage();
        String Title=DistanceTitle+generateRandomWord(4);
        Random random = new Random();
        String randomNumber =  String.valueOf(random.nextInt(100) + 1);
		home.Create_A_Distance_with_All_Fields(Title, ExpenseType, StartYear, StartMonth, StartDate, ExpenseDepartment, ExpenseCC, randomNumber, Amount,
				CurrencyFormat, DistanceDescription); 
		home.submit_Distance(Title);
		
}
	
	@DataProvider(name = "Distance2")
	public Object[][] supplyTestData8() {
		
		Object[][] data = Utilities.getTestDataFromExcelOf_HomePage("Distance2");
		return data;
		
	}
	

	
	@DataProvider(name = "Distance3")
	public Object[][] supplyTestData9() {
		
		Object[][] data = Utilities.getTestDataFromExcelOf_HomePage("Distance3");
		return data;
		
	}

	
	}
