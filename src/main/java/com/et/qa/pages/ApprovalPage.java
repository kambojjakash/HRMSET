package com.et.qa.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class ApprovalPage {
	WebDriver driver;
	waitUtils util;

	public ApprovalPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
		this.util = new waitUtils(driver, Duration.ofSeconds(10));
	}
//														HOMEPAGE
	@FindBy(xpath="//div[contains(@class,'menu')]//i[@data-icon-name='GlobalNavButton']")
	private WebElement expandsidenav;
	@FindBy(xpath="//div[contains(@class,'menu')]/following-sibling::div/descendant::div[@name='Administration']")
	private WebElement administrationdrpdwn;
	@FindBy(xpath="//div[contains(@class,'menu')]/following-sibling::div/descendant::div[@name='Approval Flow']")
	private WebElement approvalflow;
	@FindBy(xpath="//div[contains(@class,'menu')]/following-sibling::div/descendant::div[@name='Mileage']")
	private WebElement Mileage;
	@FindBy(xpath="//button[@name='Active']")
	private WebElement activetab;
	@FindBy(xpath="//button[@name='Inactive']")
	private WebElement inactivetab;
	@FindBy(xpath="//button[@name='Draft']")
	private WebElement drafttab;
	@FindBy(xpath="//div[contains(@style,'right')]//input[@placeholder='Search']")
	private WebElement searchapprovalflow;
	@FindBy(xpath="//i[@data-icon-name='AlignLeft']")
	private WebElement compactview;
	@FindBy(xpath="(//i[@data-icon-name='MoreVertical'])[1]")
	private WebElement moreoptions;
	@FindBy(xpath="//i[@data-icon-name='Edit']//following-sibling::span[text()='Edit']")
	private WebElement edit;
	@FindBy(xpath="//i[@data-icon-name='CopyEdit']//following-sibling::span[text()='Clone']")
	private WebElement cloneworkflow;
	@FindBy(xpath="//i[@data-icon-name='Delete']//following-sibling::span[text()='Delete']")
	private WebElement deleteworkflow;
	@FindBy(xpath="//i[@data-icon-name='Add']/..//span[contains(text(),'New Approval Flow')]")
	private WebElement addworkflow;
//													NEW WORKFLOW
	@FindBy(xpath="//input[@placeholder='Enter Workflow Name']")
	private WebElement workflowname;
	@FindBy(xpath="//textarea[@placeholder='Enter Description']")
	private WebElement workflowdesc;
	@FindBy(xpath="//div[contains(text(),'Select Project Name')]")
	private WebElement projectdrpdwn;
	@FindBy(xpath="//div[contains(@class,'menu')]//div[contains(@id,'listbox')]//div")
	private List<WebElement> drpdwnoptions;
	@FindBy(xpath="//div[contains(text(),'Select Department')]")
	private WebElement departmentdrpdwn;
	@FindBy(xpath="//div[contains(text(),'Select Cost Center')]")
	private WebElement ccdrpdwn;
	@FindBy(xpath="//div[contains(text(),'Select Status')]")
	private WebElement statusdrpdwn;
	@FindBy(xpath="//span[contains(@id,'Sequential')]")
	private WebElement seqflow;
	@FindBy(xpath="//span[contains(@id,'Parallel')]")
	private WebElement parallelflow;
	@FindBy(xpath="//div[contains(@class,'enabled')]")
	private WebElement defaultflowtoggle;
	@FindBy(xpath="//span[@title='Add Next Level']")
	private WebElement addnextlevel;
	@FindBy(xpath="//span[contains(text(),'Save as Draft')]")
	private WebElement saveasdraft;
	@FindBy(xpath="//span[text()='Save']")
	private WebElement saveflow;
	@FindBy(xpath="//textarea[@id='ApprovalFlowMain_TextField_description']")
	private WebElement adddescription;
//													APPROVERS
	@FindBy(xpath="//button[@title=concat('Add','  ','Approver(s)')]")
	private WebElement addapprovers;
	@FindBy(xpath="//span[contains(text(),'Approver')]/preceding-sibling::div[contains(@class,'Checkbox')]")
	private WebElement selectapprovers;
	@FindBy(xpath="//div[contains(text(),'Select Approver(s)')]")
	private WebElement approverdrpdwn;
	@FindBy(xpath="//span[contains(text(),'Role')]/preceding-sibling::div[contains(@class,'Checkbox')]")
	private WebElement selectrole;
	@FindBy(xpath="//div[contains(text(),'Select Role')]")
	private WebElement roledrpdwn;
	@FindBy(xpath="//span[text()=\"User's Manager\"]/preceding-sibling::div[contains(@class,'Checkbox')]")
	private WebElement selectusersmgr;
	@FindBy(xpath="//span[text()=\"User's Manager's Manager\"]/preceding-sibling::div[contains(@class,'Checkbox')]")
	private WebElement selectusersmgrsmgr;
	@FindBy(xpath="//span[text()=\"Project Manager\"]/preceding-sibling::div[contains(@class,'Checkbox')]")
	private WebElement selectprojectmgr;
	@FindBy(xpath="//input[@type='number']")
	private WebElement duedays;
	@FindBy(xpath="//button[@id='AddEditApprovalFlow_Pribtn_Add']")
	private WebElement add;
	@FindBy(xpath="//span[text()='Cancel']")
	private WebElement cancel;
	@FindBy(xpath="//div[contains(text(),'Approver(s)')]/../following-sibling::button//span//i[@data-icon-name='Cancel']")
	private WebElement closeapproverpanel;
	@FindBy(xpath="//div[contains(text(),'New Approval Workflow')]/../following-sibling::button//span//i[@data-icon-name='Cancel']")
	private WebElement closeworkflowpanel;
//												CLONE APPROVAL WORKFLOW
	@FindBy(xpath="//label[contains(@title,'L 1')]/../following-sibling::div//button[@title='More options']")
	private WebElement l1edit;
	@FindBy(xpath="//label[contains(@title,'L 2')]/../following-sibling::div//button[@title='More options']")
	private WebElement l2edit;
	@FindBy(xpath="//button[@name='Delete']//span[text()='Delete']")
	private WebElement deletelevel;
	@FindBy(xpath="//li[@role='presentation']//button[@name='Edit']//span[text()='Edit']")
	private WebElement editlevel;
	@FindBy(xpath="//button[text()='Cancel']")
	private WebElement canceldeletion;
	@FindBy(xpath="//button[text()='Confirm']")
	private WebElement confirmdeletion;
	@FindBy(xpath="//div[text()='Action completed successfully']")
	private WebElement scsmsg;
	@FindBy(xpath="//div[@class='CustomSweetAlertdialogTitle']")
	private WebElement popupText;
//	@FindBy(xpath="")
//	private WebElement;
//	@FindBy(xpath="")
//	private WebElement;
//	@FindBy(xpath="")
//	private WebElement;
	
	
	public void Navigate_to_Approval_Flow_Page() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(expandsidenav));
		expandsidenav.click();
		wait.until(ExpectedConditions.elementToBeClickable(approvalflow));
		approvalflow.click();
		
	}
	
	public boolean Create_Approval_Workflow_without_Project_and_Location(String ApprovalFlowName, String DepartmentName, String CostCenterName) {
		
		Actions action = new Actions(driver);
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait1.until(ExpectedConditions.elementToBeClickable(searchapprovalflow));
		action.moveToElement(searchapprovalflow).click().build().perform();
		searchapprovalflow.clear();
		action.moveToElement(searchapprovalflow).sendKeys(searchapprovalflow,ApprovalFlowName).build().perform();
		
		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(3));
		
		By approvalflow = By.xpath("//*[@title='"+ApprovalFlowName+"']");
		if(util.isElementDisplayed(approvalflow)) {
			
			System.out.println("The Approval Workflow with name "+ApprovalFlowName+" is already present");
			
			return true;
			}
			add_approval_workflow(ApprovalFlowName, "Automation Test Approval Flow", "", DepartmentName, CostCenterName, "Active");
			
			
			return false;
		
	}
	
	public void add_approval_workflow(String ApprovalFlowName, String Description, String ProjectName, String DepartmentName, String CostCenterName, String Status) {
		
		Actions action = new Actions(driver);
		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(4));
			
			wait2.until(ExpectedConditions.elementToBeClickable(addworkflow));
			addworkflow.click();
			wait2.until(ExpectedConditions.elementToBeClickable(workflowname));
			workflowname.clear();
			workflowname.sendKeys(ApprovalFlowName);
			wait2.until(ExpectedConditions.elementToBeClickable(adddescription));
			adddescription.clear();
			adddescription.sendKeys("Automation Test Approval Flow");
			wait2.until(ExpectedConditions.elementToBeClickable(departmentdrpdwn));
			action.moveToElement(departmentdrpdwn).sendKeys(departmentdrpdwn, DepartmentName).build().perform();
			for(WebElement option : drpdwnoptions) {
				if(option.getText().equals(DepartmentName)) {
					option.click();
					break;
				}
			}
			
//			wait2.until(ExpectedConditions.elementToBeClickable(ccdrpdwn));
//			
//			action.moveToElement(ccdrpdwn).sendKeys(ccdrpdwn, CostCenterName).build().perform();
//			
//			for(WebElement option : drpdwnoptions) {
//				if(option.getText().equals(CostCenterName)) {
//					option.click();
//					break;
//				}
//			}
			
			wait2.until(ExpectedConditions.elementToBeClickable(statusdrpdwn));
			action.moveToElement(statusdrpdwn).sendKeys(statusdrpdwn, "Active").build().perform();
			for(WebElement option : drpdwnoptions) {
				if(option.getText().equals("Active")) {
					option.click();
					break;
				}
			}
						
		}
	
	public void selectusersmgr() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(selectusersmgr));
		selectusersmgr.click();
		
	}
	
	public void selectprojectmgr() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(selectprojectmgr));
		selectprojectmgr.click();
		
	}
	
	public void selectusersmgrsmgr() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(selectusersmgrsmgr));
		selectusersmgrsmgr.click();
		
	}
	
	public void addApproverByName(String ApproverName) {
		
		Actions action = new Actions(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(addapprovers));
		action.moveToElement(addapprovers).click().build().perform();
		
		wait.until(ExpectedConditions.elementToBeClickable(selectapprovers));
		action.moveToElement(selectapprovers).click().build().perform();
		
		wait.until(ExpectedConditions.elementToBeClickable(approverdrpdwn));
		action.moveToElement(approverdrpdwn).click().build().perform();
		action.moveToElement(approverdrpdwn).sendKeys(approverdrpdwn,ApproverName).build().perform();
		
		for(WebElement option : drpdwnoptions) {
			if(option.getText().equals(ApproverName)) {
				option.click();
				break;
			}
		}
		
		wait.until(ExpectedConditions.elementToBeClickable(add));
		action.moveToElement(add).click(add).build().perform();
		
	}
	
	public void addApproverByRole(String roleName) {
		
		Actions action = new Actions(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(addapprovers));
		action.moveToElement(addapprovers).click().build().perform();
		
		wait.until(ExpectedConditions.elementToBeClickable(selectrole));
		action.moveToElement(selectrole).click().build().perform();
		
		wait.until(ExpectedConditions.elementToBeClickable(roledrpdwn));
		action.moveToElement(roledrpdwn).click().sendKeys(roledrpdwn, roleName).build().perform();
		
		for(WebElement option : drpdwnoptions) {
			if(option.getText().equals(roleName)) {
				option.click();
				break;
			}
		}
		
		wait.until(ExpectedConditions.elementToBeClickable(add));
		action.moveToElement(add).click(add).build().perform();
		
	}

	public void Save_Flow() {
//		Actions action = new Actions(driver);
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.elementToBeClickable(saveflow));
//		wait.until(ExpectedConditions.invisibilityOf(add));
//		action.moveToElement(saveflow).click(saveflow).build().perform();
		driver.findElement(By.id("ApprovalFlowMain_span32")).click();
		util.isPopupDisplayed(popupText);
		
	}
	
	public void addAllUsersManagersAsApprovers() {
		
		Actions action = new Actions(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.elementToBeClickable(addapprovers));
		action.moveToElement(addapprovers).click().build().perform();
		
		wait.until(ExpectedConditions.elementToBeClickable(selectusersmgr));
		action.moveToElement(selectusersmgr).click().build().perform();
		
		wait.until(ExpectedConditions.elementToBeClickable(add));
		action.moveToElement(add).click(add).build().perform();
		
	}	
	
	public void addAllUsersManagersManagerApprovers() {
		
		
		Actions action = new Actions(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.elementToBeClickable(addapprovers));
		action.moveToElement(addapprovers).click().build().perform();
		
		wait.until(ExpectedConditions.elementToBeClickable(selectusersmgrsmgr));
		action.moveToElement(selectusersmgrsmgr).click().build().perform();
		
		wait.until(ExpectedConditions.elementToBeClickable(add));
		action.moveToElement(add).click(add).build().perform();
		
	}
	
	
	public void add_Next_Level() {
		Actions action = new Actions(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(addnextlevel));
		action.moveToElement(addnextlevel).click(addnextlevel).build().perform();
		
	}
	
	public void Create_Approval_Workflow_with_Project_and_Location(String Workflowname, String Project, String Location, String Department, String CostCenter) {
		
		Actions action = new Actions(driver);
		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(4));
			
			wait2.until(ExpectedConditions.elementToBeClickable(addworkflow));
			addworkflow.click();
			wait2.until(ExpectedConditions.elementToBeClickable(workflowname));
			workflowname.clear();
			workflowname.sendKeys(Workflowname);
			wait2.until(ExpectedConditions.elementToBeClickable(adddescription));
			adddescription.clear();
			adddescription.sendKeys("Automation Test Approval Flow");
			wait2.until(ExpectedConditions.elementToBeClickable(projectdrpdwn));
			action.moveToElement(projectdrpdwn).sendKeys(projectdrpdwn, Project).build().perform();
			for(WebElement option : drpdwnoptions) {
				if(option.getText().equals(Project)) {
					option.click();
					break;
				}
			}
			
			wait2.until(ExpectedConditions.elementToBeClickable(departmentdrpdwn));
			action.moveToElement(departmentdrpdwn).sendKeys(departmentdrpdwn, Department).build().perform();
			for(WebElement option : drpdwnoptions) {
				if(option.getText().equals(Department)) {
					option.click();
					break;
				}
			}
			
			wait2.until(ExpectedConditions.elementToBeClickable(ccdrpdwn));
			
			action.moveToElement(ccdrpdwn).sendKeys(ccdrpdwn, CostCenter).build().perform();
			
			for(WebElement option : drpdwnoptions) {
				if(option.getText().equals(CostCenter)) {
					option.click();
					break;
				}
			}
			
			wait2.until(ExpectedConditions.elementToBeClickable(statusdrpdwn));
			action.moveToElement(statusdrpdwn).sendKeys(statusdrpdwn, "Active").build().perform();
			for(WebElement option : drpdwnoptions) {
				if(option.getText().equals("Active")) {
					option.click();
					break;
				}
			}		
		
	}
	
	
	
}

