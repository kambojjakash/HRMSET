package com.et.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class ReportsPage {

		WebDriver driver;
		waitUtils util;

		public ReportsPage(WebDriver driver) {

			this.driver = driver;
			PageFactory.initElements(driver, this);
		}
		
		public void Reports() {

			util.waitForPageToLoad(driver, reports);
			util.clickWhenClickable(reports);
		}
		
		WebElement reports = driver.findElement(By.name("Reports"));
		
		@FindBy(xpath="//div[contains(@class,'menu')]/following-sibling::div/descendant::i[@data-icon-name='Chart']")
		private WebElement reportspage;
		@FindBy(xpath="//button[@name='Project']")
		private WebElement projecttab;
		@FindBy(xpath="//input[@data-search='ProjectName']")
		private WebElement searchprojectname;
		@FindBy(xpath="//input[@data-search='ProjectManager']")
		private WebElement searchprojectmanager;
		@FindBy(xpath="//input[@data-search='Allocated Budget']")
		private WebElement searchallocatedbudget;
		@FindBy(xpath="//input[@data-search='TotalAmount']")
		private WebElement searchtotalcost;
		@FindBy(xpath="//input[@data-search='Currency']")
		private WebElement searchcurrency;
		@FindBy(xpath="//input[@data-search='CreatedOn']")
		private WebElement searchcreatedon;
		@FindBy(xpath="//label[@title='Project']/../descendant::div[contains(@class,'control')]")
		private WebElement projectfilter;
		@FindBy(xpath="//button[@name='Expense Type']")
		private WebElement expensetypetab;
		@FindBy(xpath="//input[@data-search='ExpenseType']")
		private WebElement searchexpensetype;
		@FindBy(xpath="//input[@data-search='Description']")
		private WebElement searchdescription;
		@FindBy(xpath="//label[@title='Expense Type']/../descendant::div[contains(@class,'control')]")
		private WebElement expensetypefilter;
		@FindBy(xpath="//button[@name='Cost Center']")
		private WebElement cctab;
		@FindBy(xpath="//input[@data-search='costcenter']")
		private WebElement searchcc;
		@FindBy(xpath="//input[@data-search='ExpenseType']")
		private WebElement searchcccode;
		@FindBy(xpath="//label[@title='Cost Center']/../descendant::div[contains(@class,'control')]")
		private WebElement ccfilter;
		@FindBy(xpath="//button[@name='Department']")
		private WebElement departmenttab;
		@FindBy(xpath="//input[@data-search='Department']")
		private WebElement searchdepartment;
		@FindBy(xpath="//label[@title='Department']/../descendant::div[contains(@class,'control')]")
		private WebElement depatmentfilter;
		@FindBy(xpath="//input[@role='searchbox']")
		private WebElement globalsearch;
		@FindBy(xpath="//i[@data-icon-name='AlignLeft']")
		private WebElement compactview;
		@FindBy(xpath="//i[@data-icon-name='ExcelDocument']")
		private WebElement exportreport;
		@FindBy(xpath="//i[@data-icon-name='PageListFilter']")
		private WebElement filterreports;
		@FindBy(xpath="//button[@title='Apply filters']")
		private WebElement applyfilters;
		@FindBy(xpath="//button[@title='Clear filters']")
		private WebElement clearfilters;
}
