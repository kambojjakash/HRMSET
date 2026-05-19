package com.et.qa.pages;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Properties;
import java.util.Random;
import java.util.UUID;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

//import com.et.qa.pages.MyRequestsPage;

public class HomePage {

	WebDriver driver;
	waitUtils util;
	private WebDriverWait wait;
	SettingsPage setpage;
	
	
	

	public HomePage(WebDriver driver) {

		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
		this.util = new waitUtils(driver, Duration.ofSeconds(10));
		this.setpage = new SettingsPage(driver);
	}

	@FindBy(xpath = "//span[text()='My Expenses']")
	private WebElement myExpenses;
	
	
	

//	public MyExpensesPage MoveToMyExpensesPage() {
//
//		myExpenses.click();
//
//		return new MyExpensesPage(driver);
//	}
	@FindBy(xpath = "//span[text()='All Expenses']")
	private WebElement allExpenses;
	@FindBy(xpath = "//span[text()='Team Expenses']")
	private WebElement teamExpenses;
	@FindBy(xpath = "//span[text()='Approval']")
	private WebElement approvaltab;
	@FindBy(xpath = "//button[@name='Approval']")
	private WebElement approvaltabbtn;
	@FindBy(xpath = "//span[text()='All']")
	private WebElement all;
	@FindBy(xpath = "//span[text()='Draft']")
	private WebElement draft;
	@FindBy(xpath = "//span[text()='Pending']")
	private WebElement pending;
	@FindBy(xpath = "//span[text()='Approved']")
	private WebElement approved;
	@FindBy(xpath = "//span[text()='Rejected']")
	private WebElement rejected;
	@FindBy(xpath = "//input[@role='searchbox']")
	private WebElement globalsearch;
	@FindBy(xpath = "//i[@data-icon-name='AlignLeft']")
	private WebElement compactview;
	@FindBy(xpath = "//i[@data-icon-name='TripleColumnEdit']")
	private WebElement modifycolumn;
	@FindBy(xpath = "//div[contains(@class,'menu')]//i[@data-icon-name='GlobalNavButton']")
	private WebElement expandsidenav;
	@FindBy(xpath = "//div[contains(@class,'menu')]/following-sibling::div/descendant::i[@data-icon-name='Chart']")
	private WebElement reportspage;
	@FindBy(xpath = "//div[contains(@class,'menu')]/following-sibling::div/descendant::div[@name='Administration']")
	private WebElement administrationdrpdwn;
	@FindBy(xpath = "//div[contains(@class,'menu')]/following-sibling::div/descendant::div[@name='Approval Flow']")
	private WebElement approvalflow;
	@FindBy(xpath = "//div[contains(@class,'menu')]/following-sibling::div/descendant::div[@name='Expense Type']")
	private WebElement expensetype;
	@FindBy(xpath = "//div[contains(@class,'menu')]/following-sibling::div/descendant::div[@name='Projects']")
	private WebElement projects;
	@FindBy(xpath = "//div[contains(@class,'menu')]/following-sibling::div/descendant::div[@name='Help']")
	private WebElement openhelppage;
	@FindBy(xpath = "//div[contains(@class,'menu')]/following-sibling::div/descendant::div[@name='Settings']")
	private WebElement opensettings;
	@FindBy(xpath = "//i[@data-icon-name='Add']")
	private WebElement addnew;
	@FindBy(xpath = "//i[@data-icon-name='Add']//following-sibling::span[text()='Expense']")
	private WebElement addnewexpense;
	@FindBy(xpath = "//i[@data-icon-name='Add']//following-sibling::span[text()='Distance']")
	private WebElement addnewdistance;
	@FindBy(xpath = "//i[@data-icon-name='Add']//following-sibling::span[text()='Time']")
	private WebElement addnewtime;
	@FindBy(xpath = "(//i[@data-icon-name='MoreVertical'])[1]")
	private WebElement moreoptions;
	@FindBy(xpath = "//i[@data-icon-name='Edit']//following-sibling::span[text()='Edit']")
	private WebElement edit;
	@FindBy(xpath="//button[@title='Add']")
	private WebElement addProjectInExpense;
	@FindBy(xpath = "(//button[@type='button']//i[@data-icon-name='Add'])[2]")
	private WebElement addProjectButton;
	@FindBy(xpath="//button[@id='Projects_AddItems']")
	private WebElement projectOption;
	@FindBy(xpath = "//input[@id='AddEditProject_TextField_projectName']")
	private WebElement projectNameField;
	@FindBy(xpath = "//div[@id='AddEditProject_PeoplePicker_managerName']//div[@class='cp-input-container']")
	private WebElement projectManagerField;
	@FindBy(xpath = "//div[@class='cp-dropdown-item-content']")
	private WebElement selectProjectManager;
	@FindBy(xpath="//button[@id='AddEditProject_Pribtn_Save']")
	private WebElement saveProject;
	@FindBy(xpath = "//div[@id='ExpensifyExpenses_select_location']")
	private WebElement enterlocation;
	@FindBy(xpath = "(//i[@data-icon-name='Home'])[2]")
	private WebElement homepagebtn;
	@FindBy(xpath = "//input[contains(@id,'DynamicObject-textfield-SLT')]")
	private WebElement customfieldSingleLineText;
	@FindBy(xpath = "//textarea[contains(@id,'DynamicObject-textfield-MLT')]")
	private WebElement customfieldMultiLineText;
	@FindBy(xpath = "//input[contains(@id,'DynamicObject-textfield-NUM')]")
	private WebElement customfieldNumber;
	@FindBy(xpath = "(//div[contains(@id,'DynamicObject_DatePicker_DATE')])[1]")
	private WebElement customfieldDate;
	@FindBy(xpath = "//div[contains(@id,'DynamicObject_ChoiceGroup1')]//input[@type='radio']")
	private List<WebElement> customfieldChoice;
	@FindBy(xpath = "//div[contains(@id,'DynamicObject_Dropdown_DPDOWN')]")
	private WebElement customfieldDropdown;
	@FindBy(xpath = "//input[@class='cp-search-input']")
	private WebElement customfieldUserField;
	@FindBy(xpath="//div[@data-automation-key='IsReimbursable']")
	private WebElement reimbursableDrpdwn;
	
																// ADD NEW EXPENSE
	@FindBy(xpath = "//input[@placeholder='Enter Title']")
	private WebElement entertitle;
	@FindBy(xpath = "//input[@placeholder='Enter Amount']")
	private WebElement enteramt;
	@FindBy(xpath = "//div[contains(@class,'is-enabled')]")
	private WebElement isreimbursablecheckbox;
	@FindBy(xpath = "//textarea[@placeholder='Description']")
	private WebElement enterdesc;
	@FindBy(xpath = "//button[@title='Add File']")
	private WebElement uploadattachment;
	@FindBy(xpath = "//label[@title='Upload Receipt / Attachment(s)']//following::button")
	private WebElement uploadreceipt;
	@FindBy(xpath = "//label[@title='Expense Reported By']//following::div[contains(@class,'timesheet')]")
	private WebElement expensereportedby;
	@FindBy(xpath = "//button[@data-content='Single Expense']")
	private WebElement singleexpense;
	@FindBy(xpath = "//button[@data-content='Multiple Expense']")
	private WebElement multipleexpense;
	@FindBy(xpath = "//button[@title='Close']")
	private WebElement closeexpense;
	@FindBy(xpath = "//label[text()='Expense Type']//following-sibling::div[contains(@class,'container')]")
	private WebElement expensetypedrpdwn;
	@FindBy(xpath = "//label[text()='Department']//following-sibling::div[contains(@class,'container')]")
	private WebElement departmentdrpdwn;
	@FindBy(xpath = "//label[text()='Cost center']//following-sibling::div[contains(@class,'container')]")
	private WebElement costcenterdrpdwn;
	@FindBy(xpath = "//div[text()='Select Project']")
	private WebElement projectdrpdwn;
	@FindBy(xpath = "//label[text()='Currency']//following-sibling::div[contains(@class,'container')]")
	private WebElement currencydrpdwn;
	@FindBy(xpath = "//span[contains(text(),'Submit')]")
	private WebElement submit;
	@FindBy(xpath = "//span[contains(text(),'Save as Draft')]")
	private WebElement saveasdraft;
	@FindBy(xpath = "//label[@title='Date']/..//child::div[contains(@class,'Date')]")
	private WebElement dateOfExpense;
	@FindBy(xpath = "//button[contains(@aria-label,'change year')]//span")
	private WebElement yearpicker;

	@FindBy(xpath = "//button[contains(@title,'Go to next year')]//following::button")
	private List<WebElement> monthspicker;

	@FindBy(xpath = "//button[contains(@title,'Go to next year')]")
	private WebElement nextyear;

	@FindBy(xpath = "//button[contains(@title,'Go to previous year')]")
	private WebElement previousyear;

	@FindBy(xpath = "//tr[contains(@class,'weekRow')]//td//button[contains(@class,'dayButton')]")
	private List<WebElement> datepicker;

																		// MULTIPLE EXPENSE
	@FindBy(xpath = "//label[contains(text(),'Start Date')]/..//child::div[contains(@class,'Date')]")
	private WebElement startdate;
	@FindBy(xpath = "//label[contains(text(),'End Date')]/..//child::div[contains(@class,'Date')]")
	private WebElement enddate;
	@FindBy(xpath = "//div[contains(@class,'SelectexpenseReportedBy')]")
	private WebElement multipleexpensereportedby;
	@FindBy(xpath = "//label[text()=' Cost Center']//following-sibling::div[contains(@class,'container')]")
	private WebElement multiplecostcenterdrpdwn;
	@FindBy(xpath = "(//div[@data-automation-key='Description'])[1]")
	private WebElement firstexpensedescp;
	@FindBy(xpath = "(//div[@data-automation-key='Description'])[2]")
	private WebElement secondexpensedescp;
	@FindBy(xpath = "(//div[@data-automation-key='Description'])[3]")
	private WebElement thirdexpensedescp;
	@FindBy(xpath = "(//div[@data-automation-key='Date']//div[contains(@class,'Date')]//i)[1]")
	private WebElement firstmultipleexpensedate;
	@FindBy(xpath = "(//div[@data-automation-key='Date']//div[contains(@class,'Date')]//i)[2]")
	private WebElement secondmultipleexpensedate;
	@FindBy(xpath = "(//div[@data-automation-key='Date']//div[contains(@class,'Date')]//i)[3]")
	private WebElement thirdmultipleexpensedate;
	@FindBy(xpath = "(//div[@data-automation-key='ExpenseType']//div//div[contains(@class,'control')])[1]")
	private WebElement firstexpensetype;
	@FindBy(xpath = "(//div[@data-automation-key='ExpenseType']//div//div[contains(@class,'control')])[2]")
	private WebElement secondexpensetype;
	@FindBy(xpath = "(//div[@data-automation-key='ExpenseType']//div//div[contains(@class,'control')])[3]")
	private WebElement thirdexpensetype;
	@FindBy(xpath = "(//input[@id='ExpensifyMultiple_TextField_totalAmount'])[1]")
	private WebElement firstexpenseamt;
	@FindBy(xpath = "(//input[@id='ExpensifyMultiple_TextField_totalAmount'])[2]")
	private WebElement secondexpenseamt;
	@FindBy(xpath = "(//input[@id='ExpensifyMultiple_TextField_totalAmount'])[3]")
	private WebElement thirdexpenseamt;
	@FindBy(xpath = "(//i[@data-icon-name='Attach'])[1]")
	private WebElement firstexpenseattachment;
	@FindBy(xpath = "(//i[@data-icon-name='Attach'])[2]")
	private WebElement secondexpenseattachment;
	@FindBy(xpath = "(//i[@data-icon-name='Attach'])[3]")
	private WebElement thirdexpenseattachment;
	@FindBy(xpath="//span[contains(@class,'file')]//button[@title='Add File']")
	private WebElement attachfileconfirmation;
	@FindBy(xpath = "(//i[@data-icon-name='Delete'])[1]")
	private WebElement deletefirstexpense;
	@FindBy(xpath = "(//i[@data-icon-name='Delete'])[2]")
	private WebElement deletesecondexpense;
	@FindBy(xpath = "(//i[@data-icon-name='Delete'])[3]")
	private WebElement deletethirdexpense;
	@FindBy(xpath = "//div[@data-automation-key='action']//i[@data-icon-name='Add']")
	private WebElement addnextexpense;
	@FindBy(xpath = "//span[contains(text(),'Add More Expense')]")
	private WebElement addmoreexpense;
	@FindBy(xpath = "//div[contains(@id,'listbox')]//div")
	private WebElement searchabledrpdwn;
	@FindBy(xpath = "//div[contains(text(),'successfully')]")
	private WebElement scsmsg;
	@FindBy(xpath = "//button[text()='Confirm']")
	private WebElement confirmbtn;
	@FindBy(xpath = "//div[@class='CustomSweetAlertdialogTitle']")
	private WebElement popupText;
	@FindBy(xpath = "//span[text()='Add More Expense']")
	private WebElement addMoreExpense;
	@FindBy(xpath = "//input[@placeholder='Enter Distance']")
	private WebElement distanceinkm;
	@FindBy(xpath = "//input[@id='ExpensifyDistance_TextField_rate']")
	private WebElement distanceRate;
	@FindBy(xpath = "//input[@placeholder='Enter Start Location']")
	private WebElement startlocation;
	@FindBy(xpath = "//input[@placeholder='Enter End Location']")
	private WebElement endlocation;
	// 										APPROVAL TAB ELEMENTS
	
	@FindBy(xpath = "//button[@name='Approval']")
	private WebElement approvalTabButton;
	@FindBy(xpath = "//button[@id='Approved_Pribtn_approveS']")
	private WebElement approveButton;
	@FindBy(xpath = "//button[@class='CustomSweetAlertyes-button']")
	private WebElement approveConfirmButton;
	@FindBy(xpath = "//div[@class='CustomSweetAlertdialogTitle']")
	private WebElement popupTextApprove;
	@FindBy(xpath = "//div[@class='swal2-html-container']")
	private WebElement confirmApprovePopup;
	public void selectFirstReactOption() {
		 
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	 
	    // wait for options
	    List<WebElement> options = wait.until(
	        ExpectedConditions.visibilityOfAllElementsLocatedBy(
	            By.xpath("//div[@role='option']")
	        )
	    );
	 
	    // click first
	    if (!options.isEmpty()) {
	        options.get(0).click();
	    } else {
	        throw new RuntimeException("No options found");
	    }
	}
	public void Create_An_Expense_Only_With_Mandatory_Fields_requiredFields()
			throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		Actions action = new Actions(driver);
		addnew.click();
		addnewexpense.click();
		
	}

	public void Create_An_Expense_Only_With_Mandatory_Fields(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String ExpenseAmount)
			throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		Actions action = new Actions(driver);
		addnew.click();
		addnewexpense.click();
		wait.until(ExpectedConditions.elementToBeClickable(entertitle));
		action.moveToElement(entertitle).click(entertitle).sendKeys(ExpenseTitle).perform();
		action.click(expensetypedrpdwn).moveToElement(expensetypedrpdwn).sendKeys(ExpenseType).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseType)) {
			util.waitForActionClick(searchabledrpdwn);

		} else {
			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
		}
		dateOfExpense.click();
//		dateOfExpense.click();

WebDriverWait wait4 = new WebDriverWait(driver, Duration.ofSeconds(10));

wait4.until(ExpectedConditions.visibilityOf(yearpicker));

String currentYearText = yearpicker.getText().trim();
String targetYearText = StartYear.trim();

if (currentYearText.isEmpty()) {
    throw new RuntimeException("Current year text is empty - locator issue");
}

int currentYear = Integer.parseInt(currentYearText);
int targetYear = Integer.parseInt(targetYearText);

while (currentYear != targetYear) {

    if (currentYear < targetYear) {
        nextyear.click();
    } else {
        previousyear.click();
    }

    wait4.until(ExpectedConditions.visibilityOf(yearpicker));
    currentYear = Integer.parseInt(yearpicker.getText().trim());
}

		Thread.sleep(3000);
		List<WebElement> allmonths = monthspicker;

		for (WebElement ele : allmonths) {

			String mt = ele.getText();

			// System.out.println(mt);
			if (mt.equals(StartMonth)) {

				ele.click();
				break;

			}
		}

		Thread.sleep(3000);

		List<WebElement> alldates = datepicker;

		for (WebElement ele : alldates) {

			String dt = ele.getText();

			if (dt.equals(StartDate)) {

				ele.click();
				break;

			}
		}

//		action.click(departmentdrpdwn).moveToElement(departmentdrpdwn).sendKeys(ExpenseDepartment).build().perform();
//		Thread.sleep(2000);
//		if (searchabledrpdwn.getText().equals(ExpenseDepartment)) {
//			searchabledrpdwn.click();
//
//		} else {
//			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
//
//		}
		driver.findElement(By.id("ExpensifyExpenses_select_department")).click();
		selectFirstReactOption();
//		action.click(costcenterdrpdwn).moveToElement(costcenterdrpdwn).sendKeys(ExpenseCC).build().perform();
//		Thread.sleep(2000);
//		if (searchabledrpdwn.getText().equals(ExpenseCC)) {
//			searchabledrpdwn.click();
//
//		} else {
//			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
//
//		}
		driver.findElement(By.id("ExpensifyExpenses_select_costcenter")).click();
		selectFirstReactOption();
		driver.findElement(By.id("ExpensifyExpenses_select_project")).click();
		selectFirstReactOption();
		action.click(enteramt).moveToElement(enteramt).sendKeys(ExpenseAmount).build().perform();
	}

	public void Create_A_Default_Expense_With_Description(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String ExpenseAmount,
			String ExpenseDescription) throws InterruptedException {
		Actions action = new Actions(driver);
		addnew.click();
		addnewexpense.click();
		action.moveToElement(entertitle).click(entertitle).sendKeys(ExpenseTitle).perform();
		action.click(expensetypedrpdwn).moveToElement(expensetypedrpdwn).sendKeys(ExpenseType).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseType)) {
			util.waitForActionClick(searchabledrpdwn);


		} else {
			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
		}
		dateOfExpense.click();
		while (true) {

			String yr = yearpicker.getText();

			if (yr.equals(StartYear)) {

				break;

			}

			else {

				int yar = Integer.parseInt(StartYear);

				if (yar > 2026) {

					nextyear.click();
				} else if (yar < 2026) {

					previousyear.click();

				}

			}

		}

		Thread.sleep(3000);
		List<WebElement> allmonths = monthspicker;

		for (WebElement ele : allmonths) {

			String mt = ele.getText();

			// System.out.println(mt);
			if (mt.equals(StartMonth)) {

				ele.click();
				break;

			}
		}

		Thread.sleep(3000);

		List<WebElement> alldates = datepicker;

		for (WebElement ele : alldates) {

			String dt = ele.getText();

			if (dt.equals(StartDate)) {

				ele.click();
				break;

			}
		}

		action.click(departmentdrpdwn).moveToElement(departmentdrpdwn).sendKeys(ExpenseDepartment).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseDepartment)) {
			searchabledrpdwn.click();

		} else {
			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");

		}
	}
		
		public void Create_A_Single_Expense_With_All_The_Fields_Without_Project(String ExpenseTitle, String ExpenseType, String StartYear,
				String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String ExpenseAmount, String CurrencyFormat,
				String ExpenseDescription) throws InterruptedException {
			Actions action = new Actions(driver);
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			addnew.click();
			addnewexpense.click();
			wait.until(ExpectedConditions.elementToBeClickable(entertitle));
			action.moveToElement(entertitle).click(entertitle).sendKeys(ExpenseTitle).perform();
			action.click(expensetypedrpdwn).moveToElement(expensetypedrpdwn).sendKeys(ExpenseType).build().perform();
			Thread.sleep(2000);
			if (searchabledrpdwn.getText().equals(ExpenseType)) {
				searchabledrpdwn.click();

			} else {
				System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
			}
			dateOfExpense.click();
			while (true) {

				String yr = yearpicker.getText();

				if (yr.equals(StartYear)) break;

				else {

					int yar = Integer.parseInt(StartYear);

					if (yar > 2026) nextyear.click();

					else if (yar < 2026) previousyear.click();

				}

			}

			Thread.sleep(3000);
			List<WebElement> allmonths = monthspicker;

			for (WebElement ele : allmonths) {

				String mt = ele.getText();

				// System.out.println(mt);
				if (mt.equals(StartMonth)) {

					ele.click();
					break;

				}
			}

			Thread.sleep(3000);

			List<WebElement> alldates = datepicker;

			for (WebElement ele : alldates) {

				String dt = ele.getText();

				if (dt.equals(StartDate)) {

					ele.click();
					break;

				}
			}

			action.click(departmentdrpdwn).moveToElement(departmentdrpdwn).sendKeys(ExpenseDepartment).build().perform();
			Thread.sleep(2000);
			if (searchabledrpdwn.getText().equals(ExpenseDepartment)) searchabledrpdwn.click();
			
			else System.out.println("The searched ExpenseType does not exist or there is  a mismatch");

		action.click(costcenterdrpdwn).moveToElement(costcenterdrpdwn).sendKeys(ExpenseCC).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseCC)) searchabledrpdwn.click();
		
		else System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
			
		action.click(enteramt).moveToElement(enteramt).sendKeys(ExpenseAmount).build().perform();
		action.click(currencydrpdwn).moveToElement(currencydrpdwn).sendKeys(CurrencyFormat).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(CurrencyFormat)) searchabledrpdwn.click();
		
		else System.out.println("The searched CurrencyFormat does not exist or there is  a mismatch");
		
		String text = isreimbursablecheckbox.getAttribute("class");
		if (text.contains("is-checked is-enabled")) System.out.println("reimbursable Checkbox is already enabled");
		
		else isreimbursablecheckbox.click();
		
		action.click(enterdesc).moveToElement(enterdesc).sendKeys(ExpenseDescription).build().perform();
	}
		
		public void Create_A_Single_Expense_With_All_The_Fields_With_Project(String ExpenseTitle, String ExpenseType, String StartYear,
				String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC,String ExpenseProject, String ExpenseAmount, String CurrencyFormat,
				String ExpenseDescription) throws InterruptedException {
			Actions action = new Actions(driver);
			addnew.click();
			addnewexpense.click();
			action.moveToElement(entertitle).click(entertitle).sendKeys(ExpenseTitle).perform();
			action.click(expensetypedrpdwn).moveToElement(expensetypedrpdwn).sendKeys(ExpenseType).build().perform();
			Thread.sleep(2000);
			if (searchabledrpdwn.getText().equals(ExpenseType)) searchabledrpdwn.click();
			
			else System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
				
			dateOfExpense.click();
			while (true) {

				String yr = yearpicker.getText();

				if (yr.equals(StartYear)) break;


				else {

					int yar = Integer.parseInt(StartYear);

					if (yar > 2026) nextyear.click();

					else if (yar < 2026) previousyear.click();

					}

				}

			Thread.sleep(3000);
			List<WebElement> allmonths = monthspicker;

			for (WebElement ele : allmonths) {

				String mt = ele.getText();

				// System.out.println(mt);
				if (mt.equals(StartMonth)) {

					ele.click();
					break;

				}
			}

			Thread.sleep(3000);

			List<WebElement> alldates = datepicker;

			for (WebElement ele : alldates) {

				String dt = ele.getText();

				if (dt.equals(StartDate)) {

					ele.click();
					break;

				}
			}

			action.click(departmentdrpdwn).moveToElement(departmentdrpdwn).sendKeys(ExpenseDepartment).build().perform();
			Thread.sleep(2000);
			if (searchabledrpdwn.getText().equals(ExpenseDepartment)) searchabledrpdwn.click();

			else System.out.println("The searched ExpenseType does not exist or there is  a mismatch");

		action.click(costcenterdrpdwn).moveToElement(costcenterdrpdwn).sendKeys(ExpenseCC).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseCC)) {
			searchabledrpdwn.click();

		} else {
			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");

		}
		action.click(projectdrpdwn).moveToElement(projectdrpdwn).sendKeys(ExpenseProject).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseCC)) {
			searchabledrpdwn.click();

		} else {
			System.out.println("The searched Project does not exist or there is  a mismatch");

		}
		action.click(enteramt).moveToElement(enteramt).sendKeys(ExpenseAmount).build().perform();
		action.click(currencydrpdwn).moveToElement(currencydrpdwn).sendKeys(CurrencyFormat).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(CurrencyFormat)) {
			searchabledrpdwn.click();

		} else {
			System.out.println("The searched CurrencyFormat does not exist or there is  a mismatch");

		}
		
		String text = isreimbursablecheckbox.getAttribute("class");
		if (text.contains("is-checked is-enabled")) {
			System.out.println("reimbursable Checkbox is already enabled");
		} else {
			isreimbursablecheckbox.click();
		}			
		action.click(enterdesc).moveToElement(enterdesc).sendKeys(ExpenseDescription).build().perform();
	}

	public void Create_An_Expense_With_Project(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String ExpenseProject,
			String ExpenseAmount) throws InterruptedException, IOException {
		Actions action = new Actions(driver);
		addnew.click();
		addnewexpense.click();
		
		if(util.isDisplayed(projectdrpdwn)) {
			System.out.println("Project field is displayed in the Expense form");
			
		}else {
			
			System.out.println("Project field is NOT displayed in the Expense form");
			closeexpense.click();
			setpage.OpenSettingsPage();
			setpage.EnableProjectname();
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(homepagebtn));
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click()", homepagebtn);
			wait.until(ExpectedConditions.elementToBeClickable(addnew));
			addnew.click();	
			addnewexpense.click();
		}
		
		
		action.moveToElement(entertitle).click(entertitle).sendKeys(ExpenseTitle).perform();
		action.click(expensetypedrpdwn).moveToElement(expensetypedrpdwn).sendKeys(ExpenseType).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseType)) {
			searchabledrpdwn.click();

		} else {
			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
		}
		dateOfExpense.click();
		while (true) {

			String yr = yearpicker.getText();

			if (yr.equals(StartYear)) {

				break;

			}

			else {

				int yar = Integer.parseInt(StartYear);

				if (yar > 2026) {

					nextyear.click();
				} else if (yar < 2026) {

					previousyear.click();

				}

			}

		}

		Thread.sleep(3000);
		List<WebElement> allmonths = monthspicker;

		for (WebElement ele : allmonths) {

			String mt = ele.getText();

			// System.out.println(mt);
			if (mt.equals(StartMonth)) {

				ele.click();
				break;

			}
		}

		Thread.sleep(3000);

		List<WebElement> alldates = datepicker;

		for (WebElement ele : alldates) {

			String dt = ele.getText();

			if (dt.equals(StartDate)) {

				ele.click();
				break;

			}
		}

		action.click(departmentdrpdwn).moveToElement(departmentdrpdwn).sendKeys(ExpenseDepartment).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseDepartment)) {
			searchabledrpdwn.click();

		} else {
			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
			
		}
		driver.findElement(By.id("ExpensifyExpenses_select_costcenter")).click();
		selectFirstReactOption();
//		action.click(costcenterdrpdwn).moveToElement(costcenterdrpdwn).sendKeys(ExpenseCC).build().perform();
//		Thread.sleep(2000);
//		if (searchabledrpdwn.getText().equals(ExpenseCC)) {
//			searchabledrpdwn.click();
//
//		} else {
//			System.out.println("The searched Cost Center does not exist or there is  a mismatch");
//
//		}
		action.click(projectdrpdwn).moveToElement(projectdrpdwn).sendKeys(ExpenseProject).build().perform();
//		driver.findElement(By.id("ExpensifyExpenses_select_project")).click();
//		selectFirstReactOption();
//		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseProject)) {
			driver.findElement(By.id("ExpensifyExpenses_select_project")).click();
			selectFirstReactOption();

		} else {
			System.out.println("The searched Project does not exist or there is  a mismatch");
			
						
			addProjectInExpense.click();
			wait.until(ExpectedConditions.elementToBeClickable(addProjectButton)).click();
			projectOption.click();
			wait.until(ExpectedConditions.elementToBeClickable(projectNameField)).sendKeys(ExpenseProject);
			action.moveToElement(projectManagerField).click(projectManagerField).sendKeys("Isaiah Langer").build().perform();
			wait.until(ExpectedConditions.elementToBeClickable(selectProjectManager)).click();
			saveProject.click();
			util.isPopupDisplayed(popupText);
			wait.until(ExpectedConditions.elementToBeClickable(projectdrpdwn)).sendKeys(ExpenseProject);
			wait.until(ExpectedConditions.elementToBeClickable(searchabledrpdwn)).click();
		}
		action.click(enteramt).moveToElement(enteramt).sendKeys(ExpenseAmount).build().perform();
		action.click(enterdesc).moveToElement(enterdesc).sendKeys("ExpenseDescription").build().perform();

	}
	
	
	public void Create_An_Expense_with_location_without_project(String ExpenseTitle, String ExpenseType, String StartYear, String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String Location, String Amount, String Currency) throws InterruptedException {
		
		Actions action = new Actions(driver);
		addnew.click();
		addnewexpense.click();
		
		if(util.isDisplayed(enterlocation)) {
			System.out.println("Location field is displayed in the Expense form");
		}else {
			System.out.println("Location field is NOT displayed in the Expense form");
			
			closeexpense.click();
			setpage.OpenSettingsPage();
			setpage.Enable_Location();
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(homepagebtn));
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click()", homepagebtn);
			wait.until(ExpectedConditions.elementToBeClickable(addnew));
			addnew.click();	
			addnewexpense.click();
			
		}
		
		
		action.moveToElement(entertitle).click(entertitle).sendKeys(ExpenseTitle).perform();
		action.click(expensetypedrpdwn).moveToElement(expensetypedrpdwn).sendKeys(ExpenseType).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseType)) {
			searchabledrpdwn.click();

		} else {
			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
		}
		dateOfExpense.click();
		while (true) {

			String yr = yearpicker.getText();

			if (yr.equals(StartYear)) {

				break;

			}

			else {

				int yar = Integer.parseInt(StartYear);

				if (yar > 2026) {

					nextyear.click();
				} else if (yar < 2026) {

					previousyear.click();

				}

			}

		}

		Thread.sleep(3000);
		List<WebElement> allmonths = monthspicker;

		for (WebElement ele : allmonths) {

			String mt = ele.getText();

			// System.out.println(mt);
			if (mt.equals(StartMonth)) {

				ele.click();
				break;

			}
		}

		Thread.sleep(3000);

		List<WebElement> alldates = datepicker;

		for (WebElement ele : alldates) {

			String dt = ele.getText();

			if (dt.equals(StartDate)) {

				ele.click();
				break;

			}
		}

		action.click(departmentdrpdwn).moveToElement(departmentdrpdwn).sendKeys(ExpenseDepartment).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseDepartment)) {
			searchabledrpdwn.click();

		} else {
			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
			
		}

		action.click(costcenterdrpdwn).moveToElement(costcenterdrpdwn).sendKeys(ExpenseCC).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseCC)) {
			searchabledrpdwn.click();

		} else {
			System.out.println("The searched Cost Center does not exist or there is  a mismatch");

		}
		
		action.click(enterlocation).moveToElement(enterlocation).sendKeys(Location).build().perform();
		wait.until(ExpectedConditions.elementToBeClickable(searchabledrpdwn));
		if(searchabledrpdwn.getText().equals(Location)) {
			searchabledrpdwn.click();
			
		}else {
			System.out.println("The searched Location does not exist or there is  a mismatch");
		}
		
		action.click(enteramt).moveToElement(enteramt).sendKeys(Amount).build().perform();
		action.click(currencydrpdwn).moveToElement(currencydrpdwn).sendKeys(Currency).build().perform();
		wait.until(ExpectedConditions.elementToBeClickable(searchabledrpdwn));
		if (searchabledrpdwn.getText().equals(Currency)) {
			searchabledrpdwn.click();

		} else {
			System.out.println("The searched CurrencyFormat does not exist or there is  a mismatch");
		}
		
		action.click(enterdesc).moveToElement(enterdesc).sendKeys("ExpenseDescription").build().perform();
		
	}
	
	public void navigate_to_HomePage() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		if(util.isDisplayed(closeexpense)) {	
			closeexpense.click();
		}
		JavascriptExecutor js = (JavascriptExecutor) driver;
		wait.until(ExpectedConditions.elementToBeClickable(homepagebtn));
		js.executeScript("arguments[0].click()", homepagebtn);
		
	}
	
	
	public void Create_An_Expense_with_location_and_project(String ExpenseTitle, String ExpenseType, String StartYear, String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String Project, String Location, String Amount, String Currency) throws InterruptedException {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		Actions action = new Actions(driver);
		addnew.click();
		addnewexpense.click();
		
		if(util.isDisplayed(enterlocation) && util.isDisplayed(projectdrpdwn)) {
			System.out.println("Location field and Project field are displayed in the Expense form");
		} else {
			System.out.println("Location field and Project field are NOT displayed in the Expense form");
			
			closeexpense.click();
			setpage.OpenSettingsPage();
			setpage.Enable_Location();
			Thread.sleep(2000);
			setpage.EnableProjectname();
			wait.until(ExpectedConditions.elementToBeClickable(homepagebtn));
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click()", homepagebtn);
			wait.until(ExpectedConditions.elementToBeClickable(addnew));
			addnew.click();	
			addnewexpense.click();
			
		}
		
		action.moveToElement(entertitle).click(entertitle).sendKeys(ExpenseTitle).perform();
		action.click(expensetypedrpdwn).moveToElement(expensetypedrpdwn).sendKeys(ExpenseType).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseType)) {
			searchabledrpdwn.click();

		} else {
			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
		}
		dateOfExpense.click();
		while (true) {

			String yr = yearpicker.getText();

			if (yr.equals(StartYear)) {

				break;

			}

			else {

				int yar = Integer.parseInt(StartYear);

				if (yar > 2026) {

					nextyear.click();
				} else if (yar < 2026) {

					previousyear.click();

				}

			}

		}

		Thread.sleep(3000);
		List<WebElement> allmonths = monthspicker;

		for (WebElement ele : allmonths) {

			String mt = ele.getText();

			// System.out.println(mt);
			if (mt.equals(StartMonth)) {

				ele.click();
				break;

			}
		}

		Thread.sleep(3000);

		List<WebElement> alldates = datepicker;

		for (WebElement ele : alldates) {

			String dt = ele.getText();

			if (dt.equals(StartDate)) {

				ele.click();
				break;

			}
		}

		action.click(departmentdrpdwn).moveToElement(departmentdrpdwn).sendKeys(ExpenseDepartment).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseDepartment)) {
			searchabledrpdwn.click();

		} else {
			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
			
		}

		action.click(costcenterdrpdwn).moveToElement(costcenterdrpdwn).sendKeys(ExpenseCC).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseCC)) {
			searchabledrpdwn.click();

		} else {
			System.out.println("The searched Cost Center does not exist or there is  a mismatch");

		}
		
		action.click(enterlocation).moveToElement(enterlocation).sendKeys(Location).build().perform();
		wait.until(ExpectedConditions.elementToBeClickable(searchabledrpdwn));
		if(searchabledrpdwn.getText().equals(Location)) {
			searchabledrpdwn.click();
			
		}else {
			System.out.println("The searched Location does not exist or there is  a mismatch");
		}
		
		action.click(enteramt).moveToElement(enteramt).sendKeys(Amount).build().perform();
		action.click(currencydrpdwn).moveToElement(currencydrpdwn).sendKeys(Currency).build().perform();
		wait.until(ExpectedConditions.elementToBeClickable(searchabledrpdwn));
		if (searchabledrpdwn.getText().equals(Currency)) {
			searchabledrpdwn.click();

		} else {
			System.out.println("The searched CurrencyFormat does not exist or there is  a mismatch");
		}
		
		action.click(enterdesc).moveToElement(enterdesc).sendKeys("ExpenseDescription").build().perform();
		
	}
	public void Submit_Expensee(String Title) throws InterruptedException {	
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);
		js.executeScript("arguments[0].scrollIntoView(true);", submit);
		action.moveToElement(submit).click(submit).build().perform();
		 Thread.sleep(1000);
		WebElement confirmButton = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//button[contains(@class,'swal2-confirm')]")
		));

		confirmButton.click();
		Thread.sleep(5000);
		enterTextById("ExpenseHome_TextField_Title",Title);
		SoftAssert soft = new SoftAssert();
	soft.assertTrue(!isNoDataAvailablePresent(), "Expense not added");

	}
 public boolean isNoDataAvailablePresent() {
       List<WebElement> elements = driver.findElements(
               By.xpath("//div[text()='No Data Available']"));

       return !elements.isEmpty() && elements.get(0).isDisplayed();
   }
 public void enterTextById(String fieldId, String text) {
     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
     
     // Wait until the element is visible
     WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(fieldId)));
     
     // Clear any existing text
     field.clear();
     
     // Enter the text passed in
     field.sendKeys(text);
 }
 
	public void Submit_Expense() throws InterruptedException {		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);
		js.executeScript("arguments[0].scrollIntoView(true);", submit);
		action.moveToElement(submit).click(submit).build().perform();
		
		if(util.isDisplayed(popupText)) {
			util.isPopupDisplayed(popupText);
			Assert.assertTrue(popupText.getText().contains("Action completed successfully"), "The confirmation popup text is incorrect or the popup did not appear");
		}
		
		if(util.isDisplayed(confirmApprovePopup)) {
			
			if(confirmApprovePopup.getText().contains("Are you sure you want to submit this expense")) {
				
				action.moveToElement(approveConfirmButton).click().build().perform();
				util.isPopupDisplayed(popupText);
				
			}else if(popupText.getText().contains("Please add project")) {
				
				action.moveToElement(confirmbtn).click().build().perform();
			}
			
			}else {
		
				js.executeScript("arguments[0].scrollIntoView(true);", closeexpense);
				wait.until(ExpectedConditions.elementToBeClickable(closeexpense));
				action.moveToElement(closeexpense).click(closeexpense).build().perform();
				
			}
//		SoftAssert soft = new SoftAssert();
//		soft.assertTrue(scsmsg.isDisplayed(), "The saved successfully popup did not appear");
	}
	public void Submit_ForRquiredFields() throws InterruptedException {	
		SoftAssert soft = new SoftAssert();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);
		js.executeScript("arguments[0].scrollIntoView(true);", submit);
		action.moveToElement(submit).click(submit).build().perform();
		
		if(util.isDisplayed(popupText)) {
			util.isPopupDisplayed(popupText);
			soft.assertTrue(!popupText.getText().contains("Action completed successfully"), "The confirmation popup text is incorrect or the popup did not appear");
		}
		soft.assertAll();
		
//		
//		soft.assertTrue(scsmsg.isDisplayed(), "The saved successfully popup did not appear");
	}

	public void uploadFile(String filePath) throws AWTException {
		// Copy the file path to clipboard
		StringSelection stringSelection = new StringSelection(filePath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);

		// Create a Robot instance
		Robot robot = new Robot();

		// Simulate Ctrl+V (paste)
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);

		// Press Enter to confirm the file upload
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
	}

	public void Add_PNG_Attachment_To_An_Expense() throws InterruptedException, AWTException {
		uploadattachment.click();
		Thread.sleep(2000);
		uploadFile(System.getProperty("user.dir") + "\\src\\main\\java\\com\\et\\qa\\testdata\\ExpensePNGformat.png");
		Thread.sleep(4000);
	}

	public void Add_XLSX_Attachment_To_An_Expense() throws InterruptedException, AWTException {
		uploadattachment.click();
		Thread.sleep(2000);
		uploadFile(
				System.getProperty("user.dir") + "\\src\\main\\java\\com\\et\\qa\\testdata\\Expenseexcelformat.xlsx");
		Thread.sleep(4000);
	}

	public void Add_PDF_Attachment_To_An_Expense() throws InterruptedException, AWTException {
		uploadattachment.click();
		Thread.sleep(2000);
		uploadFile(
				System.getProperty("user.dir") + "\\src\\main\\java\\com\\et\\qa\\testdata\\expensePDFformat.pdf");
		Thread.sleep(4000);
	}
	public void Add_Docx_Attachment_To_An_Expense() throws InterruptedException, AWTException {
		uploadattachment.click();
		Thread.sleep(2000);
		uploadFile(
				System.getProperty("user.dir") + "\\src\\main\\java\\com\\et\\qa\\testdata\\Expensewordformat.docx");
		Thread.sleep(4000);
	}
	
	
	public void Create_A_Multiple_Expense_With_Project(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate,String EndYear,
			String EndMonth, String EndDate, String ExpenseDepartment, String ExpenseCC,String ExpenseProject, String CurrencyFormat) throws InterruptedException {
		Actions action = new Actions(driver);
		addnew.click();
		addnewexpense.click();
		multipleexpense.click();
		action.moveToElement(entertitle).click(entertitle).sendKeys(ExpenseTitle).perform();
	
		startdate.click();
		while (true) {

			String yr = yearpicker.getText();

			if (yr.equals(StartYear)) {

				break;

			}

			else {

				int yar = Integer.parseInt(StartYear);

				if (yar > 2026) {

					nextyear.click();
				} else if (yar < 2026) {

					previousyear.click();

				}

			}

		}

		Thread.sleep(3000);
		List<WebElement> allmonths = monthspicker;

		for (WebElement ele : allmonths) {

			String mt = ele.getText();

			// System.out.println(mt);
			if (mt.equals(StartMonth)) {

				ele.click();
				break;

			}
		}

		Thread.sleep(3000);

		List<WebElement> alldates = datepicker;

		for (WebElement ele : alldates) {

			String dt = ele.getText();

			if (dt.equals(StartDate)) {

				ele.click();
				break;

			}
		}
	
		enddate.click();
		while (true) {

			String yr = yearpicker.getText();

			if (yr.equals(EndYear)) {

				break;

			}

			else {

				int yar = Integer.parseInt(EndYear);

				if (yar > 2026) {

					nextyear.click();
				} else if (yar < 2026) {

					previousyear.click();

				}

			}

		}

		Thread.sleep(3000);
		List<WebElement> allmonths2 = monthspicker;

		for (WebElement ele : allmonths) {

			String mt = ele.getText();

			// System.out.println(mt);
			if (mt.equals(EndMonth)) {

				ele.click();
				break;

			}
		}

		Thread.sleep(3000);

		List<WebElement> alldates2 = datepicker;

		for (WebElement ele : alldates) {

			String dt = ele.getText();

			if (dt.equals(EndDate)) {

				ele.click();
				break;

			}
		
		}
		action.click(departmentdrpdwn).moveToElement(departmentdrpdwn).sendKeys(ExpenseDepartment).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equalsIgnoreCase(ExpenseDepartment)) {
			util.waitForActionClick(searchabledrpdwn);

		} else {
			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");

		}
//
//	action.click(costcenterdrpdwn).moveToElement(costcenterdrpdwn).sendKeys(ExpenseCC).build().perform();
//	Thread.sleep(2000);
//	if (searchabledrpdwn.getText().equalsIgnoreCase(ExpenseCC)) {
//		util.clickWhenClickable(searchabledrpdwn);
//
//	} else {
//		System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
//
//	}
//	
//	action.click(currencydrpdwn).moveToElement(currencydrpdwn).sendKeys(CurrencyFormat).build().perform();
//	Thread.sleep(2000);
//	if (searchabledrpdwn.getText().equalsIgnoreCase(CurrencyFormat)) {
//		util.clickWhenClickable(searchabledrpdwn);
//
//	} else {
//		System.out.println("The searched CurrencyFormat does not exist or there is  a mismatch");
//
//	}
	
	driver.findElement(By.id("ExpensifyMultiple_select_project")).click();
	selectFirstReactOption();
	}
	
	
	public void Add_Expense_With_Custom_Field_Text(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String ExpenseAmount, String CurrencyFormat, String CustomField,
			String ExpenseDescription) throws InterruptedException {
		
		Actions action = new Actions(driver);
		addnew.click();
		addnewexpense.click();
		action.moveToElement(entertitle).click(entertitle).sendKeys(ExpenseTitle).perform();
		action.click(expensetypedrpdwn).moveToElement(expensetypedrpdwn).sendKeys(ExpenseType).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseType)) {
			searchabledrpdwn.click();

		} else {
			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
		}
		dateOfExpense.click();
		while (true) {

			String yr = yearpicker.getText();

			if (yr.equals(StartYear)) break;

			else {

				int yar = Integer.parseInt(StartYear);

				if (yar > 2026) nextyear.click();

				else if (yar < 2026) previousyear.click();

			}

		}

		Thread.sleep(3000);
		List<WebElement> allmonths = monthspicker;

		for (WebElement ele : allmonths) {

			String mt = ele.getText();

			// System.out.println(mt);
			if (mt.equals(StartMonth)) {

				ele.click();
				break;

			}
		}

		Thread.sleep(3000);

		List<WebElement> alldates = datepicker;

		for (WebElement ele : alldates) {

			String dt = ele.getText();

			if (dt.equals(StartDate)) {

				ele.click();
				break;

			}
		}

		action.click(departmentdrpdwn).moveToElement(departmentdrpdwn).sendKeys(ExpenseDepartment).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseDepartment)) searchabledrpdwn.click();
		
		else System.out.println("The searched ExpenseType does not exist or there is  a mismatch");

	action.click(costcenterdrpdwn).moveToElement(costcenterdrpdwn).sendKeys(ExpenseCC).build().perform();
	Thread.sleep(2000);
	if (searchabledrpdwn.getText().equals(ExpenseCC)) searchabledrpdwn.click();
	
	else System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
		
	action.click(enteramt).moveToElement(enteramt).sendKeys(ExpenseAmount).build().perform();
	action.click(currencydrpdwn).moveToElement(currencydrpdwn).sendKeys(CurrencyFormat).build().perform();
	Thread.sleep(2000);
	if (searchabledrpdwn.getText().equals(CurrencyFormat)) searchabledrpdwn.click();
	
	else System.out.println("The searched CurrencyFormat does not exist or there is  a mismatch");
	
	String text = isreimbursablecheckbox.getAttribute("class");
	if (text.contains("is-checked is-enabled")) System.out.println("reimbursable Checkbox is already enabled");
	
	else isreimbursablecheckbox.click();
	
	if(util.isDisplayed(customfieldSingleLineText)) {
		customfieldSingleLineText.sendKeys(CustomField);
	} else {
		System.out.println("Custom Field is not displayed in the Expense form");
	}
	
	action.click(enterdesc).moveToElement(enterdesc).sendKeys(ExpenseDescription).build().perform();
		
		
	}
	
	
	public void Add_Expense_with_Custom_Field_Date(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String ExpenseAmount, String CurrencyFormat, String CustomFieldStartYear, String CustomFieldStartMonth, String CustomFieldStartDate,
			String ExpenseDescription) throws InterruptedException {
		
		Actions action = new Actions(driver);
		addnew.click();
		addnewexpense.click();
		action.moveToElement(entertitle).click(entertitle).sendKeys(ExpenseTitle).perform();
		action.click(expensetypedrpdwn).moveToElement(expensetypedrpdwn).sendKeys(ExpenseType).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseType)) {
			searchabledrpdwn.click();

		} else {
			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
		}
		dateOfExpense.click();
		while (true) {

			String yr = yearpicker.getText();

			if (yr.equals(StartYear)) break;

			else {

				int yar = Integer.parseInt(StartYear);

				if (yar > 2026) nextyear.click();

				else if (yar < 2026) previousyear.click();

			}

		}

		Thread.sleep(3000);
		List<WebElement> allmonths = monthspicker;

		for (WebElement ele : allmonths) {

			String mt = ele.getText();

			// System.out.println(mt);
			if (mt.equals(StartMonth)) {

				ele.click();
				break;

			}
		}

		Thread.sleep(3000);

		List<WebElement> alldates = datepicker;

		for (WebElement ele : alldates) {

			String dt = ele.getText();

			if (dt.equals(StartDate)) {

				ele.click();
				break;

			}
		}

		action.click(departmentdrpdwn).moveToElement(departmentdrpdwn).sendKeys(ExpenseDepartment).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseDepartment)) searchabledrpdwn.click();
		
		else System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
		
		
		action.click(costcenterdrpdwn).moveToElement(costcenterdrpdwn).sendKeys(ExpenseCC).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseCC)) searchabledrpdwn.click();
	
		else System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
		
		action.click(enteramt).moveToElement(enteramt).sendKeys(ExpenseAmount).build().perform();
		action.click(currencydrpdwn).moveToElement(currencydrpdwn).sendKeys(CurrencyFormat).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(CurrencyFormat)) searchabledrpdwn.click();
	
		else System.out.println("The searched CurrencyFormat does not exist or there is  a mismatch");
		String text = isreimbursablecheckbox.getAttribute("class");
		if (text.contains("is-checked is-enabled")) System.out.println("reimbursable Checkbox is already enabled");
		
		else isreimbursablecheckbox.click();
		
		customfieldDate.click();	
		while (true) {

			String yr = yearpicker.getText();

			if (yr.equals(CustomFieldStartYear)) break;

			else {

				int yar = Integer.parseInt(CustomFieldStartYear.split("-")[0]);

				if (yar > 2026) nextyear.click();

				else if (yar < 2026) previousyear.click();

			}

		}
		Thread.sleep(3000);
		List<WebElement> allmonths2 = monthspicker;
			for (WebElement ele : allmonths) {

			String mt = ele.getText();

			// System.out.println(mt);
			if (mt.equals(CustomFieldStartMonth)) {

				ele.click();
				break;

			}
		}
			Thread.sleep(3000);
			List<WebElement> alldates2 = datepicker;
			for (WebElement ele : alldates) {
				String dt = ele.getText();
				if (dt.equals(CustomFieldStartDate)) {
					ele.click();
					break;
				}
					
			}
	
		action.click(enterdesc).moveToElement(enterdesc).sendKeys(ExpenseDescription).build().perform();
		
	}
	
	
	public void Add_Expense_with_Custom_Field_Choice(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String ExpenseAmount, String CurrencyFormat, String CustomFieldOption, String ExpenseDescription) throws InterruptedException {
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);
		addnew.click();
		addnewexpense.click();
		action.moveToElement(entertitle).click(entertitle).sendKeys(ExpenseTitle).perform();
		action.click(expensetypedrpdwn).moveToElement(expensetypedrpdwn).sendKeys(ExpenseType).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseType)) {
			searchabledrpdwn.click();

		} else {
			
			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
		}
		dateOfExpense.click();
		while (true) {

			String yr = yearpicker.getText();

			if (yr.equals(StartYear)) break;

			else {

				int yar = Integer.parseInt(StartYear);

				if (yar > 2026) nextyear.click();

				else if (yar < 2026) previousyear.click();

			}

		}

		Thread.sleep(3000);
		List<WebElement> allmonths = monthspicker;

		for (WebElement ele : allmonths) {

			String mt = ele.getText();

			// System.out.println(mt);
			if (mt.equals(StartMonth)) {

				ele.click();
				break;

			}
		}

		Thread.sleep(3000);

		List<WebElement> alldates = datepicker;

		for (WebElement ele : alldates) {

			String dt = ele.getText();

			if (dt.equals(StartDate)) {

				ele.click();
				break;

			}
		}

		action.click(departmentdrpdwn).moveToElement(departmentdrpdwn).sendKeys(ExpenseDepartment).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseDepartment)) searchabledrpdwn.click();
		
		else System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
		
		action.click(costcenterdrpdwn).moveToElement(costcenterdrpdwn).sendKeys(ExpenseCC).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseCC)) searchabledrpdwn.click();
			
		else System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
		
		action.click(enteramt).moveToElement(enteramt).sendKeys(ExpenseAmount).build().perform();
		action.click(currencydrpdwn).moveToElement(currencydrpdwn).sendKeys(CurrencyFormat).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(CurrencyFormat)) searchabledrpdwn.click();
	
		else System.out.println("The searched CurrencyFormat does not exist or there is  a mismatch");
		
		List<WebElement> choices = customfieldChoice;
		for (WebElement ele : choices) {
			String choiceText = ele.getText();
			if (choiceText.equals(CustomFieldOption)) {
				ele.click();
				break;
			}
		}
	
		js.executeScript("arguments[0].scrollIntoView(true);", enterdesc);
		action.click(enterdesc).moveToElement(enterdesc).sendKeys(ExpenseDescription).build().perform();
		
}
	
	
	public void Add_Expense_with_Custom_Field_Dropdown(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String ExpenseAmount, String CurrencyFormat, String CustomFieldOption, String ExpenseDescription) throws InterruptedException {
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);
		addnew.click();
		addnewexpense.click();
		action.moveToElement(entertitle).click(entertitle).sendKeys(ExpenseTitle).perform();
		action.click(expensetypedrpdwn).moveToElement(expensetypedrpdwn).sendKeys(ExpenseType).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseType)) {
			searchabledrpdwn.click();

		} else {
			
			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
		}
		
		dateOfExpense.click();
		while (true) {

			String yr = yearpicker.getText();

			if (yr.equals(StartYear)) break;

			else {

				int yar = Integer.parseInt(StartYear);

				if (yar > 2026) nextyear.click();

				else if (yar < 2026) previousyear.click();

			}

		}

		Thread.sleep(3000);
		List<WebElement> allmonths = monthspicker;

		for (WebElement ele : allmonths) {

			String mt = ele.getText();

			// System.out.println(mt);
			if (mt.equals(StartMonth)) {

				ele.click();
				break;

			}
		}

		Thread.sleep(3000);

		List<WebElement> alldates = datepicker;

		for (WebElement ele : alldates) {

			String dt = ele.getText();

			if (dt.equals(StartDate)) {

				ele.click();
				break;

			}
		}

		action.click(departmentdrpdwn).moveToElement(departmentdrpdwn).sendKeys(ExpenseDepartment).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseDepartment)) searchabledrpdwn.click();
		
		else System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
		
		action.click(costcenterdrpdwn).moveToElement(costcenterdrpdwn).sendKeys(ExpenseCC).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseCC)) searchabledrpdwn.click();
			
		else System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
		
		action.click(enteramt).moveToElement(enteramt).sendKeys(ExpenseAmount).build().perform();
		action.click(currencydrpdwn).moveToElement(currencydrpdwn).sendKeys(CurrencyFormat).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(CurrencyFormat)) searchabledrpdwn.click();
			
		else System.out.println("The searched CurrencyFormat does not exist or there is  a mismatch");
		
		action.click(customfieldDropdown).moveToElement(customfieldDropdown).sendKeys(CustomFieldOption).build().perform();
		Thread.sleep(2000);
		
		if (searchabledrpdwn.getText().equals(CustomFieldOption)) searchabledrpdwn.click();
			
		else System.out.println("The searched Custom Field Dropdown option does not exist or there is  a mismatch");
		
		js.executeScript("arguments[0].scrollIntoView(true);", enterdesc);
		action.click(enterdesc).moveToElement(enterdesc).sendKeys(ExpenseDescription).build().perform();
		
		
		
	}
	
	
	public void Add_Expense_with_Custom_Field_User(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String ExpenseAmount, String CurrencyFormat, String CustomFieldUser, String ExpenseDescription) throws InterruptedException {
		
		Actions action = new Actions(driver);
		addnew.click();
		addnewexpense.click();
		action.moveToElement(entertitle).click(entertitle).sendKeys(ExpenseTitle).perform();
		//... Rest of the code to fill in the expense details
		
		action.click(customfieldUserField).moveToElement(customfieldUserField).sendKeys(CustomFieldUser).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(CustomFieldUser)) {
			searchabledrpdwn.click();

		} else {
			System.out.println("The searched User does not exist or there is  a mismatch");
		}
		
		action.click(enterdesc).moveToElement(enterdesc).sendKeys(ExpenseDescription).build().perform();
		
	}
	
	
	public void Create_An_Expense_with_Reimbursable(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String ExpenseAmount, String CurrencyFormat, String CustomFieldUser, String ExpenseDescription) throws InterruptedException {
		
		
		Actions action = new Actions(driver);
		addnew.click();
		addnewexpense.click();
		action.moveToElement(entertitle).click(entertitle).sendKeys(ExpenseTitle).perform();
		//... Rest of the code to fill in the expense details
		
		action.click(customfieldUserField).moveToElement(customfieldUserField).sendKeys(CustomFieldUser).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(CustomFieldUser)) {
			searchabledrpdwn.click();

		} else {
			System.out.println("The searched User does not exist or there is  a mismatch");
		}
		
		action.click(enterdesc).moveToElement(enterdesc).sendKeys(ExpenseDescription).build().perform();
		
	}


	    // Reusable method to select a date from a date picker
	  public void selectDate(WebElement datePicker, String year, String month, String day) {
    datePicker.click();

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    wait.until(ExpectedConditions.visibilityOf(yearpicker));

    int targetYear = Integer.parseInt(year.trim());
    int attempts = 0;

    while (attempts < 20) {
        String currentYearText = yearpicker.getText().trim();
        if (currentYearText.isEmpty()) {
            throw new RuntimeException("Current year text is empty - locator issue");
        }

        int currentYear = Integer.parseInt(currentYearText);
        if (currentYear == targetYear) {
            break;
        } else if (currentYear < targetYear) {
            nextyear.click();
        } else {
            previousyear.click();
        }

        // Wait for the year to update
        wait.until(d -> !yearpicker.getText().trim().equals(currentYearText));
        attempts++;
    }

    if (!yearpicker.getText().trim().equals(year.trim())) {
        throw new RuntimeException("Could not select year: " + year);
    }

    // Select month
    for (WebElement m : monthspicker) {
        if (m.getText().equals(month)) {
            m.click();
            break;
        }
    }

    // Select date
    for (WebElement d : datepicker) {
        if (d.getText().equals(day)) {
            d.click();
            break;
        }
    }
}

	    // Main method to create multiple expenses
	    public void Create_A_Multiple_Expense_With_Mandatory_Fields(
	            String ExpenseTitle,
	            String StartYear, String StartMonth, String StartDate,
	            String EndYear, String EndMonth, String EndDate,
	            String ExpenseDepartment, String ExpenseCC, String CurrencyFormat
	    ) throws InterruptedException {

	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        Actions action = new Actions(driver);

	        // Open new expense
	        addnew.click();
	        addnewexpense.click();
	        wait.until(ExpectedConditions.elementToBeClickable(multipleexpense));
	        multipleexpense.click();

	        // Enter title
	        wait.until(ExpectedConditions.elementToBeClickable(entertitle));
	        action.moveToElement(entertitle).click(entertitle).sendKeys(ExpenseTitle).perform();

	        // Select start and end dates using reusable method
	        selectDate(startdate, StartYear, StartMonth, StartDate);
	        selectDate(enddate, EndYear, EndMonth, EndDate);
	    	driver.findElement(By.id("ExpensifyMultiple_select_project")).click();
				selectFirstReactOption();
	        // Select Department
	        action.click(departmentdrpdwn).moveToElement(departmentdrpdwn).sendKeys(ExpenseDepartment).build().perform();
	        Thread.sleep(1000);
	        if (searchabledrpdwn.getText().equals(ExpenseDepartment)) {
	            searchabledrpdwn.click();
	        } else {
	            System.out.println("The searched department does not exist or there is a mismatch");
	        }

	      
	        
//	        	action.click(currencydrpdwn).moveToElement(currencydrpdwn).sendKeys(CurrencyFormat).build().perform();
//	    	Thread.sleep(2000);
//	    	if (searchabledrpdwn.getText().equals(CurrencyFormat)) {
//	    		searchabledrpdwn.click();
//	    
//	    	} else {
//	    		System.out.println("The searched CurrencyFormat does not exist or there is  a mismatch");
//	    
//	    	}
	
	    }
	
//	public void Create_A_Multiple_Expense_With_Mandatory_Fields(String ExpenseTitle, String StartYear,
//			String StartMonth, String StartDate,String EndYear,
//			String EndMonth, String EndDate, String ExpenseDepartment, String ExpenseCC, String CurrencyFormat) throws InterruptedException {
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		
//		Actions action = new Actions(driver);
//		addnew.click();
//		addnewexpense.click();
//		wait.until(ExpectedConditions.elementToBeClickable(multipleexpense));
//		multipleexpense.click();
//		wait.until(ExpectedConditions.elementToBeClickable(entertitle));
//		action.moveToElement(entertitle).click(entertitle).sendKeys(ExpenseTitle).perform();
//	
//		startdate.click();
//	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//wait.until(ExpectedConditions.visibilityOf(yearpicker));
//
//String currentYearText = yearpicker.getText().trim();
//String targetYearText = StartYear.trim();
//
//if (currentYearText.isEmpty()) {
//    throw new RuntimeException("Current year text is empty - locator issue");
//}
//
//int currentYear = Integer.parseInt(currentYearText);
//int targetYear = Integer.parseInt(targetYearText);
//
//while (currentYear != targetYear) {
//
//    if (currentYear < targetYear) {
//        nextyear.click();
//    } else {
//        previousyear.click();
//    }
//
//    wait.until(ExpectedConditions.visibilityOf(yearpicker));
//    currentYear = Integer.parseInt(yearpicker.getText().trim());
//}
//		Thread.sleep(3000);
//		List<WebElement> allmonths = monthspicker;
//
//		for (WebElement ele : allmonths) {
//
//			String mt = ele.getText();
//
//			// System.out.println(mt);
//			if (mt.equals(StartMonth)) {
//
//				ele.click();
//				break;
//
//			}
//		}
//
//		Thread.sleep(3000);
//
//		List<WebElement> alldates = datepicker;
//
//		for (WebElement ele : alldates) {
//
//			String dt = ele.getText();
//
//			if (dt.equals(StartDate)) {
//
//				ele.click();
//				break;
//
//			}
//		}
//	
//		enddate.click();
//		while (true) {
//
//			String yr = yearpicker.getText();
//
//			if (yr.equals(EndYear)) {
//
//				break;
//
//			}
//
//			else {
//
//				int yar = Integer.parseInt(EndYear);
//
//				if (yar > 2026) {
//
//					nextyear.click();
//				} else if (yar < 2026) {
//
//					previousyear.click();
//
//				}
//
//			}
//
//		}
//
//		Thread.sleep(3000);
//		List<WebElement> allmonths2 = monthspicker;
//
//		for (WebElement ele : allmonths2) {
//
//			String mt = ele.getText();
//
//			// System.out.println(mt);
//			if (mt.equals(EndMonth)) {
//
//				ele.click();
//				break;
//
//			}
//		}
//
//		Thread.sleep(3000);
//
//		List<WebElement> alldates2 = datepicker;
//
//		for (WebElement ele : alldates2) {
//
//			String dt = ele.getText();
//
//			if (dt.equals(EndDate)) {
//
//				ele.click();
//				break;
//
//			}
//		
//		}
//		action.click(departmentdrpdwn).moveToElement(departmentdrpdwn).sendKeys(ExpenseDepartment).build().perform();
//		Thread.sleep(2000);
//		if (searchabledrpdwn.getText().equals(ExpenseDepartment)) {
//			searchabledrpdwn.click();
//
//		} else {
//			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
//
//		}
//
////	action.click(costcenterdrpdwn).moveToElement(costcenterdrpdwn).sendKeys(ExpenseCC).build().perform();
////	Thread.sleep(2000);
////	if (searchabledrpdwn.getText().equals(ExpenseCC)) {
////		
////		util.waitForActionClick(searchabledrpdwn);
////
////	} else {
////		System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
////
////	}
//	
//	action.click(currencydrpdwn).moveToElement(currencydrpdwn).sendKeys(CurrencyFormat).build().perform();
//	Thread.sleep(2000);
//	if (searchabledrpdwn.getText().equals(CurrencyFormat)) {
//		searchabledrpdwn.click();
//
//	} else {
//		System.out.println("The searched CurrencyFormat does not exist or there is  a mismatch");
//
//	}
//	
//	}
	
	
	public void Add_Multiple_Expense_with_Reimbursement1(String Year1,String Month1,String Date1,String ExpenseDescription1,String ExpenseType1,String ExpenseAmount1, String reimbursement1) throws InterruptedException, AWTException {
		
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(firstmultipleexpensedate));
		firstmultipleexpensedate.click();
		while (true) {

			String yr = yearpicker.getText();

			if (yr.equals(Year1)) {

				break;

			}

			else {

				int yar = Integer.parseInt(Year1);

				if (yar > 2026) {

					nextyear.click();
				} else if (yar < 2026) {

					previousyear.click();

				}

			}

		}

		Thread.sleep(3000);
		List<WebElement> allmonths = monthspicker;

		for (WebElement ele : allmonths) {

			String mt = ele.getText();

			// System.out.println(mt);
			if (mt.equals(Month1)) {

				ele.click();
				break;

			}
		}

		Thread.sleep(3000);

		List<WebElement> alldates = datepicker;

		for (WebElement ele : alldates) {

			String dt = ele.getText();

			if (dt.equals(Date1)) {
				Actions action = new Actions(driver);
				WebElement Clickable = wait.until(ExpectedConditions.elementToBeClickable(ele));
				action.moveToElement(Clickable).click().build().perform();
				break;

			}
		
		}
		Actions action = new Actions(driver);
		wait.until(ExpectedConditions.elementToBeClickable(firstexpensedescp));
		action.click(firstexpensedescp).moveToElement(firstexpensedescp).sendKeys(ExpenseDescription1).build().perform();
		action.click(firstexpensetype).moveToElement(firstexpensetype).sendKeys(ExpenseType1).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseType1)) {
			searchabledrpdwn.click();

		} else {
			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
		}
		action.click(firstexpenseamt).moveToElement(firstexpenseamt).sendKeys(ExpenseAmount1).build().perform();
		
	

	firstexpenseattachment.click();
	action.moveToElement(attachfileconfirmation).click().build().perform();
	Thread.sleep(2000);
	uploadFile(
			System.getProperty("user.dir") + "\\src\\main\\java\\com\\et\\qa\\testdata\\expensePDFformat.pdf");
	Thread.sleep(4000);
	
	js.executeScript("arguments[0].scrollIntoView(true);", reimbursableDrpdwn);
		action.moveToElement(reimbursableDrpdwn).click(reimbursableDrpdwn).sendKeys(reimbursement1).build().perform();
		if(searchabledrpdwn.getText().equals(reimbursement1)) searchabledrpdwn.click();
					
	}
	
public void Add_Multiple_Expense_with_Reimbursement2(String Year2,String Month2,String Date2,String ExpenseDescription2,String ExpenseType2, String ExpenseAmount2, String reimbursement2) throws InterruptedException, AWTException {
		
	JavascriptExecutor js = (JavascriptExecutor) driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(secondmultipleexpensedate));
		secondmultipleexpensedate.click();
		while (true) {

			String yr = yearpicker.getText();

			if (yr.equals(Year2)) {

				break;

			}

			else {

				int yar = Integer.parseInt(Year2);

				if (yar > 2026) {

					nextyear.click();
				} else if (yar < 2026) {

					previousyear.click();

				}

			}

		}

		Thread.sleep(3000);
		List<WebElement> allmonths = monthspicker;

		for (WebElement ele : allmonths) {

			String mt = ele.getText();

			// System.out.println(mt);
			if (mt.equals(Month2)) {

				ele.click();
				break;

			}
		}

		Thread.sleep(3000);

		List<WebElement> alldates = datepicker;

		for (WebElement ele : alldates) {

			String dt = ele.getText();

			if (dt.equals(Date2)) {
				Actions action = new Actions(driver);
				WebElement Clickable = wait.until(ExpectedConditions.elementToBeClickable(ele));
				action.moveToElement(Clickable).click().build().perform();
				break;

			}
		
		}
		Actions action = new Actions(driver);
		wait.until(ExpectedConditions.elementToBeClickable(secondexpensedescp));
		action.click(secondexpensedescp).moveToElement(secondexpensedescp).sendKeys(ExpenseDescription2).build().perform();
		action.click(secondexpensetype).moveToElement(secondexpensetype).sendKeys(ExpenseType2).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseType2)) {
			searchabledrpdwn.click();

		} else {
			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
		}
		action.click(secondexpenseamt).moveToElement(secondexpenseamt).sendKeys(ExpenseAmount2).build().perform();
		
	if(util.isDisplayed(secondexpenseattachment)) {
		
		secondexpenseattachment.click();
	}
	else {
		firstexpenseattachment.click();
	}

	
	action.moveToElement(attachfileconfirmation).click().build().perform();
	Thread.sleep(2000);
	uploadFile(
			System.getProperty("user.dir") + "\\src\\main\\java\\com\\et\\qa\\testdata\\expensePDFformat.pdf");
	Thread.sleep(4000);
		js.executeScript("arguments[0].scrollIntoView(true);", reimbursableDrpdwn);
		action.moveToElement(reimbursableDrpdwn).click(reimbursableDrpdwn).sendKeys(reimbursement2).build().perform();
		if(searchabledrpdwn.getText().equals(reimbursement2)) searchabledrpdwn.click();
					
	}

public void Add_Multiple_Expense_with_Reimbursement3(String Year3,String Month3,String Date3,String ExpenseDescription3,String ExpenseType3, String ExpenseAmount3, String reimbursement3) throws InterruptedException, AWTException {
	
	JavascriptExecutor js = (JavascriptExecutor) driver;
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	wait.until(ExpectedConditions.elementToBeClickable(thirdmultipleexpensedate));
	thirdmultipleexpensedate.click();
	while (true) {

		String yr = yearpicker.getText();

		if (yr.equals(Year3)) {

			break;

		}

		else {

			int yar = Integer.parseInt(Year3);

			if (yar > 2026) {

				nextyear.click();
			} else if (yar < 2026) {

				previousyear.click();

			}

		}

	}

	Thread.sleep(3000);
	List<WebElement> allmonths = monthspicker;

	for (WebElement ele : allmonths) {

		String mt = ele.getText();

		// System.out.println(mt);
		if (mt.equals(Month3)) {

			ele.click();
			break;

		}
	}

	Thread.sleep(3000);

	List<WebElement> alldates = datepicker;

	for (WebElement ele : alldates) {

		String dt = ele.getText();

		if (dt.equals(Date3)) {
			Actions action = new Actions(driver);
			WebElement Clickable = wait.until(ExpectedConditions.elementToBeClickable(ele));
			action.moveToElement(Clickable).click().build().perform();
			break;

		}
	
	}
	Actions action = new Actions(driver);
	wait.until(ExpectedConditions.elementToBeClickable(thirdexpensedescp));
	action.click(thirdexpensedescp).moveToElement(thirdexpensedescp).sendKeys(ExpenseDescription3).build().perform();
	action.click(thirdexpensetype).moveToElement(thirdexpensetype).sendKeys(ExpenseType3).build().perform();
	Thread.sleep(2000);
	if (searchabledrpdwn.getText().equals(ExpenseType3)) {
		searchabledrpdwn.click();

	} else {
		System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
	}
	action.click(thirdexpenseamt).moveToElement(thirdexpenseamt).sendKeys(ExpenseAmount3).build().perform();

	if(util.isDisplayed(thirdexpenseattachment)) {
		
		thirdexpenseattachment.click();
	}
	else {
		
		firstexpenseattachment.click();
	}
	
	action.moveToElement(attachfileconfirmation).click().build().perform();
	Thread.sleep(2000);
	uploadFile(System.getProperty("user.dir") + "\\src\\main\\java\\com\\et\\qa\\testdata\\expensePDFformat.pdf");
	Thread.sleep(4000);

	js.executeScript("arguments[0].scrollIntoView(true);", reimbursableDrpdwn);
	action.moveToElement(reimbursableDrpdwn).click(reimbursableDrpdwn).sendKeys(reimbursement3).build().perform();
	if (searchabledrpdwn.getText().equals(reimbursement3))
		searchabledrpdwn.click();

}
	
	
	public void AddNextExpense() {
		Actions action= new Actions(driver);
		util.waitForJsScrollIntoView(addnew);
		action.moveToElement(addnew).click().build().perform();
	}
	
	public void AddMoreExpense()	{
		Actions action= new Actions(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(addmoreexpense));
        action.moveToElement(addmoreexpense).click().build().perform();
	}
	public void enterRandomExpenseAmount() {
	    // Generate a random number, for example between 100 and 1000
	    Random rand = new Random();
	    int randomAmount = rand.nextInt(901) + 100; // 100 to 1000

	    // Find the total amount field by ID
	    WebElement amountField = driver.findElement(By.id("ExpensifyMultiple_TextField_totalAmount"));

	    // Clear any existing value and enter the random number
	    amountField.clear();
	    amountField.sendKeys(String.valueOf(randomAmount));

	    System.out.println("Entered expense amount: " + randomAmount);
	}
	public void enterRandomExpenseAmountSecond() {
	    // Generate a random number, for example between 100 and 1000
	    Random rand = new Random();
	    int randomAmount = rand.nextInt(901) + 100; // 100 to 1000

	    // Find the total amount field by ID
	    WebElement amountField = driver.findElement(By.xpath("//input[@id='ExpensifyMultiple_TextField_totalAmount'])[2]"));

	    // Clear any existing value and enter the random number
	    amountField.clear();
	    amountField.sendKeys(String.valueOf(randomAmount));

	    System.out.println("Entered expense amount: " + randomAmount);
	}
	public void enterRandomExpenseDescription() {
	    // Generate a random string
	    String randomText = "ExpenseDesc_" + UUID.randomUUID().toString().substring(0, 8);

	    // Find the description field by ID
	    WebElement descriptionField = driver.findElement(By.id("ExpensifyMultiple_TextField_description"));

	    // Clear any existing text and enter the random text
	    descriptionField.clear();
	    descriptionField.sendKeys(randomText);

	    System.out.println("Entered expense description: " + randomText);
	}
	public void enterRandomExpenseDescriptionsecond() {
	    // Generate a random string
	    String randomText = "ExpenseDesc_" + UUID.randomUUID().toString().substring(0, 8);

	    // Find the description field by ID
	    WebElement descriptionField = driver.findElement(By.xpath("//div[@data-automation-key='Description'])[2]"));

	    // Clear any existing text and enter the random text
	    descriptionField.clear();
	    descriptionField.sendKeys(randomText);

	    System.out.println("Entered expense description: " + randomText);
	}
	public void Add_MultipleExpense1(String Year1,String Month1,String Date1,String ExpenseDescription1,String ExpenseType1,String ExpenseAmount1)	throws InterruptedException, AWTException{
		
		



		enterRandomExpenseDescription();
	
    	driver.findElement(By.id("ExpensifyMultiple_select_expenseType")).click();
			selectFirstReactOption();
			
			
			driver.findElement(By.id("ExpensifyMultiple_select_costcenter")).click();
			selectFirstReactOption();
            enterRandomExpenseAmount();
	        Thread.sleep(1000);
	
	}
	
	
	public void Add_MultipleExpense2(String Year2,String Month2,String Date2,String ExpenseDescription2,String ExpenseType2,String ExpenseAmount2)	throws InterruptedException, AWTException{
		

		enterRandomExpenseDescriptionsecond();
	
    	driver.findElement(By.xpath("//div[@data-automation-key='ExpenseType']//div//div[contains(@class,'control')])[2]")).click();
			selectFirstReactOption();
			
			
//			driver.findElement(By.id("ExpensifyMultiple_select_costcenter")).click();
//			selectFirstReactOption();
            enterRandomExpenseAmountSecond();
	        Thread.sleep(1000);
	
	
	}
	
	public void Add_MultipleExpense3(String Year3,String Month3,String Date3,String ExpenseDescription3,String ExpenseType3,String ExpenseAmount3)	throws InterruptedException, AWTException{
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.elementToBeClickable(thirdmultipleexpensedate));
		thirdmultipleexpensedate.click();
		while (true) {

			String yr = yearpicker.getText();

			if (yr.equals(Year3)) {

				break;

			}

			else {

				int yar = Integer.parseInt(Year3);

				if (yar > 2026) {

					nextyear.click();
				} else if (yar < 2026) {

					previousyear.click();

				}

			}

		}

		Thread.sleep(3000);
		List<WebElement> allmonths = monthspicker;

		for (WebElement ele : allmonths) {

			String mt = ele.getText();

			// System.out.println(mt);
			if (mt.equals(Month3)) {

				ele.click();
				break;

			}
		}

		Thread.sleep(3000);

		List<WebElement> alldates = datepicker;

		for (WebElement ele : alldates) {

			String dt = ele.getText();

			if (dt.equals(Date3)) {

				ele.click();
				break;

			}
		
		}
		Actions action = new Actions(driver);
		action.click(thirdexpensedescp).moveToElement(thirdexpensedescp).sendKeys(ExpenseDescription3).build().perform();
		action.click(thirdexpensetype).moveToElement(thirdexpensetype).sendKeys(ExpenseType3).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseType3)) {
			searchabledrpdwn.click();

		} else {
			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
		}
		action.click(thirdexpenseamt).moveToElement(thirdexpenseamt).sendKeys(ExpenseAmount3).build().perform();
		
	if(util.isDisplayed(thirdexpenseattachment)) {
		thirdexpenseattachment.click();
	} else if(util.isDisplayed(firstexpenseattachment)) {
		firstexpenseattachment.click();
	}

	action.moveToElement(attachfileconfirmation).click().build().perform();
	Thread.sleep(2000);
	uploadFile(
			System.getProperty("user.dir") + "\\src\\main\\java\\com\\et\\qa\\testdata\\ExpensePNGformat.png");
	Thread.sleep(4000);
	
	}
	
	public void Create_A_Distance_with_Mandatory_Fields(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String DistanceInKM,  String ExpenseAmount)
			throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		Actions action = new Actions(driver);
		addnew.click();
		addnewdistance.click();
		wait.until(ExpectedConditions.elementToBeClickable(entertitle));
		action.moveToElement(entertitle).click(entertitle).sendKeys(ExpenseTitle).perform();
		action.click(expensetypedrpdwn).moveToElement(expensetypedrpdwn).sendKeys(ExpenseType).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseType)) {
			util.waitForActionClick(searchabledrpdwn);

		} else {
			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
		}
		dateOfExpense.click();
		while (true) {

			String yr = yearpicker.getText();

			if (yr.equals(StartYear)) {

				break;

			}

			else {

				int yar = Integer.parseInt(StartYear);

				if (yar > 2026) {

					nextyear.click();
				} else if (yar < 2026) {

					previousyear.click();

				}

			}

		}

		Thread.sleep(3000);
		List<WebElement> allmonths = monthspicker;

		for (WebElement ele : allmonths) {

			String mt = ele.getText();

			// System.out.println(mt);
			if (mt.equals(StartMonth)) {

				ele.click();
				break;

			}
		}

		Thread.sleep(3000);

		List<WebElement> alldates = datepicker;

		for (WebElement ele : alldates) {

			String dt = ele.getText();

			if (dt.equals(StartDate)) {

				ele.click();
				break;

			}
		}

//		action.click(departmentdrpdwn).moveToElement(departmentdrpdwn).sendKeys(ExpenseDepartment).build().perform();
//		Thread.sleep(2000);
//		if (searchabledrpdwn.getText().equals(ExpenseDepartment)) {
//			wait.until(ExpectedConditions.elementToBeClickable(searchabledrpdwn));
//			searchabledrpdwn.click();
//
//		} else {
//			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
//
//		}
//
//		action.click(costcenterdrpdwn).moveToElement(costcenterdrpdwn).sendKeys(ExpenseCC).build().perform();
//		Thread.sleep(2000);
//		if (searchabledrpdwn.getText().equals(ExpenseCC)) {
//			wait.until(ExpectedConditions.elementToBeClickable(searchabledrpdwn));
//			searchabledrpdwn.click();
//
//		} else {
//			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
//
//		}
		
		driver.findElement(By.id("ExpensifyDistance_select_department")).click();
		selectFirstReactOption();
		Thread.sleep(2000);
		
		driver.findElement(By.id("ExpensifyDistance_select_project")).click();
		selectFirstReactOption();
		Thread.sleep(2000);

		driver.findElement(By.id("ExpensifyDistance_select_costcenter")).click();
		selectFirstReactOption();
		
		startlocation.sendKeys("Hyderabad");
		endlocation.sendKeys("Bangalore");
		
		wait.until(ExpectedConditions.elementToBeClickable(distanceinkm));
		action.click(distanceinkm).moveToElement(distanceinkm).sendKeys(DistanceInKM).build().perform();
		
		wait.until(ExpectedConditions.elementToBeClickable(distanceRate));
		action.click(distanceRate).moveToElement(distanceRate).sendKeys(ExpenseAmount).build().perform();
				
	}
	
	
	public void submit_Distance(String Tilte) throws InterruptedException {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);
		js.executeScript("arguments[0].scrollIntoView(true);", submit);
		wait.until(ExpectedConditions.elementToBeClickable(submit));
		action.moveToElement(submit).click(submit).build().perform();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("button.swal2-confirm.swal2-styled")).click();
		
		SoftAssert soft = new SoftAssert();
		soft.assertTrue(scsmsg.isDisplayed(), "The saved successfully popup did not appear");
		
	
	soft.assertAll();
		
	}
	
	public void Create_A_Distance_with_All_Fields(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String DistanceInKM,  String ExpenseAmount,
			String CurrencyFormat, String ExpenseDescription) throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		Actions action = new Actions(driver);
		addnew.click();
		addnewdistance.click();
		wait.until(ExpectedConditions.elementToBeClickable(entertitle));
		action.moveToElement(entertitle).click(entertitle).sendKeys(ExpenseTitle).perform();
		action.click(expensetypedrpdwn).moveToElement(expensetypedrpdwn).sendKeys(ExpenseType).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseType)) {
			util.waitForActionClick(searchabledrpdwn);

		} else {
			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
		}
		dateOfExpense.click();
		while (true) {

			String yr = yearpicker.getText();

			if (yr.equals(StartYear)) {

				break;

			}

			else {

				int yar = Integer.parseInt(StartYear);

				if (yar > 2026) {

					nextyear.click();
				} else if (yar < 2026) {

					previousyear.click();

				}

			}

		}

		Thread.sleep(3000);
		List<WebElement> allmonths = monthspicker;

		for (WebElement ele : allmonths) {

			String mt = ele.getText();

			// System.out.println(mt);
			if (mt.equals(StartMonth)) {

				ele.click();
				break;

			}
		}

		Thread.sleep(3000);

		List<WebElement> alldates = datepicker;

		for (WebElement ele : alldates) {

			String dt = ele.getText();

			if (dt.equals(StartDate)) {

				ele.click();
				break;

			}
		}

//		action.click(departmentdrpdwn).moveToElement(departmentdrpdwn).sendKeys(ExpenseDepartment).build().perform();
//		Thread.sleep(2000);
//		if (searchabledrpdwn.getText().equals(ExpenseDepartment)) {
//			util.waitForActionClick(searchabledrpdwn);
//
//		} else {
//			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
//			
//		}
		driver.findElement(By.id("ExpensifyDistance_select_department")).click();
		selectFirstReactOption();
		Thread.sleep(2000);
		
		driver.findElement(By.id("ExpensifyDistance_select_project")).click();
		selectFirstReactOption();
		Thread.sleep(2000);
		driver.findElement(By.id("ExpensifyDistance_select_costcenter")).click();
		selectFirstReactOption();
//		if (searchabledrpdwn.getText().equals(ExpenseCC)) {
//			util.waitForActionClick(searchabledrpdwn);
//
//		} else {
//			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
//			}
		
		startlocation.sendKeys("Hyderabad");
		endlocation.sendKeys("Bangalore");
		
		wait.until(ExpectedConditions.elementToBeClickable(distanceinkm));
		action.click(distanceinkm).moveToElement(distanceinkm).sendKeys(DistanceInKM).build().perform();
		
		wait.until(ExpectedConditions.elementToBeClickable(distanceRate));
		action.click(distanceRate).moveToElement(distanceRate).sendKeys(ExpenseAmount).build().perform();
		
		action.click(currencydrpdwn).moveToElement(currencydrpdwn).sendKeys(CurrencyFormat).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(CurrencyFormat)) {
			util.waitForActionClick(searchabledrpdwn);

		} else {
			System.out.println("The searched CurrencyFormat does not exist or there is  a mismatch");
			
		}
		
		String text = isreimbursablecheckbox.getAttribute("class");
		if (text.contains("is-checked is-enabled")) {
			System.out.println("reimbursable Checkbox is already enabled");
		} else {
			isreimbursablecheckbox.click();
		}			
		
		action.click(enterdesc).moveToElement(enterdesc).sendKeys(ExpenseDescription).build().perform();
		
		}
	
	public void Create_A_Distance_with_All_Fields_with_Project(String ExpenseTitle, String ExpenseType, String StartYear,
			String StartMonth, String StartDate, String ExpenseDepartment, String ExpenseCC, String ExpenseProject, String DistanceInKM,  String ExpenseAmount,
			String CurrencyFormat, String ExpenseDescription) throws InterruptedException {
		Actions action = new Actions(driver);
		wait.until(ExpectedConditions.elementToBeClickable(addnew));
		addnew.click();
		addnewdistance.click();
		wait.until(ExpectedConditions.elementToBeClickable(entertitle));
		action.moveToElement(entertitle).click(entertitle).sendKeys(ExpenseTitle).perform();
		action.click(expensetypedrpdwn).moveToElement(expensetypedrpdwn).sendKeys(ExpenseType).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseType)) {
			util.waitForActionClick(searchabledrpdwn);

		} else {
			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
		}
		dateOfExpense.click();
		while (true) {

			String yr = yearpicker.getText();

			if (yr.equals(StartYear)) {

				break;

			}

			else {

				int yar = Integer.parseInt(StartYear);

				if (yar > 2026) {

					nextyear.click();
				} else if (yar < 2026) {

					previousyear.click();

				}

			}			

		}
		
		Thread.sleep(3000);
		List<WebElement> allmonths = monthspicker;

		for (WebElement ele : allmonths) {

			String mt = ele.getText();

			// System.out.println(mt);
			if (mt.equals(StartMonth)) {

				ele.click();
				break;

			}
		}

		Thread.sleep(3000);

		List<WebElement> alldates = datepicker;

		for (WebElement ele : alldates) {

			String dt = ele.getText();

			if (dt.equals(StartDate)) {

				ele.click();
				break;

			}
		}
		

		action.moveToElement(projectdrpdwn).click(projectdrpdwn).sendKeys(ExpenseProject).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseProject)) {
			util.waitForActionClick(searchabledrpdwn);

		} else {
			
			addProjectInExpense.click();
			wait.until(ExpectedConditions.elementToBeClickable(addProjectButton)).click();
			projectOption.click();
			wait.until(ExpectedConditions.elementToBeClickable(projectNameField)).sendKeys(ExpenseProject);
			action.moveToElement(projectManagerField).click(projectManagerField).sendKeys("Isaiah Langer").build().perform();
			wait.until(ExpectedConditions.elementToBeClickable(selectProjectManager)).click();
			saveProject.click();
			util.isPopupDisplayed(popupText);
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(projectdrpdwn)).sendKeys(ExpenseProject);
			wait.until(ExpectedConditions.elementToBeClickable(searchabledrpdwn)).click();
		}
		
		startlocation.sendKeys("Hyderabad");
		endlocation.sendKeys("Bangalore");
		
		action.click(distanceinkm).moveToElement(distanceinkm).sendKeys(DistanceInKM).build().perform();
		action.click(distanceRate).moveToElement(distanceRate).sendKeys(ExpenseAmount).build().perform();
		action.click(currencydrpdwn).moveToElement(currencydrpdwn).sendKeys(CurrencyFormat).build().perform();
		Thread.sleep(2000);
		if (searchabledrpdwn.getText().equals(ExpenseType)) {
			util.waitForActionClick(searchabledrpdwn);

		} else {
			System.out.println("The searched ExpenseType does not exist or there is  a mismatch");
		}
		
		}
	
	
	public void Approve_the_Expense(String ExpenseTitleForApproval) {
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);
		js.executeScript("arguments[0].scrollIntoView(true);", approvaltabbtn);
		wait.until(ExpectedConditions.elementToBeClickable(approvaltabbtn));
		action.moveToElement(approvaltabbtn).click(approvaltabbtn).build().perform();
		wait.until(ExpectedConditions.elementToBeClickable(globalsearch));
		action.moveToElement(globalsearch).click(globalsearch).sendKeys(ExpenseTitleForApproval).build().perform();
		
		WebElement searchedexpense = driver.findElement(By.xpath("//button[text()='"+ExpenseTitleForApproval+"']"));
		
		wait.until(ExpectedConditions.elementToBeClickable(searchedexpense)).click();
		js.executeScript("arguments[0].scrollIntoView(true);", approveButton);
		wait.until(ExpectedConditions.elementToBeClickable(approveButton));
		action.moveToElement(approveButton).click().build().perform();
		
		if(util.isDisplayed(popupText)) {
		util.isPopupDisplayed(popupText);
		}
		
		if(util.isDisplayed(confirmApprovePopup)) {
			
				wait.until(ExpectedConditions.elementToBeClickable(approveConfirmButton));
				action.moveToElement(approveConfirmButton).click().build().perform();
				util.isPopupDisplayed(popupText);
				
			}else {
		
				wait.until(ExpectedConditions.elementToBeClickable(closeexpense));
				action.moveToElement(closeexpense).click(closeexpense).build().perform();
				
			}
		
		
	}
	
	public void Approve_Multiple_Expenses(String ExpenseTitleForApproval) {
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);
		js.executeScript("arguments[0].scrollIntoView(true);", approvaltabbtn);
		wait.until(ExpectedConditions.elementToBeClickable(approvaltabbtn));
		action.moveToElement(approvaltabbtn).click(approvaltabbtn).build().perform();
		wait.until(ExpectedConditions.elementToBeClickable(globalsearch));
		action.moveToElement(globalsearch).click().sendKeys(ExpenseTitleForApproval).build().perform();
		
		WebElement searchedexpense = driver.findElement(By.xpath("//button[text()='"+ExpenseTitleForApproval+"']"));
		
		wait.until(ExpectedConditions.elementToBeClickable(searchedexpense));
		searchedexpense.click();
		wait.until(ExpectedConditions.elementToBeClickable(approveButton));
		action.moveToElement(approveButton).click().build().perform();
		
		if(util.isDisplayed(popupText)) {
		util.isPopupDisplayed(popupText);
		}
		
		if(util.isDisplayed(confirmApprovePopup)) {
			
				wait.until(ExpectedConditions.elementToBeClickable(approveConfirmButton));
				action.moveToElement(approveConfirmButton).click().build().perform();
				util.isPopupDisplayed(popupText);
				
			}else {
		
				wait.until(ExpectedConditions.elementToBeClickable(closeexpense));
				action.moveToElement(closeexpense).click(closeexpense).build().perform();
				
			}
	}
	
	}
	
	
	
