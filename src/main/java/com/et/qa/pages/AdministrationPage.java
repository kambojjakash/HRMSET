package com.et.qa.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import com.et.qa.pages.waitUtils;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;


public class AdministrationPage {
	
	WebDriver driver;
	waitUtils util;
	SettingsPage setpage;

	public AdministrationPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
		this.util = new waitUtils(driver, Duration.ofSeconds(10));
		this.setpage = new SettingsPage(driver);
	}
	@FindBy(xpath = "//div[contains(@class,'menu')]/following-sibling::div/descendant::i[@data-icon-name='Home']")
	private WebElement moveToHome;

	public HomePage Move_To_Home() {

		moveToHome.click();

		return new HomePage(driver);

	}
	
	public void Administration() {

		driver.findElement(By.cssSelector("i[data-icon-name='GlobalNavButton']")).click();
//		util.waitForPageToLoad(driver, getAdministrationElement());
		util.waitForJsScrollIntoView(getAdministrationElement());
		util.clickWhenClickable(getAdministrationElement());
	}	
	public void OpenAdministration() throws InterruptedException {
		Thread.sleep(4000);
		driver.findElement(By.xpath("//div[@class='menuIcon']//i[@data-icon-name='GlobalNavButton']")).click();
	
//		driver.findElement(By.xpath("//button[@title='Administration']")).click();
//		driver.findElement(By.xpath("//i[@data-icon-name='PlayerSettings']")).click();
		driver.findElement(
			    By.xpath("//div[contains(@class,'menu')]/following-sibling::div/descendant::div[@name='Expense Type']")
			).click();
	}	

	public void Refresh() {

		errormsgAppears.click();
	}
	@FindBy(xpath = "//button[contains(text(),'Techni')]")
	private WebElement errormsgAppears;
	@FindBy(xpath="//i[@id='Navbar_Icon_globarNavbutton']")
	private WebElement expandsidenav;
	@FindBy(xpath="//*[@id=\"NavbarDiv31\"]/div/nav/div/div/ul/li[4]/div/button[1]")
	private WebElement administrationdrpdwn;
	@FindBy(xpath="(//button[@title='Mileage'])[2]")
	private WebElement Mileage;
	@FindBy(xpath="//button[@id='Departments_add']")
	private WebElement addVehicleModebtn;
	@FindBy(xpath="//input[@id='AddEditVehicleMode_Textfield_Name']")
	private WebElement vehiclenamtxtfield;
	@FindBy(xpath="//input[@id='AddEditVehicleMode_Textfield_Rate']")
	private WebElement vehicleratetxtfield;

	public WebElement getAdministrationElement() {
		return driver.findElement(By.name("Administration"));
	}
	
	
//												APPROVAL FLOW
	@FindBy(xpath="//div[contains(@class,'menu')]/following-sibling::div/descendant::div[@name='Approval Flow']")
	private WebElement approvalflow;
	@FindBy(xpath="//i[@data-icon-name='Add']/..//span[text()='New Approval Flow']")
	private WebElement addnewflow;
	@FindBy(xpath="//input[@placeholder='Enter Workflow Name']")
	private WebElement workflowname;
	@FindBy(xpath="//textarea[@placeholder='Enter Description']")
	private WebElement flowdesc;
	@FindBy(xpath="//div[contains(text(),'Select Project')]")
	private WebElement projectdrpdwn;
	@FindBy(xpath="//div[contains(text(),'Select Department')]")
	private WebElement deptdrpdwn;
	@FindBy(xpath="//div[contains(text(),'Select Cost Center')]")
	private WebElement ccdrpdwn;
	@FindBy(xpath="//div[contains(text(),'Select Status')]")
	private WebElement statusdrpdwn;
	@FindBy(xpath="//label[contains(@for,'Sequential')]")
	private WebElement seqtype;
	@FindBy(xpath="//label[contains(@for,'Parallel')]")
	private WebElement partype;
	@FindBy(xpath="//div[contains(@class,'is-enabled')]")
	private WebElement defaultflowtoggle;
	@FindBy(xpath="//span[text()='Save as Draft']")
	private WebElement saveasdraftbtn;
	@FindBy(xpath="//button[@title='Add  Approver(s)']")
	private WebElement addapprovers;
	@FindBy(xpath="//span[contains(text(),'Approver')]")
	private WebElement approvercheckbox;
	@FindBy(xpath="//div[contains(text(),'Select Approver(s)')]")
	private WebElement selectapprover;
	@FindBy(xpath="//span[contains(text(),'Role')]")
	private WebElement rolecheckbox;
	@FindBy(xpath="//div[contains(text(),'Select Role')]")
	private WebElement selectrole;
	@FindBy(xpath="//span[text()=\"User's Manager\"]")
	private WebElement usersmanagercheckbox;
	@FindBy(xpath="//span[text()=\"User's Manager's Manager\"]")
	private WebElement momcheckbox;
	@FindBy(xpath="//span[text()='Project Manager']")
	private WebElement projectmanagercheckbox;
	@FindBy(xpath="//input[@type='number']")
	private WebElement duedays;
	@FindBy(xpath="(//span[text()='Add'])[2]")
	private WebElement addapproversbtn;
	@FindBy(xpath="//span[text()='Cancel']")
	private WebElement cancelbtn;
	@FindBy(xpath="//span[@title='AddNextLevel']")
	private WebElement addlevel;
	@FindBy(xpath = "//button[@title='More options']//i[@data-icon-name='More']")
	private WebElement moreOptionsInWorkflow;
	@FindBy(xpath = "//button[@name='All']")
	private WebElement allOptionInWorkflow;
	@FindBy(xpath = "//button[@name='Any']")
	private WebElement anyOptionInWorkflow;
	
	public void Add_Next_Level() {
		addlevel.click();
	}
	@FindBy(xpath="//button[@name='Delete']")
	private WebElement deletelevel;
	@FindBy(xpath="//div[@aria-label='Basic Menu Example']//button")
	private WebElement editlevel;
	@FindBy(xpath="(//i[@data-icon-name='MoreVertical'])[2]")
	private WebElement editflow;
	@FindBy(xpath="//span[text()='Active']")
	private WebElement activetab;
	@FindBy(xpath="//span[text()='Inactive']")
	private WebElement inactivetab;
	@FindBy(xpath="(//span[text()='Draft'])[2]")
	private WebElement draftab;
	@FindBy(xpath = "//div[contains(@id,'listbox')]//div")
	private WebElement searchabledrpdwn;
	@FindBy(xpath="//div[@data-automation-key='WorkflowName']//span[contains(@class,'css')]")
	private WebElement getflowname;
	@FindBy(xpath="//button[text()='Confirm']")
	private WebElement confirmbtn;
	
	public void Open_Workflow() throws InterruptedException {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		Actions action = new Actions(driver);
		
		try {
			if (errormsgAppears.isDisplayed()) {

				driver.navigate().refresh();

			}
		} catch (Exception e) {

			
			try {
				// Check if sidenav is already expanded
				if (!administrationdrpdwn.isDisplayed()) {
					 wait.until(ExpectedConditions.elementToBeClickable(expandsidenav));
		                action.moveToElement(expandsidenav).click(expandsidenav).build().perform();
		                wait.until(ExpectedConditions.visibilityOf(administrationdrpdwn));
				}
				else if (expandsidenav.isDisplayed()) {
					action.moveToElement(expandsidenav).click(expandsidenav).build().perform();
					wait.until(ExpectedConditions.visibilityOf(administrationdrpdwn));
				}

			} catch (Exception ex) {
				// If administrationdrpdwn is not found, expand sidenav
				String checksidenav = administrationsidenav.getAttribute("class");

				if (checksidenav.contains("is-expanded")) {

				} else {
					action.moveToElement(administrationdrpdwn).click(administrationdrpdwn).build().perform();
					administrationdrpdwn.click();
				}
			}
		}
		// action.click(expandsidenav).moveToElement(expandsidenav).build().perform();
		if(!approvalflow.isDisplayed())	{
				wait.until(ExpectedConditions.elementToBeClickable(administrationdrpdwn));
				action.moveToElement(administrationdrpdwn).click(administrationdrpdwn).build().perform();
			}
						
			wait.until(ExpectedConditions.elementToBeClickable(approvalflow));
			action.moveToElement(approvalflow).click(approvalflow).build().perform();
		}
		
	
	
	public void Add_New_SeqFlow(String WorkflowName,String Description,String ProjectName, String DepartmentName, String CCName, String Status) throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		globalsearch.sendKeys(WorkflowName);

		try {
		    String text = getflowname.getText();
		    
		    if (text.equals(WorkflowName)) {
		        // Case 2: User already present
		        System.out.println("The Workflow = " + WorkflowName + " you want to add is already present");
		      //  return; // Exit the method
		    }
		} catch (Exception e) {
		    // Case 3: Element not found, handle accordingly
		    System.out.println("Workflow not found in search, proceeding to add.");
		    clearsearch.click();
		    addnewflow.click();
		    wait.until(ExpectedConditions.visibilityOf(workflowname));
		
        Actions action = new Actions(driver);
        wait.until(ExpectedConditions.elementToBeClickable(workflowname));
        action.moveToElement(workflowname).click(workflowname).sendKeys(WorkflowName).build().perform();
        wait.until(ExpectedConditions.elementToBeClickable(flowdesc));
        action.moveToElement(flowdesc).click(flowdesc).sendKeys(Description).build().perform();
        
        if(util.isDisplayed(projectdrpdwn)) {
        	action.click(projectdrpdwn).moveToElement(projectdrpdwn).sendKeys(ProjectName).build().perform();
        	wait.until(ExpectedConditions.visibilityOf(searchabledrpdwn));
            if (searchabledrpdwn.getText().equals(ProjectName)) {
    			searchabledrpdwn.click();
    			
    		} else {
    			System.out.println("The searched ProjectName does not exist or there is  a mismatch");
    		}
		} else {
			System.out.println("Project Dropdown is not displayed");
			
			action.moveToElement(closeapprovalpage).click(closeapprovalpage).build().perform();
			action.moveToElement(closeapprovalpage).click(closeapprovalpage).build().perform();
			setpage.Settings();
			setpage.OpenSettingsPage();
			setpage.EnableProjectname();
			Thread.sleep(3000);
			setpage.Move_To_Approval_workflow();
			addnewflow.click();
		    wait.until(ExpectedConditions.visibilityOf(workflowname));
		
        wait.until(ExpectedConditions.elementToBeClickable(workflowname));
        action.moveToElement(workflowname).click(workflowname).sendKeys(WorkflowName).build().perform();
        wait.until(ExpectedConditions.elementToBeClickable(flowdesc));
        action.moveToElement(flowdesc).click(flowdesc).sendKeys(Description).build().perform();
        action.click(projectdrpdwn).moveToElement(projectdrpdwn).sendKeys(ProjectName).build().perform();
    	wait.until(ExpectedConditions.visibilityOf(searchabledrpdwn));
        if (searchabledrpdwn.getText().equals(ProjectName)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched ProjectName does not exist or there is  a mismatch");
			
		}
			
		}
        
        wait.until(ExpectedConditions.elementToBeClickable(deptdrpdwn));
        action.click(deptdrpdwn).moveToElement(deptdrpdwn).sendKeys(DepartmentName).build().perform();
        wait.until(ExpectedConditions.visibilityOf(searchabledrpdwn));
        if (searchabledrpdwn.getText().equals(DepartmentName)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Department does not exist or there is  a mismatch");
		}
        

        action.click(deptdrpdwn).moveToElement(deptdrpdwn).sendKeys(DepartmentName).build().perform();
        wait.until(ExpectedConditions.elementToBeClickable(ccdrpdwn));
        action.click(ccdrpdwn).moveToElement(ccdrpdwn).sendKeys(CCName).build().perform();
        wait.until(ExpectedConditions.visibilityOf(searchabledrpdwn));
        if (searchabledrpdwn.getText().equals(CCName)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Cost Center does not exist or there is  a mismatch");
		}
        
        wait.until(ExpectedConditions.elementToBeClickable(statusdrpdwn));
        action.click(statusdrpdwn).moveToElement(statusdrpdwn).sendKeys(Status).build().perform();
        wait.until(ExpectedConditions.visibilityOf(searchabledrpdwn));
        if (searchabledrpdwn.getText().equals(Status)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Status does not exist or there is  a mismatch");
		}
        wait.until(ExpectedConditions.elementToBeClickable(moreOptionsInWorkflow));
     //   seqtype.click();
        action.moveToElement(moreOptionsInWorkflow).click(moreOptionsInWorkflow).build().perform();
        action.moveToElement(allOptionInWorkflow).click( allOptionInWorkflow).build().perform();
        
		}
	}
	
	
	public void Add_New_ParallelFlow(String WorkflowName,String Description,String ProjectName, String DepartmentName, String CCName, String Status) throws InterruptedException {

		globalsearch.sendKeys(WorkflowName);

		try {
		    String text = getflowname.getText();
		    
		    if (text.equals(WorkflowName)) {
		        // Case 2: User already present
		        System.out.println("The Workflow = " + WorkflowName + " you want to add is already present");
		        return; // Exit the method
		    } else {
		        // Case 1: User not present, handle accordingly
		        System.out.println("The Workflow = " + WorkflowName + " is not present, proceeding to add.");
		        clearsearch.click();
		        addnewflow.click();
		        Thread.sleep(1234);
		    }
		} catch (NoSuchElementException e) {
		    // Case 3: Element not found, handle accordingly
		    System.out.println("Workflow not found in search, proceeding to add.");
		    clearsearch.click();
		    addnewflow.click();
		    Thread.sleep(1234);
		}
        Actions action = new Actions(driver);
        action.moveToElement(workflowname).click(workflowname).sendKeys(WorkflowName).build().perform();
        action.moveToElement(flowdesc).click(flowdesc).sendKeys(Description).build().perform();
        action.click(projectdrpdwn).moveToElement(projectdrpdwn).sendKeys(ProjectName).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(ProjectName)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched ProjectName does not exist or there is  a mismatch");
		}
        action.click(deptdrpdwn).moveToElement(deptdrpdwn).sendKeys(DepartmentName).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(DepartmentName)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Department does not exist or there is  a mismatch");
		}
        action.click(ccdrpdwn).moveToElement(ccdrpdwn).sendKeys(CCName).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(CCName)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Cost Center does not exist or there is  a mismatch");
		}
        action.click(statusdrpdwn).moveToElement(statusdrpdwn).sendKeys(Status).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(Status)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Status does not exist or there is  a mismatch");
		}
        
        partype.click();
        
	}
	
	public void Save_Flow()	{
		savebtn.click();
		SoftAssert soft = new SoftAssert();
		soft.assertTrue(scsmsg.isDisplayed(), "The saved successfully popup did not appear");
		
	}
	
	public void Save_As_Draft_Flow()	{
		saveasdraftbtn.click();
		SoftAssert soft = new SoftAssert();
		soft.assertTrue(scsmsg.isDisplayed(), "The saved successfully popup did not appear");
		
	}
	
	public void Verify_Flow(String WorkflowName) {
		
		Actions action = new Actions(driver);
		action.click(globalsearch).moveToElement(globalsearch).sendKeys(WorkflowName).build().perform();
//		globalsearch.sendKeys(WorkflowName);
		String text = getflowname.getText();
		if (text.equals(WorkflowName)) {
			System.out.println("The WorkflowName = " + WorkflowName + " is added succesfully");
		}
		else	{
			System.out.println("The added WorkflowName = " + WorkflowName + " is not found");
		}
	}

	public void Add_ApproversType_Name(String ApproverName, String DueDays) throws InterruptedException {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.visibilityOf(addapprovers));
		wait.until(ExpectedConditions.elementToBeClickable(addapprovers));
		addapprovers.click();
		wait.until(ExpectedConditions.visibilityOf(approvercheckbox));
		approvercheckbox.click();
		Actions action = new Actions(driver);
		wait.until(ExpectedConditions.elementToBeClickable(selectapprover));
		action.click(selectapprover).moveToElement(selectapprover).sendKeys(ApproverName).build().perform();
        if (searchabledrpdwn.getText().equals(ApproverName)) {
        	wait.until(ExpectedConditions.elementToBeClickable(searchabledrpdwn));
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Approver does not exist or there is  a mismatch");
		}
        wait.until(ExpectedConditions.elementToBeClickable(duedays));
        action.click(duedays).moveToElement(duedays).sendKeys(DueDays).build().perform();
        wait.until(ExpectedConditions.elementToBeClickable(addapproversbtn));
        addapproversbtn.click();
		
	}
	public void Add_ApproversType_Name_Count_2(String ApproverName,String ApproverName2, String DueDays) throws InterruptedException {
		addapprovers.click();
		approvercheckbox.click();
		Actions action = new Actions(driver);
		action.click(selectapprover).moveToElement(selectapprover).sendKeys(ApproverName).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(ApproverName)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Approver does not exist or there is  a mismatch");
		}
        action.click(selectapprover).moveToElement(selectapprover).sendKeys(ApproverName2).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(ApproverName2)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Approver2 does not exist or there is  a mismatch");
		}
        action.click(duedays).moveToElement(duedays).sendKeys(DueDays).build().perform();
        addapproversbtn.click();
		
	}
	public void Add_ApproversType_Name_Count_3(String ApproverName,String ApproverName2, String ApproverName3, String DueDays) throws InterruptedException {
		addapprovers.click();
		approvercheckbox.click();
		Actions action = new Actions(driver);
		action.click(selectapprover).moveToElement(selectapprover).sendKeys(ApproverName).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(ApproverName)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Approver does not exist or there is  a mismatch");
		}
        action.click(selectapprover).moveToElement(selectapprover).sendKeys(ApproverName2).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(ApproverName2)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Approver2 does not exist or there is  a mismatch");
		}
        action.click(selectapprover).moveToElement(selectapprover).sendKeys(ApproverName3).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(ApproverName3)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Approver3 does not exist or there is  a mismatch");
		}
        action.click(duedays).moveToElement(duedays).sendKeys(DueDays).build().perform();
        addapproversbtn.click();
		
	}
	public void Add_ApproversType_Role(String Role,String DueDays) throws InterruptedException {
		addapprovers.click();
		rolecheckbox.click();
		Actions action = new Actions(driver);
		action.click(selectrole).moveToElement(selectrole).sendKeys(Role).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(Role)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Role does not exist or there is  a mismatch");
		}
        action.click(duedays).moveToElement(duedays).sendKeys(DueDays).build().perform();
        addapproversbtn.click();
	}
	public void Add_ApproversType_Role_Count2(String Role,String Role2,String DueDays) throws InterruptedException {
		addapprovers.click();
		rolecheckbox.click();
		Actions action = new Actions(driver);
		action.click(selectrole).moveToElement(selectrole).sendKeys(Role).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(Role)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Role does not exist or there is  a mismatch");
		}
        action.click(selectrole).moveToElement(selectrole).sendKeys(Role2).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(Role2)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Role2 does not exist or there is  a mismatch");
		}
        action.click(duedays).moveToElement(duedays).sendKeys(DueDays).build().perform();
        addapproversbtn.click();
	}
	public void Add_ApproversType_Role_Count3(String Role,String Role2,String Role3, String DueDays) throws InterruptedException {
		addapprovers.click();
		rolecheckbox.click();
		Actions action = new Actions(driver);
		action.click(selectrole).moveToElement(selectrole).sendKeys(Role).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(Role)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Role does not exist or there is  a mismatch");
		}
        action.click(selectrole).moveToElement(selectrole).sendKeys(Role2).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(Role2)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Role2 does not exist or there is  a mismatch");
		}
        action.click(selectrole).moveToElement(selectrole).sendKeys(Role3).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(Role3)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Role3 does not exist or there is  a mismatch");
		}
        
        action.click(duedays).moveToElement(duedays).sendKeys(DueDays).build().perform();
        addapproversbtn.click();
	}
	public void Add_ApproversType_Manager(String DueDays) throws InterruptedException {
		addapprovers.click();
		usersmanagercheckbox.click();
		duedays.click();
		duedays.sendKeys(DueDays);
		addapproversbtn.click();
		
	}
	
	public void Add_ApproversType_MOM(String DueDays) throws InterruptedException {
		addapprovers.click();
		momcheckbox.click();
		duedays.click();
		duedays.sendKeys(DueDays);
		addapproversbtn.click();
		
	}
	public void Add_ApproversType_ProjectManager(String DueDays) throws InterruptedException {
		addapprovers.click();
		projectmanagercheckbox.click();
		duedays.click();
		duedays.sendKeys(DueDays);
		addapproversbtn.click();
		
	}
	
	public void AddApproversType_Name_And_Role(String ApproverName,String Role,String DueDays) throws InterruptedException {
		addapprovers.click();
		approvercheckbox.click();
		Actions action = new Actions(driver);
		action.click(selectapprover).moveToElement(selectapprover).sendKeys(ApproverName).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(ApproverName)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Approver does not exist or there is  a mismatch");
		}

		rolecheckbox.click();
		action.click(selectrole).moveToElement(selectrole).sendKeys(Role).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(Role)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Role does not exist or there is  a mismatch");
		}
        action.click(duedays).moveToElement(duedays).sendKeys(DueDays).build().perform();
        addapproversbtn.click();
	}
	
	public void AddApproversType_Name_And_Role_And_Manager(String ApproverName,String Role,String DueDays) throws InterruptedException {
		addapprovers.click();
		approvercheckbox.click();
		Actions action = new Actions(driver);
		action.click(selectapprover).moveToElement(selectapprover).sendKeys(ApproverName).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(ApproverName)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Approver does not exist or there is  a mismatch");
		}

		rolecheckbox.click();
		action.click(selectrole).moveToElement(selectrole).sendKeys(Role).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(Role)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Role does not exist or there is  a mismatch");
		}
        usersmanagercheckbox.click();
        action.click(duedays).moveToElement(duedays).sendKeys(DueDays).build().perform();
        addapproversbtn.click();
	}
	
	public void AddApproversType_Name_And_Manager(String ApproverName,String DueDays) throws InterruptedException {
		addapprovers.click();
		approvercheckbox.click();
		Actions action = new Actions(driver);
		action.click(selectapprover).moveToElement(selectapprover).sendKeys(ApproverName).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(ApproverName)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Approver does not exist or there is  a mismatch");
		}
        action.click(duedays).moveToElement(duedays).sendKeys(DueDays).build().perform();
        usersmanagercheckbox.click();
		addapproversbtn.click();
	}
	public void AddApproversType_Role_And_Manager(String Role,String DueDays) throws InterruptedException {
		addapprovers.click();
		Actions action = new Actions(driver);
		rolecheckbox.click();
		action.click(selectrole).moveToElement(selectrole).sendKeys(Role).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(Role)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Role does not exist or there is  a mismatch");
		}
        usersmanagercheckbox.click();
        action.click(duedays).moveToElement(duedays).sendKeys(DueDays).build().perform();       
		addapproversbtn.click();
	}
	public void AddApproversType_Role_And_Manager_And_Mom(String Role,String DueDays) throws InterruptedException {
		addapprovers.click();
		Actions action = new Actions(driver);
		rolecheckbox.click();
		action.click(selectrole).moveToElement(selectrole).sendKeys(Role).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(Role)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Role does not exist or there is  a mismatch");
		}
        usersmanagercheckbox.click();
        momcheckbox.click();
        action.click(duedays).moveToElement(duedays).sendKeys(DueDays).build().perform();       
		addapproversbtn.click();
	}
	public void AddApproversType_Name_And_Mom(String ApproverName,String DueDays) throws InterruptedException {
		addapprovers.click();
		approvercheckbox.click();
		Actions action = new Actions(driver);
		action.click(selectapprover).moveToElement(selectapprover).sendKeys(ApproverName).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(ApproverName)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Approver does not exist or there is  a mismatch");
		}

        momcheckbox.click();
        action.click(duedays).moveToElement(duedays).sendKeys(DueDays).build().perform();
		addapproversbtn.click();
	}
	public void AddApproversType_Role_And_Mom(String Role,String DueDays) throws InterruptedException {
		addapprovers.click();
		Actions action = new Actions(driver);
		rolecheckbox.click();
		action.click(selectrole).moveToElement(selectrole).sendKeys(Role).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(Role)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Role does not exist or there is  a mismatch");
		}
        momcheckbox.click();
        action.click(duedays).moveToElement(duedays).sendKeys(DueDays).build().perform();       
		addapproversbtn.click();
	}
	public void Add_ApproversType_Manager_And_Mom(String DueDays) throws InterruptedException {
		addapprovers.click();
		usersmanagercheckbox.click();
		Thread.sleep(1789);
		momcheckbox.click();
		duedays.click();
		duedays.sendKeys(DueDays);
		addapproversbtn.click();
		
	}
	public void Add_ApproversType_Manager_And_ProjectManager(String DueDays) throws InterruptedException {
		addapprovers.click();
		usersmanagercheckbox.click();
		Thread.sleep(1789);
		projectmanagercheckbox.click();
		duedays.click();
		duedays.sendKeys(DueDays);
		addapproversbtn.click();
		
	}
	
	public void AddApproversType_Name_And_ProjectManager(String ApproverName,String DueDays) throws InterruptedException {
		addapprovers.click();
		approvercheckbox.click();
		Actions action = new Actions(driver);
		action.click(selectapprover).moveToElement(selectapprover).sendKeys(ApproverName).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(ApproverName)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Approver does not exist or there is  a mismatch");
		}

        projectmanagercheckbox.click();
        action.click(duedays).moveToElement(duedays).sendKeys(DueDays).build().perform();
		addapproversbtn.click();
	}
	public void AddApproversType_Role_And_ProjectManager(String Role,String DueDays) throws InterruptedException {
		addapprovers.click();
		Actions action = new Actions(driver);
		rolecheckbox.click();
		action.click(selectrole).moveToElement(selectrole).sendKeys(Role).build().perform();
        Thread.sleep(2000);
        if (searchabledrpdwn.getText().equals(Role)) {
			searchabledrpdwn.click();
			
		} else {
			System.out.println("The searched Role does not exist or there is  a mismatch");
		}
        projectmanagercheckbox.click();
        action.click(duedays).moveToElement(duedays).sendKeys(DueDays).build().perform();       
		addapproversbtn.click();
	}
	public void Add_ApproversType_Mom_And_ProjectManager(String DueDays) throws InterruptedException {
		addapprovers.click();
		momcheckbox.click();
		Thread.sleep(1789);
		projectmanagercheckbox.click();
		duedays.click();
		duedays.sendKeys(DueDays);
		addapproversbtn.click();
		
	}
//												EXPENSE TYPE
	@FindBy(xpath="//div[contains(@class,'menu')]/following-sibling::div/descendant::div[@name='Expense Type']")
	private WebElement expensetype;
	@FindBy(xpath="(//span[text()='Add'])[1]")
	private WebElement addbtn1;
	@FindBy(xpath = "(//span[text()='Add'])[2]")
	private WebElement addbtn2;
	@FindBy(xpath="(//input[@role='searchbox'])[1]")
	private WebElement globalsearch;
	@FindBy(xpath="(//i[@data-icon-name='AlignLeft'])[2]")
	private WebElement compactview;
	@FindBy(xpath="//i[@data-icon-name='ExcelDocument']")
	private WebElement exportreport;
	@FindBy(xpath="//i[@data-icon-name='Add']/following-sibling::span[text()='Expense Type']")
	private WebElement addexpensetypebtn;
	@FindBy(xpath="//span[text()='Add Bulk']")
	private WebElement addexpensetypebulkbtn;
	//@FindBy(xpath="//button[@title='More options']")
	@FindBy(xpath="//i[@data-icon-name='MoreVertical']/../..//span")
	private WebElement moreoptions;
	@FindBy(xpath="//i[@data-icon-name='Edit']//following-sibling::span[text()='Edit']")
	private WebElement edit;
	@FindBy(xpath="//i[@data-icon-name='Delete']//following-sibling::span[text()='Delete']")
	private WebElement deletexpensetype;
	@FindBy(xpath="//button[text()='Cancel']")
	private WebElement canceldeletion;
//	@FindBy(xpath="//button[text()='Confirm']")
//	private WebElement confirmbtn;
	@FindBy(xpath="//input[@placeholder='Expense Type']")
	private WebElement expensetypename;
	@FindBy(xpath="//textarea[@placeholder='Enter Description']")
	private WebElement expensetypedesc;
	@FindBy(xpath="//div[contains(@class,'is-enabled')]")
	private WebElement activetoggle;
	@FindBy(xpath="//button[@id='save']")
	private WebElement save;
	@FindBy(xpath="//span[text()='Cancel']")
	private WebElement cancel;
	@FindBy(xpath="//div[contains(text(),'Add Expense Type')]/../following-sibling::button//span//i[@data-icon-name='Cancel']")
	private WebElement closeaddexpensetype;
	@FindBy(xpath="//div[contains(text(),'Expense Type')]/../following-sibling::button//span//i[@data-icon-name='Cancel']")
	private WebElement closeexpensetype;
	@FindBy(xpath="(//button[@title='Close'])[1]")
	private WebElement closeapprovalpage;
	@FindBy(xpath="//span[text()='Update']")
	private WebElement updatebtn;
	@FindBy(xpath="//span[@id='AddEditProject_span12']")
	private WebElement updandSubProj;
	@FindBy(xpath = "//span[@id='AddEditExpensesType_span29']")
	private WebElement updandSubExp;
	@FindBy(xpath="//i[@data-icon-name='Attach']")
	private WebElement attachbulkexpense;
	@FindBy(xpath="//span[text()='Upload']")
	private WebElement uploadbulkexpense;
	@FindBy(xpath="//div[contains(text(),'Add Bulk Expense Type')]/../following-sibling::button//span//i[@data-icon-name='Cancel']")
	private WebElement closebulkexpensetype;
	@FindBy(xpath="//i[@data-icon-name='Delete']")
	private WebElement deletebulkfile;
	@FindBy(xpath = "(//div[@data-automation-key='expenseType']//span)[1]")
	private WebElement getColumn2;
	@FindBy(xpath = "//button[@id='ExpensesType_iconB_editItems']")
	private WebElement expenseedit;
	
	public void Open_ExpenseTypes() throws InterruptedException {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		try {
			if (errormsgAppears.isDisplayed()) {

				driver.navigate().refresh();

			}
		} catch (Exception e) {

			Actions action = new Actions(driver);
			
			try {
				// Check if sidenav is already expanded
				if (!administrationdrpdwn.isDisplayed()) {
					 wait.until(ExpectedConditions.elementToBeClickable(expandsidenav));
		                action.moveToElement(expandsidenav).click(expandsidenav).build().perform();
		                wait.until(ExpectedConditions.visibilityOf(administrationdrpdwn));
				}
				else if(expandsidenav.isDisplayed())	{
					action.moveToElement(expandsidenav).click(expandsidenav).build().perform();
	                wait.until(ExpectedConditions.visibilityOf(administrationdrpdwn));
				}
				
			} catch (Exception ex) {
				// If administrationdrpdwn is not found, expand sidenav
				String checksidenav = administrationsidenav.getAttribute("class");
				
				if(checksidenav.contains("is-expanded"))	{
					
					
					
				}
				else {
					action.moveToElement(administrationdrpdwn).click(administrationdrpdwn).build().perform();
					administrationdrpdwn.click();
				}
			} 
			
//			if(!expensetype.isDisplayed())	{
//				wait.until(ExpectedConditions.visibilityOf(administrationdrpdwn));
//				action.moveToElement(administrationdrpdwn).click(administrationdrpdwn).build().perform();
//			}
			
			wait.until(ExpectedConditions.elementToBeClickable(expensetype));
			action.moveToElement(expensetype).click(expensetype).build().perform();
		}
		
	}
	
	public void Add_ExpenseType(String ExpenseType,String ExpenseTypeDescription) throws InterruptedException {
		
		driver.findElement(
			    By.xpath("//div[contains(@class,'menu')]/following-sibling::div/descendant::div[@name='Expense Type']")
			).click();
		Thread.sleep(2000);
		globalsearch.sendKeys(ExpenseType);

		try {
			String text = getColumn2.getText();
			if (text.equals(ExpenseType)) {
				System.out.println("The ExpenseType = " + ExpenseType + " already exists");
				Thread.sleep(3000);
				return; // Skip the rest of the method if the project already exists.	
			} else {
		        throw new Exception("Forcing the catch block"); // Force an exception to see if the catch block works
		    }
		} catch (Exception e) {
			clearsearch.click();
			try {
				
				util.clickWhenClickable(addbtn1);
				
			}catch(Exception e2) {
				util.clickWhenClickable(addbtn2);
			}
			
		}
		addexpensetypebtn.click();
		SoftAssert soft = new SoftAssert();
		Actions action = new Actions(driver);
		action.moveToElement(expensetypename).click(expensetypename).sendKeys(ExpenseType).perform();
		action.moveToElement(expensetypedesc).click(expensetypedesc).sendKeys(ExpenseTypeDescription).perform();
		if (activetoggle.getAttribute("class").contains("is-checked is-enabled")) {
			System.out.println("Active Toggle already enabled");
		} else {
			activetoggle.click();
		}
		Thread.sleep(2222);
		savebtn.click();
		soft.assertTrue(scsmsg.isDisplayed(), "The saved successfully popup did not appear");
		soft.assertAll();
		globalsearch.sendKeys(ExpenseType);
		String text = getColumn2.getText();
		if (text.equals(ExpenseType)) {
			System.out.println("The ExpenseType = " + ExpenseType + " is added succesfully");
		}
		else	{
			System.out.println("The added ExpenseType = " + ExpenseType + " is not found");
		}


	}

	public void Edit_ExpenseType(String ExpenseType, String EditExpenseTypeName, String EditExpenseTypeDescription) throws InterruptedException {
		driver.findElement(
			    By.xpath("//div[contains(@class,'menu')]/following-sibling::div/descendant::div[@name='Expense Type']")
			).click();
//		Thread.sleep(1000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		Actions action = new Actions(driver);
		
		globalsearch.sendKeys(ExpenseType);

		try {
			wait.until(ExpectedConditions.visibilityOf(getColumn2));
			String text = getColumn2.getText();
			if (text.equalsIgnoreCase(ExpenseType)) {
				System.out.println("The ExpenseType = " + ExpenseType + " exists, proceed to edit");
				Thread.sleep(1000);
				driver.findElement(
					    By.xpath("//button[@title='More options']")
					).click();
				Thread.sleep(500);
				driver.findElement(
					    By.xpath("//span[normalize-space()='Edit']")
					).click();
				Thread.sleep(3000);
			}
		} catch (Exception e) {
			System.out.println("The ExpenseType = " + ExpenseType + " does not exist\n" +  e.getMessage());
		}

		SoftAssert soft = new SoftAssert();
		
		wait.until(ExpectedConditions.elementToBeClickable(expensetypename));
		expensetypename.click();
		expensetypename.clear();
		expensetypename.sendKeys(Keys.chord(Keys.CONTROL, "a"), EditExpenseTypeName);
		expensetypedesc.click();
		expensetypedesc.clear();
		expensetypedesc.sendKeys(Keys.chord(Keys.CONTROL, "a"), EditExpenseTypeDescription);
		updandSubExp.click();
		soft.assertTrue(scsmsg.isDisplayed(), "The saved successfully popup did not appear");
		if(util.isDisplayed(clearsearch)) {
		clearsearch.click();}
		globalsearch.sendKeys(EditExpenseTypeName);

		try {
			String text = getColumn2.getText();
			if (text.equals(EditExpenseTypeName)) {
				System.out.println("The ExpenseType = " + EditExpenseTypeName + " has been updated");
				Thread.sleep(3000);
			}
		} catch (Exception e) {
			System.out.println("The ExpenseType = " + EditExpenseTypeName + " does not exist");
		}
	}

	public void DeleteExpenseType(String EditExpenseTypeName) {
		globalsearch.sendKeys(EditExpenseTypeName);

		try {
			String text = getColumn2.getText();
			if (text.equals(EditExpenseTypeName)) {
				moreoptions.click();
				deleteproject.click();
				confirmbtn.click();
				Assert.assertTrue((scsmsg.isDisplayed()), "Saved successfully popup did not appear");
				Thread.sleep(3000);
			}
		} catch (Exception e) {
			System.out.println("The ExpenseType = " + EditExpenseTypeName + " does not exist");
		}

	}

//														PROJECTS
	@FindBy(xpath="//div[contains(@class,'menu')]/following-sibling::div/descendant::div[@name='Projects']")
	private WebElement projects;
	@FindBy(xpath="//i[@data-icon-name='Add']/following-sibling::span[text()='Project']")
	private WebElement addprojectbtn;
	@FindBy(xpath="//span[text()='Add Bulk']")
	private WebElement addbulkbtn;
	@FindBy(xpath="//i[@data-icon-name='Delete']//following-sibling::span[text()='Delete']")
	private WebElement deleteproject;
	@FindBy(xpath="//input[@placeholder='Enter Project Name']")
	private WebElement projectname;
	@FindBy(xpath="//textarea[@placeholder='Enter Project Description']")
	private WebElement projectdesc;
	@FindBy(xpath="//input[@placeholder='Enter Project Manager Name']")
	private WebElement projectmanagername;
	@FindBy(xpath="//input[@placeholder='Enter Allocated Budget']")
	private WebElement projectbudget;
	@FindBy(xpath="//div[contains(text(),'Add Project')]/../following-sibling::button//span//i[@data-icon-name='Cancel']")
	private WebElement closeaddproject;
	@FindBy(xpath="//div[text()='Projects']/../following-sibling::button//span//i[@data-icon-name='Cancel']")
	private WebElement closeprojects;
	@FindBy(xpath="//i[@data-icon-name='Attach']")
	private WebElement attachbulkproject;
	@FindBy(xpath="//span[text()='Upload']")
	private WebElement uploadbulkproject;
	@FindBy(xpath="//div[contains(text(),'Add Bulk Project')]/../following-sibling::button//span//i[@data-icon-name='Cancel']")
	private WebElement closebulkproject;
	@FindBy(xpath="//button//i[@data-icon-name='ChevronRight']")
	private WebElement pageright;
	@FindBy(xpath="//button//i[@data-icon-name='ChevronLeft']")
	private WebElement pageleft;
	@FindBy(xpath="//div[@data-automation-key='column1']//span[contains(@class,'css')]")
	private WebElement getColumn1;
	@FindBy(xpath = "(//p[contains(@class,'name')])[1]")
	private WebElement selectuser;
	@FindBy(xpath = "//span[text()='Save']")
	private WebElement savebtn;
	@FindBy(xpath = "//div[contains(text(),'successfully')]")
	private WebElement scsmsg;
	@FindBy(xpath = "//i[@data-icon-name='Clear']")
	private WebElement clearsearch;
	@FindBy(xpath = "//div[@class='CustomSweetAlertdialogTitle']")
	private WebElement popupText;
	@FindBy(xpath = "//div[@name='Administration']")
	private WebElement administrationsidenav;
	
	public void ClearSearch() {
		clearsearch.click();
	}
	
	public void Open_Projects() throws InterruptedException {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		try {
			if (errormsgAppears.isDisplayed()) {

				driver.navigate().refresh();

			}
		} catch (Exception e) {

			Actions action = new Actions(driver);
			if(util.isDisplayed(expandsidenav))	{
				action.moveToElement(expandsidenav).click(expandsidenav).build().perform();
			}
			
			String checksidenav = administrationsidenav.getAttribute("class");
			
			if(checksidenav.contains("is-expanded"))	{
				
				
				
			}
			else {
				action.moveToElement(administrationdrpdwn).click(administrationdrpdwn).build().perform();
				administrationdrpdwn.click();
			}
			
		//	action.moveToElement(administrationdrpdwn).click(administrationdrpdwn).build().perform();
			wait.until(ExpectedConditions.invisibilityOf(popupText));
			action.moveToElement(projects).click(projects).build().perform();
		}
		
	}
	
	public void Add_Projects(String ProjectName, String ProjectManager, String ProjectDescription, String ProjectBudget) throws InterruptedException {
	
		globalsearch.sendKeys(ProjectName);

		try {
			String text = getColumn1.getText();
			if (text.equals(ProjectName)) {
				System.out.println("The Project = " + ProjectName + " already exists");
				Thread.sleep(3000);
				return; // Skip the rest of the method if the project already exists.	
			} else {
		        throw new Exception("Forcing the catch block"); // Force an exception to see if the catch block works
		    }
		} catch (Exception e) {
			
			Actions action = new Actions(driver);
			util.waitForActionClick(clearsearch);			
			try {
				util.clickWhenClickable(addbtn1);
			}catch(Exception e2) {
				util.clickWhenClickable(addbtn2);
			}

		}
		addprojectbtn.click();
		SoftAssert soft = new SoftAssert();
		Actions action = new Actions(driver);
		action.moveToElement(projectname).click(projectname).sendKeys(ProjectName).perform();
		projectmanagername.click();
		Thread.sleep(1567);
		projectmanagername.sendKeys(ProjectManager);
		Thread.sleep(1567);
		selectuser.click();
		action.moveToElement(projectdesc).click(projectdesc).sendKeys(ProjectDescription).perform();
		action.moveToElement(projectbudget).click(projectbudget).sendKeys(ProjectBudget).perform();
		
		Thread.sleep(2222);
		savebtn.click();
		util.isPopupDisplayed(popupText);
		soft.assertTrue(scsmsg.isDisplayed(), "The saved successfully popup did not appear");
		soft.assertAll();
		Thread.sleep(3000);
		globalsearch.sendKeys(ProjectName);
		String text = getColumn1.getText();
		if (text.equals(ProjectName)) {
			System.out.println("The Project = " + ProjectName + " is added succesfully");
		}
		else	{
			System.out.println("The added Project = " + ProjectName + " is not found");
		}


	}

	public void Edit_Project(String ProjectName, String EditProjectName, String EditProjectManager, String EditProjectDescription, String EditProjectBudget) throws InterruptedException {
		globalsearch.sendKeys(ProjectName);

		try {
			String text = getColumn1.getText();
			if (text.equals(ProjectName)) {
				
				moreoptions.click();
				edit.click();
				Thread.sleep(3000);
			}
			else {
				System.out.println("Project is not matching");
			}
		} catch (Exception e) {
			System.out.println("The Project = " + ProjectName + " does not exist");
		}

		SoftAssert soft = new SoftAssert();
		Actions action = new Actions(driver);
		projectname.click();
		projectname.clear();
		projectname.sendKeys(Keys.chord(Keys.CONTROL, "a"), EditProjectName);
		removeuser.click();
		projectmanagername.clear();
		projectmanagername.sendKeys(EditProjectManager);
		util.clickWhenClickable(selectuser);
		projectdesc.click();
		projectdesc.clear();
		projectdesc.sendKeys(Keys.chord(Keys.CONTROL, "a"), EditProjectDescription);
		if(util.isDisplayed(projectbudget)) {
			projectbudget.click();
			projectbudget.clear();
			projectbudget.sendKeys(Keys.chord(Keys.CONTROL, "a"), EditProjectBudget);
		}
		
		updandSubProj.click();
		util.isPopupDisplayed(popupText);
		soft.assertTrue(scsmsg.isDisplayed(), "The saved successfully popup did not appear");
		Thread.sleep(3000);
		clearsearch.click();
		globalsearch.sendKeys(EditProjectName);

		try {
			String text = getColumn1.getText();
			if (text.equals(EditProjectName)) {
				System.out.println("The Project = " + EditProjectName + " has been updated");
				Thread.sleep(3000);
			}
		} catch (Exception e) {
			System.out.println("The Project = " + EditProjectName + " does not exist");
		}
	}

	public void Delete_Project(String EditProjectName) {
		globalsearch.sendKeys(EditProjectName);

		try {
			String text = getColumn1.getText();
			if (text.equals(EditProjectName)) {
				moreoptions.click();
				deleteproject.click();
				confirmbtn.click();
				Assert.assertTrue((scsmsg.isDisplayed()), "Saved successfully popup did not appear");
				Thread.sleep(3000);
			}
		} catch (Exception e) {
			System.out.println("The Project = " + EditProjectName + " does not exist");
		}

	}

	@FindBy(xpath="//button[@class='cp-remove-button']")
	private WebElement removeuser;
	
	public void Add_Mileage_For_Vehicle_Mode(String VehicleType, String MileageAmount) throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	
	    Mileage.click();
	    Thread.sleep(2000);
	    driver.findElement(By.id("Departments_addDeleteItems")).click();
	    Thread.sleep(500);
	    driver.findElement(By.id("Departments_add")).click();
	    // Click Add button
//	    wait.until(ExpectedConditions.elementToBeClickable(addbtn1)).click();
           Thread.sleep(1000);
	    // Enter Vehicle Type
	    wait.until(ExpectedConditions.visibilityOf(vehiclenamtxtfield)).clear();
	    vehiclenamtxtfield.sendKeys(VehicleType);

	    // Enter Mileage Amount
	    wait.until(ExpectedConditions.visibilityOf(vehicleratetxtfield)).clear();
	    vehicleratetxtfield.sendKeys(MileageAmount);

	    // Save
	    wait.until(ExpectedConditions.elementToBeClickable(savebtn)).click();
	}

}
