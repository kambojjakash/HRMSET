package com.et.qa.pages;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class SettingsPage {

	WebDriver driver;
	waitUtils util;
	
	public SettingsPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
		this.util = new waitUtils(driver, Duration.ofSeconds(10));
	}

	@FindBy(xpath = "//div[contains(@class,'menu')]/following-sibling::div/descendant::i[@data-icon-name='Home']")
	private WebElement moveToHome;

	public HomePage Move_To_Home() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(moveToHome));
		moveToHome.click();
		return new HomePage(driver);

	}
	
	public AdministrationPage Move_To_Approval_workflow() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(expandsidenav));
		expandsidenav.click();
		wait.until(ExpectedConditions.elementToBeClickable(administrationdrpdwn));
		administrationdrpdwn.click();
		wait.until(ExpectedConditions.elementToBeClickable(approvalflow));
		approvalflow.click();
		return new AdministrationPage(driver);

	}
	
	
	public AdministrationPage Move_To_Administration() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(expandsidenav));
		expandsidenav.click();
		wait.until(ExpectedConditions.elementToBeClickable(administrationdrpdwn));
		administrationdrpdwn.click();
		return new AdministrationPage(driver);

	}

	public void Refresh() {

		errormsgAppears.click();
	}

//	public void OpenSettingsPage() {
//
//		try {
//			if (errormsgAppears.isDisplayed()) {
//
//				driver.navigate().refresh();
//
//			}
//		} catch (Exception e) {
//
//			Actions action = new Actions(driver);
//			action.click(opensettings).moveToElement(opensettings).build().perform();
//		}
//	}
	
	public void Settings() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		util.waitForPageToLoad(driver, SettingsButton);
		if(util.isDisplayed(closeButton)) {
			closeButton.click();
		}
		js.executeScript("arguments[0].scrollIntoView(true);", SettingsButton);
		wait.until(ExpectedConditions.elementToBeClickable(SettingsButton));
		SettingsButton.click();
		
	}
	
	public void OpenSettingsPage() {
	    try {
	        if (errormsgAppears.isDisplayed()) {
	            driver.navigate().refresh();
	        }
	    } catch (Exception e) {
	        try {
	            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	            WebElement settingsLink = wait.until(ExpectedConditions.visibilityOf(opensettings));

	            // Scroll into view if necessary
	            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", settingsLink);

	            // Click using Actions
	            Actions action = new Actions(driver);
	            action.click(settingsLink).build().perform();
	        } catch (Exception ex) {
	            System.out.println("Error clicking on Settings: " + ex.getMessage());
	        }
	    }
	}


//	WebElement SettingsButton = driver.findElement(By.name("Settings"));
	
	@FindBy(xpath = "(//div[@name='Settings'])[2]")
	private WebElement SettingsButton;
	
	@FindBy(xpath = "//div[contains(@class,'menu')]/following-sibling::div/descendant::div[@name='Settings']")
	private WebElement opensettings;
	@FindBy(xpath = "//button[contains(text(),'Techni')]")
	private WebElement errormsgAppears;
//														GENERAL SETTINGS
	@FindBy(xpath = "//i[@data-icon-name='Color']")
	private WebElement theme;
	@FindBy(xpath = "//div[contains(@class,'is-enabled') and @title='Dark Mode']")
	private WebElement darkmode;
	@FindBy(xpath = "//div[contains(@class,'is-enabled') and @title='Light Mode']")
	private WebElement lightmode;
	@FindBy(xpath = "//div[contains(@class,'is-enabled') and @title='Site Theme']")
	private WebElement sitetheme;
	@FindBy(xpath = "//span[text()='Save']")
	private WebElement savebtn;
	@FindBy(xpath = "//div[contains(text(),'successfully')]")
	private WebElement scsmsg;
	@FindBy(xpath = "//i[@data-icon-name='Cancel']")
	private WebElement closeButton;
	@FindBy(xpath = "//span[text()='Display Location']")
	private WebElement displaylocation;
	@FindBy(xpath = "//i[@data-icon-name='Location']")
	private WebElement enableLocation;
	@FindBy(xpath = "//label[@title='Location']/..//following-sibling::div//button")
	private WebElement locationToggle;
	@FindBy(xpath = "(//button[@title='Projects'])[2]")
	private WebElement projectButton;
	
//	    											Admininstration Approval Flow
	@FindBy(xpath="//div[contains(@class,'menu')]//i[@data-icon-name='GlobalNavButton']")
	private WebElement expandsidenav;
	@FindBy(xpath="//div[contains(@class,'menu')]/following-sibling::div/descendant::div[@name='Administration']")
	private WebElement administrationdrpdwn;
	@FindBy(xpath="//div[contains(@class,'menu')]/following-sibling::div/descendant::div[@name='Approval Flow']")
	private WebElement approvalflow;
	@FindBy(xpath="//button[text()='Confirm']")
	private WebElement approveyes;
	@FindBy(xpath="//button[text()='Cancel']")
	private WebElement approveno;
	
	public void SaveSetting() {
		savebtn.click();
	}

	public void DarkTheme() {
		theme.click();
		SoftAssert soft = new SoftAssert();
		String text = darkmode.getAttribute("class");
		if (text.contains("is-checked is-enabled")) {
			System.out.println("Checkbox is already enabled");
		} else {
			darkmode.click();
			savebtn.click();
			soft.assertTrue(scsmsg.isDisplayed(), text);

		}

	}

	public void LightTheme() {
		theme.click();
		SoftAssert soft = new SoftAssert();
		String text = lightmode.getAttribute("class");
		if (text.contains("is-checked is-enabled")) {
			System.out.println("Checkbox is already enabled");
		} else {
			lightmode.click();
			savebtn.click();
			soft.assertTrue(scsmsg.isDisplayed(), text);

		}

	}

	public void SiteTheme() {
		theme.click();
		SoftAssert soft = new SoftAssert();
		String text = sitetheme.getAttribute("class");
		if (text.contains("is-checked is-enabled")) {
			System.out.println("Checkbox is already enabled");
		} else {
			sitetheme.click();
			savebtn.click();
			soft.assertTrue(scsmsg.isDisplayed(), "Saved popup is not displayed");

		}

	}

	@FindBy(xpath = "//span[text()='Date Format']")
	private WebElement dateformat;
	@FindBy(xpath = "//span[contains(@id,'Dropdown')]")
	private WebElement selectdatedrpdwn;
	@FindBy(xpath = "//div[@role='listbox']//button")
	private List<WebElement> nonsearchabledrpdwn;

	public void SelectDateFormat(String DateFormat) {
		dateformat.click();
		selectdatedrpdwn.click();
		SoftAssert soft = new SoftAssert();
		List<WebElement> list7 = nonsearchabledrpdwn;
		for (int i = 0; i < list7.size(); i++) {

			if (list7.get(i).getAttribute("title").equals(DateFormat)) {

				list7.get(i).click();
				break;
			}
		}
		savebtn.click();
		soft.assertTrue(scsmsg.isDisplayed(), "Saved popup is not displayed");
		;
	}

	@FindBy(xpath = "//button[@aria-label='Close']")
	private WebElement close;
	@FindBy(xpath = "//span[@aria-label='Default currency']")
	private WebElement currency;
	@FindBy(xpath = "//div[contains(@class,'gwow')]")
	private WebElement currencydrpdwn;
	@FindBy(xpath = "//div[contains(@id,'listbox')]//div")
	private WebElement searchabledrpdwn;

	public void SelectCurrency(String CurrencyFormat) throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(currency));
		currency.click();
		Actions action = new Actions(driver);
		wait.until(ExpectedConditions.elementToBeClickable(currencydrpdwn));
		action.click(currencydrpdwn).moveToElement(currencydrpdwn).sendKeys(CurrencyFormat).build().perform();
		wait.until(ExpectedConditions.visibilityOf(searchabledrpdwn));
		SoftAssert soft = new SoftAssert();

		if (searchabledrpdwn.getText().equals(CurrencyFormat)) {
			wait.until(ExpectedConditions.elementToBeClickable(searchabledrpdwn));
			searchabledrpdwn.click();
			wait.until(ExpectedConditions.elementToBeClickable(savebtn));
			savebtn.click();
			
			if(util.isDisplayed(approveno)) {
				System.out.println("Can't able to change currency format");
				approveno.click();
			}else {
				soft.assertTrue(scsmsg.isDisplayed(), "Saved popup is not displayed");
			}
			
		} else {
			System.out.println("The searched currency does not exist or there is  a mismatch");
		}
	}

	@FindBy(xpath = "//span[@aria-label='Default currency']")
	private WebElement currencysep;
	@FindBy(xpath = "//div[contains(@class,'is-enabled') and @title='International']")
	private WebElement international;
	@FindBy(id = "CurrencyPanel_Checkbox_india")
	private WebElement indiaCheckbox;
	@FindBy(xpath = "//div[contains(@class,'is-enabled') and @title='No seperator']")
	private WebElement nosep;

	public void NoSeparator() {
		   driver.findElement(
		    	    By.xpath("//span[@aria-label='Default currency']")
		    	).click();
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    SoftAssert soft = new SoftAssert();

	    // Click Currency
	    wait.until(ExpectedConditions.elementToBeClickable(currency)).click();

	    // Click Currency Separator
	    wait.until(ExpectedConditions.elementToBeClickable(currencysep)).click();

	    // Wait for checkbox
	    wait.until(ExpectedConditions.visibilityOf(nosep));

	    String checkboxClass = nosep.getAttribute("class");

	    if (checkboxClass.contains("is-checked")) {

	        System.out.println("No Separator checkbox is already enabled");

	    } else {

	        wait.until(ExpectedConditions.elementToBeClickable(nosep)).click();

	        wait.until(ExpectedConditions.elementToBeClickable(savebtn)).click();

	        wait.until(ExpectedConditions.visibilityOf(scsmsg));

	        soft.assertTrue(
	                scsmsg.isDisplayed(),
	                "Saved popup is not displayed"
	        );
	    }

	    soft.assertAll();
	}

	public void IndianSeparator() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    driver.findElement(
    	    By.xpath("//span[@aria-label='Default currency']")
    	).click();
//    wait.until(ExpectedConditions.elementToBeClickable(currencysep));
//    currencysep.click();

    SoftAssert soft = new SoftAssert();

    // if not selected -> select
    if (!indiaCheckbox.isSelected()) {

        wait.until(ExpectedConditions.elementToBeClickable(indiaCheckbox));
        indiaCheckbox.click();

        System.out.println("India Separator selected");

    } else {

        System.out.println("India Separator already enabled");
    }

    wait.until(ExpectedConditions.elementToBeClickable(savebtn));
    savebtn.click();

    // approval popup handling
    try {

        if (util.isDisplayed(approveno)) {

            System.out.println("Can't able to change currency separator");
            approveno.click();
        }

    } catch (Exception e) {

        System.out.println("Approval popup not displayed");
    }

    soft.assertTrue(scsmsg.isDisplayed(),
            "Saved popup is not displayed");

    soft.assertAll();
}

	public void InternationalSeparator() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.elementToBeClickable(currencysep));
//		currencysep.click();
		  driver.findElement(
		    	    By.xpath("//span[@aria-label='Default currency']")
		    	).click();
		SoftAssert soft = new SoftAssert();
		String text = international.getAttribute("class");
		if (text.contains("is-checked is-enabled")) {
			System.out.println(" International seperator Checkbox is already enabled");
			
			if(util.isDisplayed(approveno)) {
				System.out.println("Can't able to change currency separator");
				approveno.click();
				}
			
		} else {
			wait.until(ExpectedConditions.elementToBeClickable(international));
			international.click();
			wait.until(ExpectedConditions.elementToBeClickable(savebtn));
			savebtn.click();
			
			if(util.isDisplayed(approveno)) {
				System.out.println("Can't able to change currency separator");
				approveno.click();
				}
		}	
			
		
	}

	@FindBy(xpath = "//i[@data-icon-name='LocaleLanguage']")
	private WebElement language;
	@FindBy(xpath = "//div[contains(@class,'gwow')]")
	private WebElement langdrpdwn;
	@FindBy(xpath = "//i[@data-icon-name='settings']")
	private WebElement langsettings;
	@FindBy(xpath = "//button[@title='Close']")
	private WebElement closelangsettings;

	public void SelectLanguage(String Language) throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		if(util.isDisplayed(closeButton)) {
			closeButton.click();
		}
		wait.until(ExpectedConditions.elementToBeClickable(language));
		language.click();
		wait.until(ExpectedConditions.elementToBeClickable(langsettings));
		langsettings.click();
		wait.until(ExpectedConditions.elementToBeClickable(closelangsettings));
		closelangsettings.click();
		SoftAssert soft = new SoftAssert();
		Actions action = new Actions(driver);
		wait.until(ExpectedConditions.elementToBeClickable(langdrpdwn));
		action.click(langdrpdwn).moveToElement(langdrpdwn).sendKeys(Language).build().perform();
		Thread.sleep(2000);

		if (searchabledrpdwn.getText().equals(Language)) {
			wait.until(ExpectedConditions.elementToBeClickable(searchabledrpdwn));
			searchabledrpdwn.click();
			wait.until(ExpectedConditions.elementToBeClickable(savebtn));
			savebtn.click();
			soft.assertTrue(scsmsg.isDisplayed(), "Saved popup is not displayed");
		} else {
			System.out.println("The searched Language does not exist or there is  a mismatch");
		}

	}

	@FindBy(xpath = "//i[@data-icon-name='CustomList']")
	private WebElement displaycc;
	@FindBy(xpath = "//button[contains(@id,'Toggle')]")
	private WebElement enabletoggle;

	public void DisplayCustomcolumns() {
		SoftAssert soft = new SoftAssert();
		displaycc.click();
		if (enabletoggle.getAttribute("aria-checked").contains("false")) {
			enabletoggle.click();
			savebtn.click();
			soft.assertTrue(scsmsg.isDisplayed(), "Saved popup is not displayed");
		} else {
			System.out.println("Display custom column  Toggle  already enabled");
		}

	}

	public void HideCustomcolumns() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		SoftAssert soft = new SoftAssert();
		wait.until(ExpectedConditions.elementToBeClickable(displaycc));
		displaycc.click();
		if (enabletoggle.getAttribute("aria-checked").contains("true")) {
			wait.until(ExpectedConditions.elementToBeClickable(enabletoggle));
			enabletoggle.click();
			wait.until(ExpectedConditions.elementToBeClickable(savebtn));
			savebtn.click();
			soft.assertTrue(scsmsg.isDisplayed(), "Saved popup is not displayed");
		} else {
			System.out.println("Display custom column  Toggle  already disabled");
			wait.until(ExpectedConditions.elementToBeClickable(savebtn));
			savebtn.click();
		}

	}

	@FindBy(xpath = "//i[@data-icon-name='Camera']")
	private WebElement enableai;

	public void EnableAI() {
		SoftAssert soft = new SoftAssert();
		enableai.click();
		if (enabletoggle.getAttribute("aria-checked").contains("false")) {
			enabletoggle.click();
			savebtn.click();
			soft.assertTrue(scsmsg.isDisplayed(), "Saved popup is not displayed");
		} else {
			System.out.println("Enable AI  Toggle  already enabled");
		}

	}

	public void DisableAI() {
		SoftAssert soft = new SoftAssert();
		enableai.click();
		if (enabletoggle.getAttribute("aria-checked").contains("true")) {
			enabletoggle.click();
			savebtn.click();
			soft.assertTrue(scsmsg.isDisplayed(), "Saved popup is not displayed");
		} else {
			System.out.println("Enable AI  already disabled");
		}

	}

	@FindBy(xpath = "//i[@aria-label='Expense Future Days']")
	private WebElement expensefuturedays;
	@FindBy(xpath = "//input[@type='number']")
	private WebElement enterfuturedays;

	public void SetFutureDays() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(expensefuturedays));
		expensefuturedays.click();
		enterfuturedays.clear();
		enterfuturedays.sendKeys("5");
		wait.until(ExpectedConditions.elementToBeClickable(savebtn));
		savebtn.click();
		SoftAssert soft = new SoftAssert();
		soft.assertTrue(scsmsg.isDisplayed(), "Saved popup is not displayed");
	}

	@FindBy(xpath = "//i[@aria-label='Expense Tracking Number']")
	private WebElement expensetracking;
	@FindBy(xpath = "//input[@placeholder='Enter Value']")
	private WebElement idname;
	@FindBy(xpath = "//input[@placeholder='Expense ID Prefix']")
	private WebElement idprefix;
	@FindBy(xpath = "//span[text()='Cancel']")
	private WebElement cancel;
	@FindBy(xpath = "//button[@title='Close']")
	private WebElement closetrackingnumber;

	public void SetTrackingNumber() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(expensetracking));
		expensetracking.click();
		wait.until(ExpectedConditions.elementToBeClickable(idname));
		idname.clear();
		idname.sendKeys("AT");
		wait.until(ExpectedConditions.elementToBeClickable(idprefix));
		idprefix.clear();
		idprefix.sendKeys("365");
		wait.until(ExpectedConditions.elementToBeClickable(savebtn));
		savebtn.click();
		SoftAssert soft = new SoftAssert();
		soft.assertTrue(scsmsg.isDisplayed(), "Saved popup is not displayed");
		Thread.sleep(3000);
		Actions action = new Actions(driver);
		
		if(util.isDisplayed(closetrackingnumber)) {
			wait.until(ExpectedConditions.elementToBeClickable(closetrackingnumber));
			action.moveToElement(closetrackingnumber).click(closetrackingnumber).build().perform();
		}
		

	}

	@FindBy(xpath = "//span[contains(text(),'Project')]")
	private WebElement dispproject;

	public void EnableProjectname() throws InterruptedException {
		Actions actions = new Actions(driver);
		SoftAssert soft = new SoftAssert();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(dispproject));
		actions.moveToElement(dispproject).click(dispproject).perform();
//		dispproject.click();
		if (enabletoggle.getAttribute("aria-checked").contains("false")) {
			enabletoggle.click();
			savebtn.click();
			Thread.sleep(1000);
			soft.assertTrue(scsmsg.isDisplayed(), "Saved popup is not displayed");
		} else {
			System.out.println("Display Project name  Toggle  already enabled");
			closeButton.click();
		}

	}
	
	public void CloseSettingsPage() throws InterruptedException {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		if(util.isDisplayed(closeButton)) {
		closeButton.click();
		}
	}
	
	public void searchProject() throws InterruptedException {
		
		Actions actions = new Actions(driver);
		SoftAssert soft = new SoftAssert();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		if(util.isDisplayed(projectButton)) {
			return;
		}else {
			
			actions.moveToElement(SettingsButton).click(SettingsButton).build().perform();
			EnableProjectname();
			soft.assertTrue(projectButton.isDisplayed(), "Project button is not displayed in expense form");
		}
	}

	public void DisableProjectname() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		SoftAssert soft = new SoftAssert();
		wait.until(ExpectedConditions.elementToBeClickable(dispproject));
		dispproject.click();
		if (enabletoggle.getAttribute("aria-checked").contains("true")) {
			wait.until(ExpectedConditions.elementToBeClickable(enabletoggle));
			enabletoggle.click();
			wait.until(ExpectedConditions.elementToBeClickable(savebtn));
			savebtn.click();
			soft.assertTrue(scsmsg.isDisplayed(), "Saved popup is not displayed");
		} else {
			System.out.println("Display Project name  already disabled");
			wait.until(ExpectedConditions.elementToBeClickable(savebtn));
			savebtn.click();
		}

	}
	
	@FindBy(xpath = "//span[contains(text(),'Reimbursable')]")
	private WebElement reimbursable;

	public void EnableReimbursable() {
		Actions actions = new Actions(driver);
		SoftAssert soft = new SoftAssert();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(reimbursable));
		actions.moveToElement(reimbursable).click(reimbursable).perform();
//		dispproject.click();
		if (enabletoggle.getAttribute("aria-checked").contains("false")) {
			wait.until(ExpectedConditions.elementToBeClickable(enabletoggle));
			enabletoggle.click();
			wait.until(ExpectedConditions.elementToBeClickable(savebtn));
			savebtn.click();
			soft.assertTrue(scsmsg.isDisplayed(), "Saved popup is not displayed");
		} else {
			System.out.println("IsReimbursable  Toggle  already enabled");
		}

	}

	public void DisableReimbursable() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		SoftAssert soft = new SoftAssert();
		wait.until(ExpectedConditions.elementToBeClickable(reimbursable));
		reimbursable.click();
		if (enabletoggle.getAttribute("aria-checked").contains("true")) {
			wait.until(ExpectedConditions.elementToBeClickable(enabletoggle));
			enabletoggle.click();
			wait.until(ExpectedConditions.elementToBeClickable(savebtn));
			savebtn.click();
			soft.assertTrue(scsmsg.isDisplayed(), "Saved popup is not displayed");
		} else {
			System.out.println("IsReimbursable  already disabled");
			wait.until(ExpectedConditions.elementToBeClickable(savebtn));
			savebtn.click();
		}

	}

	@FindBy(xpath = "//i[@data-icon-name='Header']")
	private WebElement sharepointcomp;
	@FindBy(xpath = "(//label[@title='Remove Custom Webpart CSS']/../following::div[contains(@class,'enabled')])[1]")
	private WebElement removecss;
	@FindBy(xpath = "(//label[@title='Remove Custom Webpart CSS']/../following::div[contains(@class,'enabled')])[2]")
	private WebElement hidewebparttitle;
	@FindBy(xpath = "(//label[@title='Remove Custom Webpart CSS']/../following::div[contains(@class,'enabled')])[3]")
	private WebElement hidesidenav;
	@FindBy(xpath = "(//label[@title='Remove Custom Webpart CSS']/../following::div[contains(@class,'enabled')])[4]")
	private WebElement hidetopcommandbar;
	@FindBy(xpath = "(//label[@title='Remove Custom Webpart CSS']/../following::div[contains(@class,'enabled')])[5]")
	private WebElement hidetopbar;
	@FindBy(xpath = "(//label[@title='Remove Custom Webpart CSS']/../following::div[contains(@class,'enabled')])[6]")
	private WebElement hidecommentcontainer;
	@FindBy(xpath = "(//label[@title='Remove Custom Webpart CSS']/../following::div[contains(@class,'enabled')])[7]")
	private WebElement hidetopsiteheader;
	@FindBy(xpath = "//button[@title='Close']")
	private WebElement closesharepointconfig;

	public void HideSharepointComponents() throws InterruptedException {
		SoftAssert soft = new SoftAssert();
		sharepointcomp.click();
		if (removecss.getAttribute("class").contains("is-checked is-enabled")) {
			System.out.println("Remove CSS toggle is already enabled");
		} else {
			removecss.click();
			soft.assertTrue(scsmsg.isDisplayed(), "Saved popup did not appear");

		}
		Thread.sleep(2222);
		if (hidewebparttitle.getAttribute("class").contains("is-checked is-enabled")) {
			System.out.println("hidewebparttitle toggle is already enabled");
		} else {
			hidewebparttitle.click();
			soft.assertTrue(scsmsg.isDisplayed(), "Saved popup did not appear");

		}
		Thread.sleep(2222);
		if (hidesidenav.getAttribute("class").contains("is-checked is-enabled")) {
			System.out.println("hidesidenav toggle is already enabled");
		} else {
			hidesidenav.click();
			soft.assertTrue(scsmsg.isDisplayed(), "Saved popup did not appear");

		}
		Thread.sleep(2222);
		if (hidetopcommandbar.getAttribute("class").contains("is-checked is-enabled")) {
			System.out.println("hidetopcommandbar toggle is already enabled");
		} else {
			hidetopcommandbar.click();
			soft.assertTrue(scsmsg.isDisplayed(), "Saved popup did not appear");

		}
		Thread.sleep(2222);
		if (hidetopbar.getAttribute("class").contains("is-checked is-enabled")) {
			System.out.println("hidetopbar toggle is already enabled");
		} else {
			hidetopbar.click();
			soft.assertTrue(scsmsg.isDisplayed(), "Saved popup did not appear");

		}
		Thread.sleep(2222);
		if (hidecommentcontainer.getAttribute("class").contains("is-checked is-enabled")) {
			System.out.println("hidecommentcontainer toggle is already enabled");
		} else {
			hidecommentcontainer.click();
			soft.assertTrue(scsmsg.isDisplayed(), "Saved popup did not appear");

		}
		Thread.sleep(2222);
		if (hidetopsiteheader.getAttribute("class").contains("is-checked is-enabled")) {
			System.out.println("hidetopsiteheader toggle is already enabled");
		} else {
			hidetopsiteheader.click();
			soft.assertTrue(scsmsg.isDisplayed(), "Saved popup did not appear");

		}
		soft.assertAll();
		Thread.sleep(2500);
		closesharepointconfig.click();

	}

	public void ShowSharepointComponents() throws InterruptedException {
		SoftAssert soft = new SoftAssert();
		sharepointcomp.click();
		if (removecss.getAttribute("class").contains("is-checked is-enabled")) {
			removecss.click();
			soft.assertTrue(scsmsg.isDisplayed(), "Saved popup did not appear");

		} else {
			System.out.println("Remove CSS toggle is already disabled");

		}
		Thread.sleep(2222);

		if (hidewebparttitle.getAttribute("class").contains("is-checked is-enabled")) {
			hidewebparttitle.click();
			soft.assertTrue(scsmsg.isDisplayed(), "Saved popup did not appear");

		} else {

			System.out.println("hidewebparttitle toggle is already disabled");

		}
		Thread.sleep(2222);
		if (hidesidenav.getAttribute("class").contains("is-checked is-enabled")) {
			hidesidenav.click();
			soft.assertTrue(scsmsg.isDisplayed(), "Saved popup did not appear");
		} else {

			System.out.println("hidesidenav toggle is already disabled");

		}
		Thread.sleep(2222);
		if (hidetopcommandbar.getAttribute("class").contains("is-checked is-enabled")) {
			hidetopcommandbar.click();
			soft.assertTrue(scsmsg.isDisplayed(), "Saved popup did not appear");
		} else {

			System.out.println("hidetopcommandbar toggle is already disabled");

		}
		Thread.sleep(2222);
		if (hidetopbar.getAttribute("class").contains("is-checked is-enabled")) {
			hidetopbar.click();
			soft.assertTrue(scsmsg.isDisplayed(), "Saved popup did not appear");
		} else {

			System.out.println("hidetopbar toggle is already disabled");

		}
		Thread.sleep(2222);
		if (hidecommentcontainer.getAttribute("class").contains("is-checked is-enabled")) {
			hidecommentcontainer.click();
			soft.assertTrue(scsmsg.isDisplayed(), "Saved popup did not appear");
		} else {

			System.out.println("hidecommentcontainer toggle is already disabled");

		}
		Thread.sleep(2222);
		if (hidetopsiteheader.getAttribute("class").contains("is-checked is-enabled")) {
			hidetopsiteheader.click();
			soft.assertTrue(scsmsg.isDisplayed(), "Saved popup did not appear");
		} else {

			System.out.println("hidetopsiteheader toggle is already disabled");

		}
		soft.assertAll();
		Thread.sleep(2500);
		closesharepointconfig.click();

	}

	@FindBy(xpath = "//i[@data-icon-name='VerifiedBrand']")
	private WebElement logo;
	@FindBy(xpath = "//label[@title='Upload Logo']")
	private WebElement uploadlogobtn;
	@FindBy(xpath = "//div[contains(@class,'selection')]")
	private WebElement cropselection;
	@FindBy(xpath = "//span[contains(text(),'Crop')]")
	private WebElement cropbtn;
	@FindBy(xpath = "//span[contains(text(),'Save Logo')]")
	private WebElement savelogo;
	@FindBy(xpath = "//span[contains(text(),'Reset Logo')]")
	private WebElement resetlogo;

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
	
	public void Uploadlogo() throws IOException, InterruptedException, AWTException {
		Actions actions = new Actions(driver);
		SoftAssert soft = new SoftAssert();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(logo));
		logo.click();
		wait.until(ExpectedConditions.elementToBeClickable(uploadlogobtn));
		uploadlogobtn.click();
		Thread.sleep(2000);
		uploadFile(System.getProperty("user.dir") + "\\src\\main\\java\\com\\et\\qa\\testdata\\brandlogo.png");
		Thread.sleep(4000);
		actions.dragAndDropBy(cropselection, 46, 64).perform();
		Thread.sleep(2222);
		wait.until(ExpectedConditions.elementToBeClickable(cropbtn));
		cropbtn.click();
		wait.until(ExpectedConditions.elementToBeClickable(savelogo));
		savelogo.click();
		soft.assertTrue(scsmsg.isDisplayed(), "Saved popup did not appear");
		Thread.sleep(2626);

	}

	public void Resetlogo_and_UploadLogo() throws InterruptedException, IOException {
		resetlogo.click();
		SoftAssert soft = new SoftAssert();
		soft.assertTrue(scsmsg.isDisplayed(), "Saved popup did not appear");
		Thread.sleep(2789);
		uploadlogobtn.click();
		Thread.sleep(2500);
		Runtime.getRuntime().exec("C:\\Users\\KushalD\\OneDrive - Cubic Logics\\ET365\\AutoIT uploads\\logoupload.exe");
		Thread.sleep(3333);
		Actions actions = new Actions(driver);
		actions.dragAndDropBy(cropselection, 43, 63).perform();
		Thread.sleep(2222);
		cropbtn.click();
		savelogo.click();
		soft.assertTrue(scsmsg.isDisplayed(), "Saved popup did not appear");
	}

//																			USER ROLES AND PERMISIONS
	@FindBy(xpath = "//span[contains(text(),'Users')]")
	private WebElement users;
	@FindBy(xpath = "(//div[@data-automation-key='column2']//div[contains(@class,'tw-mt')])[1]")
	private WebElement getusermailid;;
	@FindBy(xpath = "//span[contains(@class,'Button')]//span[contains(text(),'Add')]")
	private WebElement addbtn;
	@FindBy(xpath = "//span[contains(text(),'Add User')]")
	private WebElement addusersbtn;
	@FindBy(xpath = "(//input[@placeholder='Enter Name or Email Address'])[1]")
	private WebElement entername;
	@FindBy(xpath = "//div[contains(@class,'results')]//p[contains(@class,'dropdown-email')]")
	private WebElement selectuser;
	@FindBy(xpath = "//div[contains(text(),'Select Role')]")
	private WebElement selectrole;
	@FindBy(xpath = "//div[contains(@id,'listbox')]//div")
	private List<WebElement> roleoptions;
	@FindBy(xpath = "//div[contains(text(),'Select Cost Center')]")
	private WebElement selectcc;
	@FindBy(xpath = "//div[contains(@id,'listbox')]//div")
	private List<WebElement> ccoptions;
	@FindBy(xpath = "//div[contains(text(),'Select Job Title')]")
	private WebElement selectjobtitle;
	@FindBy(xpath = "//div[contains(@id,'listbox')]//div")
	private List<WebElement> jobtitleoptions;
	@FindBy(xpath = "//div[contains(text(),'Select Department')]")
	private WebElement selectdepartment;
	@FindBy(xpath = "//div[contains(@id,'listbox')]//div")
	private List<WebElement> departmentoptions;
	@FindBy(xpath = "//div[contains(text(),'Select Location')]")
	private WebElement selectlocation;
	@FindBy(xpath = "//div[contains(@id,'listbox')]//div")
	private List<WebElement> locationoptions;
	@FindBy(xpath = "(//input[@placeholder='Enter Name or Email Address'])[1]")
	private WebElement entermanager;
	@FindBy(xpath = "//span[contains(text(),'Bulk Add')]")
	private WebElement bulkaddbtn;
	@FindBy(xpath = "//button[@title='Add File']")
	private WebElement bulkattach;
	@FindBy(xpath = "//span[contains(text(),'Upload')]")
	private WebElement bulkuploadbtn;
	@FindBy(xpath = "//div[contains(text(),'Add Bulk Users')]/..//div[contains(@class,'Panel-header')]/following::button[@title='Close']")
	private WebElement closebulkadd;
	@FindBy(xpath = "//span[contains(text(),'Delta Sync from M365')]")
	private WebElement deltasync;
	@FindBy(xpath = "//span[contains(text(),'Full Sync from M365')]")
	private WebElement fullsync;
	@FindBy(xpath = "//button[contains(text(),'Confirm')]")
	private WebElement confirmbtn;
	@FindBy(xpath = "//button[contains(text(),'Cancel')]")
	private WebElement cancelbtn;
	@FindBy(xpath = "(//button[@title='More options'])[1]")
	private WebElement moreoptions;
	@FindBy(xpath = "(//i[@data-icon-name='Edit'])[2]")
	private WebElement editicon;
	@FindBy(xpath = "//span[contains(text(),'Delete')]")
	private WebElement delete;
	@FindBy(xpath = "//span[contains(text(),'Deactivate')]")
	private WebElement deactivate;
	@FindBy(xpath = "//input[contains(@id,'SearchBox')]")
	private WebElement globalsearch;
	@FindBy(xpath = "//i[@data-icon-name='Clear']")
	private WebElement clearsearch;

	public void ClearSearch() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(clearsearch));
		clearsearch.click();
	}
	
	public void OpenUsersPanel() {
		users.click();
	}

	public void AddUser(String UserMailID, String UserRole, String CC) throws InterruptedException	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(users));
		Actions action =new Actions(driver);
	//	users.click();
		wait.until(ExpectedConditions.elementToBeClickable(globalsearch));
		globalsearch.sendKeys(UserMailID);

		try {
		    String text = getusermailid.getText();
		    
		    if (text.equals(UserMailID)) {
		        // Case 2: User already present
		        System.out.println("The user = " + UserMailID + " you want to add is already present");
		        return; // Exit the method
		    } else {
		        // Case 1: User not present, handle accordingly
		        System.out.println("The user = " + UserMailID + " is not present, proceeding to add.");
		        wait.until(ExpectedConditions.elementToBeClickable(clearsearch));
		        clearsearch.click();
		        wait.until(ExpectedConditions.elementToBeClickable(addbtn));
		        addbtn.click();
		        wait.until(ExpectedConditions.elementToBeClickable(addusersbtn));
		        addusersbtn.click();
		        Thread.sleep(1234);
		    }
		} catch (NoSuchElementException e) {
		    // Case 3: Element not found, handle accordingly
		    System.out.println("User not found in search, proceeding to add.");
		    wait.until(ExpectedConditions.elementToBeClickable(clearsearch));
		    clearsearch.click();
		    wait.until(ExpectedConditions.elementToBeClickable(addbtn));
		    addbtn.click();
		    wait.until(ExpectedConditions.elementToBeClickable(addusersbtn));
		    addusersbtn.click();
		    Thread.sleep(1234);
		}
		
		
//		entername.click();
//		entername.sendKeys(UserMailID);
//		Thread.sleep(1678);
//		selectuser.click();
		entername.click();
		entername.sendKeys(UserMailID);
		Thread.sleep(3678);  // Ideally, replace with explicit wait

		// Verify that the text of 'selectuser' matches the 'UserMailID' before clicking
		if (selectuser.getText().equals(UserMailID)) {
		    System.out.println("User matched: " + selectuser.getText());
		    wait.until(ExpectedConditions.elementToBeClickable(selectuser));
		    selectuser.click();
		} else {
		    System.out.println("Mismatch! Expected: " + UserMailID + ", but found: " + selectuser.getText());
		}

//		Thread.sleep(3456);
		wait.until(ExpectedConditions.elementToBeClickable(selectrole));
		action.moveToElement(selectrole).click(selectrole).sendKeys(UserRole).perform();
//		selectrole.click();
//		List<WebElement> list6 = nonsearchabledrpdwn;
//		for (int i = 0; i < list6.size(); i++) {
//
//			if (list6.get(i).getAttribute("title").equals(UserRole)) {
//
//				list6.get(i).click();
//				break;
//			}
//		}
		if (searchabledrpdwn.getText().equals(UserRole)) {
			searchabledrpdwn.click();
		} else {
			System.out.println("The searched User Role does not exist");
		}
		Thread.sleep(1678);
		wait.until(ExpectedConditions.elementToBeClickable(selectcc));
		action.moveToElement(selectcc).click(selectcc).sendKeys(CC).perform();
//		selectcc.click();
//		List<WebElement> list4 = nonsearchabledrpdwn;
//		for (int i = 0; i < list4.size(); i++) {
//
//			if (list4.get(i).getAttribute("title").equals(CC)) {
//
//				list4.get(i).click();
//				break;
//			}
//		}
		if (searchabledrpdwn.getText().equals(CC)) {
			searchabledrpdwn.click();
		} else {
			System.out.println("The searched Cost Center does not exist");
		}
		
		wait.until(ExpectedConditions.elementToBeClickable(savebtn));
		action.moveToElement(savebtn).click(savebtn).build().perform();
		SoftAssert soft = new SoftAssert();
		soft.assertTrue(scsmsg.isDisplayed(), "Saved popup is not displayed");
		Thread.sleep(3222);
		
		globalsearch.sendKeys(UserMailID);
		String text2 = getusermailid.getText();
		if (text2.equals(UserMailID)) {

			System.out.println(" The user = "+UserMailID+" has been successfully added");
		}
		else	{
			System.out.println(" The user = "+UserMailID+" has not been successfully added");
		}
		
	}
	@FindBy(xpath = "//i[@data-icon-name='ExcelDocument']")
	private WebElement exportusers;
	@FindBy(xpath = "//div[@class='oreo']//i[@data-icon-name='Settings']")
	private WebElement usersettings;
	@FindBy(xpath = "//span[text()='Inactive']")
	private WebElement inactivemodule;
	@FindBy(xpath = "//span[text()='Active']")
	private WebElement activemodule;
	@FindBy(xpath = "//i[@data-icon-name='TripleColumnEdit']")
	private WebElement columnsettings;
	@FindBy(xpath = "(//i[@data-icon-name='Search']/following::input[contains(@id,'SearchBox')])[1]")
	private WebElement searchsettings;
//																	FEATURES
	@FindBy(xpath = "//span[text()='Custom Fields']")
	private WebElement customfields;
	@FindBy(xpath = "//i[@data-icon-name='Add']/..//span[text()='Custom Fields']")
	private WebElement addcustomfields;
	@FindBy(xpath = "(//div[contains(@class,'gwow')])[1]")
	private WebElement columncategory;
	@FindBy(xpath = "//div[contains(@id,'listbox')]//div")
	private List<WebElement> columncategoryoptions;
	@FindBy(xpath = "(//div[contains(@class,'gwow')])[2]")
	private WebElement columntype;
	@FindBy(xpath = "//div[contains(@id,'listbox')]//div")
	private List<WebElement> columntypeoptions;
	@FindBy(xpath = "//input[@placeholder='Field Name']")
	private WebElement fieldname;
	@FindBy(xpath = "//textarea[contains(@id,'TextField')]")
	private WebElement fieldtooltip;
	@FindBy(xpath = "//div[@title='Active']//div[contains(@class,'is-enabled')]")
	private WebElement activecheckbox;
	@FindBy(xpath = "//div[@title='Is Required']//div[contains(@class,'is-enabled')]")
	private WebElement isrequiredcheckbox;
	@FindBy(xpath = "//textarea[contains(@placeholder,'Input Options Seperated By' )]")
	private WebElement fieldoptions;
	@FindBy(xpath = "//div[contains(text(),'Add Custom Field')]/../following::button[@title='Close']")
	private WebElement closeaddfieldpanel;
	@FindBy(xpath = "//div[contains(text(),'Custom Fields')]/../following::button[@title='Close']")
	private WebElement closefieldpanel;
	@FindBy(xpath = "//div[@data-automation-key='column2']//span")
	private WebElement getColumn2;
	@FindBy(xpath = "//input[contains(@id,'CustomFields_Search')]")
	private WebElement searchcustomfield;

	public void AddCustomField_Active_And_Required(String ColumnCategory, String FieldName, String ColumnType,
			String FieldTooltip, String ChoiceOptions) throws InterruptedException {
		customfields.click();
		searchcustomfield.sendKeys(FieldName);

		try {
			String text = getColumn2.getText();
			if (text.equals(FieldName)) {

				System.out.println(" The Custom Field you want to add is already present");
				return;
			}
			else {
				clearsearch.click();
				addcustomfields.click();
			}
		} catch (Exception e) {
			clearsearch.click();
			addcustomfields.click();
		}

		SoftAssert soft = new SoftAssert();
		Actions action = new Actions(driver);
		action.moveToElement(columncategory).click(columncategory).sendKeys(ColumnCategory).perform();
		Thread.sleep(1678);
		if (searchabledrpdwn.getText().equals(ColumnCategory)) {
			searchabledrpdwn.click();
		} else {
			System.out.println("The searched Column Category does not exist");
		}
		action.moveToElement(fieldname).click(fieldname).sendKeys(FieldName).perform();
		action.moveToElement(columntype).click(columntype).sendKeys(ColumnType).perform();
		Thread.sleep(1678);
		if (searchabledrpdwn.getText().equals(ColumnType)) {
			searchabledrpdwn.click();
		} else {
			System.out.println("The searched Column Type does not exist");
		}
		try {

			if (fieldoptions.isDisplayed()) {
				fieldoptions.click();
				fieldoptions.sendKeys(ChoiceOptions);
			} else {
				Thread.sleep(5000);
				throw new NoSuchElementException("Field options element is not displayed");

			}

		} catch (NoSuchElementException e) {

			System.out.println("The field options is not displayed");

		}
		action.moveToElement(fieldtooltip).click(fieldtooltip).sendKeys(FieldTooltip).perform();

		if (activecheckbox.getAttribute("class").contains("is-checked is-enabled")) {
			System.out.println("active checkbox is enabled");
		} else {
			activecheckbox.click();
		}

		if (isrequiredcheckbox.getAttribute("class").contains("is-checked is-enabled")) {
			System.out.println("isrequiredcheckbox checkbox is enabled");
		} else {
			isrequiredcheckbox.click();
		}
		Thread.sleep(3000);
		savebtn.click();
		try {
			
			soft.assertTrue(scsmsg.isDisplayed(), "Saved popup is not displayed");
		}catch(Exception e) {
			System.out.println("Not Saved alreadyexist or missing something");
		}
	
		Thread.sleep(3000);
		searchcustomfield.sendKeys(FieldName);
		String text2 = getColumn2.getText();
		if (text2.equals(FieldName)) {

			System.out.println(" The Custom Field " + FieldName + " is added succesfully");
		}

		else {
			System.out.println(" The Custom Field " + FieldName + " is not added succesfully");
		}

	}

	public void Open_Custom_Fields() {
		customfields.click();
	}

	public void Edit_Custom_Column(String FieldName, String EditColumnCategory, String EditFieldName,
			String EditFieldTooltip, String EditChoiceOptions) throws InterruptedException {
		searchcustomfield.sendKeys(FieldName);

		try {
			String text = getColumn2.getText();
			if (text.equals(FieldName)) {
				editicon.click();
				Thread.sleep(3000);
			}
		} catch (Exception e) {
			System.out.println("The " + FieldName + " does not exist");
		}

		SoftAssert soft = new SoftAssert();
		Actions action = new Actions(driver);

		action.moveToElement(columncategory).click(columncategory).sendKeys(EditColumnCategory).perform();
		Thread.sleep(1678);
		if (searchabledrpdwn.getText().equals(EditColumnCategory)) {
			searchabledrpdwn.click();
		} else {
			System.out.println("The Column Category = " + EditColumnCategory + " does not exist");
		}
		String clear = Keys.chord(Keys.CONTROL, "a");
		fieldname.click();
		fieldname.clear();
		fieldname.sendKeys(EditFieldName);

		try {

			if (fieldoptions.isDisplayed()) {
				fieldoptions.click();
				fieldoptions.sendKeys(EditChoiceOptions);
			} else {
				Thread.sleep(5000);
				throw new NoSuchElementException("Field options element is not displayed");

			}

		} catch (NoSuchElementException e) {

			System.out.println("The field options is not displayed");

		}

		fieldtooltip.click();
		fieldtooltip.clear();
		fieldtooltip.sendKeys(EditFieldTooltip);

		if (activecheckbox.getAttribute("class").contains("is-checked is-enabled")) {
			activecheckbox.click();
		} else {
			System.out.println("active checkbox is already disabled");

		}

		if (isrequiredcheckbox.getAttribute("class").contains("is-checked is-enabled")) {
			isrequiredcheckbox.click();
		} else {
			System.out.println("isrequiredcheckbox checkbox is already disabled");

		}
		updatebtn.click();
		soft.assertTrue(scsmsg.isDisplayed(), "Saved popup is not displayed");
		Thread.sleep(3000);
		clearsearch.click();
		searchcustomfield.sendKeys(EditFieldName);
		String text2 = getColumn2.getText();
		if (text2.equals(FieldName)) {

			System.out.println(" The Custom Field " + EditFieldName + " is updated succesfully");
		}

		else {
			System.out.println(" The Custom Field " + EditFieldName + " is not updated succesfully");
		}
	}

	public void Delete_Custom_Column(String DeleteFieldName) throws InterruptedException {
		customfields.click();
		searchcustomfield.sendKeys(DeleteFieldName);
		SoftAssert soft = new SoftAssert();

		try {
			String text = getColumn2.getText();
			if (text.equals(DeleteFieldName)) {
				deleteicon.click();
				confirmbtn.click();
				soft.assertTrue(scsmsg.isDisplayed(), "Saved successfully popup did not appear");
				Thread.sleep(3000);
			}
		} catch (Exception e) {
			System.out.println("The custom field = " + DeleteFieldName + " does not exist");
		}

	}

	@FindBy(xpath = "//span[contains(text(),'Cost Center')]")
	private WebElement cc;
	@FindBy(xpath = "//i[@data-icon-name='Add']")
	private WebElement addcc;
	@FindBy(xpath = "//input[@placeholder='Enter Cost Center']")
	private WebElement ccname;
	@FindBy(xpath = "//input[@placeholder='Enter Cost Center Code']")
	private WebElement cccode;
	@FindBy(xpath = "//textarea[@placeholder='Enter Description']")
	private WebElement ccdesc;
	@FindBy(xpath = "//div[contains(@class,'is-enabled')]")
	private WebElement activetoggle;
	@FindBy(xpath = "//div[contains(@class,'is-enabled')]")
	private WebElement deactivatetoggle;
	@FindBy(xpath = "//div[contains(text(),'Add Cost Center')]/../following::button[@title='Close']")
	private WebElement closeaddcc;
	@FindBy(xpath = "//div[contains(text(),'Cost Center')]/../following::button[@title='Close']")
	private WebElement closecc;
public void openCostCenter() {
	driver.findElement(By.xpath("//span[text()='Cost Center']")).click();
}
	public void AddCostCenter(String CCName, String CCCode, String CCDescription) throws InterruptedException {
	
//		Thread.sleep(3000);
	
		Thread.sleep(3000);
		globalsearch.sendKeys(CCName);

		try {
			String text = getColumn2.getText();
			if (text.equals(CCName)) {
				System.out.println("The Cost Center = " + CCName + " already exists");
				Thread.sleep(3000);
				return;
			} else {
				addcc.click();
//		        throw new Exception("Forcing the catch block"); // Force an exception to see if the catch block works
		    }
		} catch (Exception e) {
			addcc.click();
		}
		Thread.sleep(3000);
		SoftAssert soft = new SoftAssert();
		Actions action = new Actions(driver);
		action.moveToElement(ccname).click(ccname).sendKeys(CCName).perform();
		action.moveToElement(cccode).click(cccode).sendKeys(CCCode).perform();
		action.moveToElement(ccdesc).click(ccdesc).sendKeys(CCDescription).perform();
		if (activetoggle.getAttribute("class").contains("is-checked is-enabled")) {
			System.out.println("Active Toggle already enabled");
		} else {
			activetoggle.click();
		}
		Thread.sleep(2222);
		savebtn.click();
		soft.assertTrue(scsmsg.isDisplayed(), "The saved successfully popup did not appear");
		soft.assertAll();

	}

	public void EditCostCenter(String CCName, String EditCCName, String EditCCCode, String EditCCDescription) {
		globalsearch.sendKeys(CCName);

		try {
			String text = getColumn2.getText();
			if (text.equals(CCName)) {
				moreoptions.click();
				editicon.click();
				Thread.sleep(3000);
			}
		} catch (Exception e) {
			System.out.println("The Cost Center = " + CCName + " does not exist");
		}

		SoftAssert soft = new SoftAssert();
		Actions action = new Actions(driver);
		ccname.click();
		ccname.clear();
		ccname.sendKeys(EditCCName);
		cccode.click();
		cccode.clear();
		cccode.sendKeys(EditCCCode);
		ccdesc.click();
		ccdesc.clear();
		ccdesc.sendKeys(EditCCDescription);
		if (activetoggle.getAttribute("class").contains("is-checked is-enabled")) {

			activetoggle.click();
		} else {
			System.out.println("Active Toggle already disabled");
		}
		updatebtn.click();
		soft.assertTrue(scsmsg.isDisplayed(), "The saved successfully popup did not appear");
		clearsearch.click();
		globalsearch.sendKeys(EditCCName);

		try {
			String text = getColumn2.getText();
			if (text.equals(EditCCName)) {
				System.out.println("The cost center = " + EditCCName + " has been updated");
				Thread.sleep(3000);
			}
		} catch (Exception e) {
			System.out.println("The Cost Center = " + EditCCName + " does not exist");
		}
	}

	public void DeleteCostCenter(String EditCCName) {
		cc.click();
		globalsearch.sendKeys(EditCCName);

		try {
			String text = getColumn2.getText();
			if (text.equals(EditCCName)) {
				moreoptions.click();
				deleteicon.click();
				confirmbtn.click();
				Assert.assertTrue((scsmsg.isDisplayed()), "Saved successfully popup did not appear");
				Thread.sleep(3000);
			}
		} catch (Exception e) {
			System.out.println("The Cost Center = " + EditCCName + " does not exist");
		}

	}

	@FindBy(xpath = "//span[text()='Departments']")
	private WebElement departments;
	@FindBy(xpath = "//i[@data-icon-name='Add']")
	private WebElement add;
	@FindBy(xpath = "//i[@data-icon-name='Add']/following-sibling::span[text()='Department']")
	private WebElement adddepartment;
	@FindBy(xpath = "//i[@data-icon-name='BulkUpload']/following-sibling::span[text()='Bulk Add']")
	private WebElement addbulkdepartment;
	@FindBy(xpath = "//input[@placeholder='Enter Department Name']")
	private WebElement enterdepartment;
	@FindBy(xpath = "//div[contains(text(),'Add Department')]/../following::button[@title='Close']")
	private WebElement closeadddepartment;
	@FindBy(xpath = "//div[contains(text(),'Departments')]/../following::button[@title='Close']")
	private WebElement closedepartment;
	@FindBy(xpath = "//span[contains(text(),'Sync from M365')]")
	private WebElement syncM365;

	public void Add_Departement(String Department) throws InterruptedException {
		departments.click();
		SoftAssert soft = new SoftAssert();
		globalsearch.sendKeys(Department);

		try {
			String text = getColumn1.getText();
			if (text.equals(Department)) {
				System.out.println("The Department = " + Department + " is already present");
				Thread.sleep(3000);
			}
		} catch (Exception e) {
			add.click();
			adddepartment.click();
			enterdepartment.click();
			enterdepartment.sendKeys(Department);
		}
		if (activetoggle.getAttribute("class").contains("is-checked is-enabled")) {
			System.out.println("Active Toggle already enabled");
		} else {
			activetoggle.click();
		}
		savebtn.click();
		soft.assertTrue(scsmsg.isDisplayed(), "The saved successfully popup did not appear");
		Thread.sleep(1500);
		globalsearch.sendKeys(Department);
		String text = getColumn1.getText();
		if (text.equals(Department)) {
			System.out.println("The Department = " + Department + " is added succesfully");
			Thread.sleep(3000);
		}
		else	{
			System.out.println("The added Department = " + Department + " is not found");
		}

	}

	public void Sync_Department() throws InterruptedException {
		departments.click();
		syncM365.click();
		confirmbtn.click();
		Thread.sleep(5999);
		Assert.assertTrue((scsmsg.isDisplayed()), "Synced successfully popup did not appear");
	}

	public void Add_Bulk_Department() throws IOException, InterruptedException {
		SoftAssert soft = new SoftAssert();
		departments.click();
		add.click();
		addbulkdepartment.click();
		bulkattach.click();
		Thread.sleep(2500);
		Runtime.getRuntime()
				.exec("C:\\Users\\KushalD\\OneDrive - Cubic Logics\\ET365\\AutoIT uploads\\BulkDepartment.exe");
		Thread.sleep(3333);
		bulkuploadbtn.click();
		soft.assertTrue(scsmsg.isDisplayed(), "The saved successfully popup did not appear");

	}

	public void Edit_Department(String Department, String EditDepartment) throws InterruptedException	{
		globalsearch.sendKeys(Department);
		SoftAssert soft = new SoftAssert();
		try {
			String text = getColumn1.getText();
			if (text.equals(Department)) {	
				editicon.click();
				Thread.sleep(3000);
			}
		}
			catch (Exception e) {
				System.out.println("The Department = " + Department+" is not present");
			}
		enterdepartment.click();
		enterdepartment.clear();
		enterdepartment.sendKeys(EditDepartment);
		updatebtn.click();
		soft.assertTrue(scsmsg.isDisplayed(), "The saved successfully popup did not appear");
		Thread.sleep(2222);
		globalsearch.sendKeys(EditDepartment);
		String text = getColumn1.getText();
		if (text.equals(EditDepartment)) {
			    System.out.println("The Department = " + EditDepartment+" is updated successfully");
                Thread.sleep(3000);
		}
                else  {
                	System.out.println("The Department = " + Department+" is not updated successfully");
                }
				
	}
	
	public void Delete_Department(String Department)	{
		SoftAssert soft = new SoftAssert();
		departments.click();
		globalsearch.sendKeys(Department);
		String text = getColumn1.getText();
		if (text.equals(Department)) {	
			deleteicon.click();
		}
		else	{
			System.out.println("The Department = " + Department+" is not present");
		}
		confirmbtn.click();
		soft.assertTrue(scsmsg.isDisplayed(), "The saved successfully popup did not appear");
	}

	@FindBy(xpath = "//i[@data-icon-name='Add']/following-sibling::span[text()='Job Title']")
	private WebElement addjobtitle;
	@FindBy(xpath = "//input[@placeholder='Enter Job Title']")
	private WebElement enterjobtitle;
	@FindBy(xpath = "//div[contains(text(),'Add Job Title')]/../following::button[@title='Close']")
	private WebElement closeaddjobtitle;
	@FindBy(xpath = "//div[contains(text(),'Job Title')]/../following::button[@title='Close']")
	private WebElement closejobtitle;
	@FindBy(xpath = "//span[contains(text(),'Sync Job Title from M365')]")
	private WebElement syncjobtitle;
	
	public void Add_JobTitle(String Jobtitle) throws InterruptedException {
		jobtitle.click();
		SoftAssert soft = new SoftAssert();
		globalsearch.sendKeys(Jobtitle);

		try {
			String text = getColumn1.getText();
			if (text.equals(Jobtitle)) {
				System.out.println("The JobTitle = " + Jobtitle + " is already present");
				Thread.sleep(3000);
			}
		} catch (Exception e) {
			add.click();
			addjobtitle.click();
			enterjobtitle.click();
			enterjobtitle.sendKeys(Jobtitle);
		}
		if (activetoggle.getAttribute("class").contains("is-checked is-enabled")) {
			System.out.println("Active Toggle already enabled");
		} else {
			activetoggle.click();
		}
		savebtn.click();
		soft.assertTrue(scsmsg.isDisplayed(), "The saved successfully popup did not appear");
		Thread.sleep(3500);
		Actions action = new Actions(driver);
		action.moveToElement(clearsearch).click(clearsearch).build().perform();
//		clearsearch.click();
		Thread.sleep(1500);
		globalsearch.click();
		globalsearch.sendKeys(Jobtitle);
		String text = getColumn1.getText();
		if (text.equals(Jobtitle)) {
			System.out.println("The Jobtitle = " + Jobtitle + " is added succesfully");
			Thread.sleep(3000);
		}
		else	{
			System.out.println("The added JobTitle = " + Jobtitle + " is not found");
		}

	}

	public void Sync_JobTitle() throws InterruptedException {
		jobtitle.click();
		syncjobtitle.click();
		confirmbtn.click();
		Thread.sleep(5999);
		Assert.assertTrue((scsmsg.isDisplayed()), "Synced successfully popup did not appear");
	}

	public void Add_Bulk_JobTitle() throws IOException, InterruptedException {
		SoftAssert soft = new SoftAssert();
		jobtitle.click();
		add.click();
		addbulkdepartment.click();
		bulkattach.click();
		Thread.sleep(2500);
		Runtime.getRuntime()
				.exec("C:\\Users\\KushalD\\OneDrive - Cubic Logics\\ET365\\AutoIT uploads\\BulkJobTitle.exe");
		Thread.sleep(3333);
		bulkuploadbtn.click();
		soft.assertTrue(scsmsg.isDisplayed(), "The saved successfully popup did not appear");

	}

	public void Edit_JobTitle(String Jobtitle, String EditJobtitle) throws InterruptedException	{
		globalsearch.sendKeys(Jobtitle);
		SoftAssert soft = new SoftAssert();
		try {
			String text = getColumn1.getText();
			if (text.equals(Jobtitle)) {	
				editicon.click();
				Thread.sleep(3000);
			}
		}
			catch (Exception e) {
				System.out.println("The Jobtitle = " + Jobtitle+" is not present");
			}
		enterjobtitle.click();
		enterjobtitle.clear();
		enterjobtitle.sendKeys(EditJobtitle);
		updatebtn.click();
		soft.assertTrue(scsmsg.isDisplayed(), "The saved successfully popup did not appear");
		Thread.sleep(2222);
		globalsearch.sendKeys(EditJobtitle);
		String text = getColumn1.getText();
		if (text.equals(EditJobtitle)) {
			    System.out.println("The Jobtitle = " + EditJobtitle+" is updated successfully");
                Thread.sleep(3000);
		}
                else  {
                	System.out.println("The Jobtitle = " + EditJobtitle+" is not updated successfully");
                }
				
	}
	
	public void Delete_Jobtitle(String Jobtitle) throws InterruptedException	{
		SoftAssert soft = new SoftAssert();
		jobtitle.click();
		globalsearch.sendKeys(Jobtitle);
		String text = getColumn1.getText();
		if (text.equals(Jobtitle)) {	
			deleteicon.click();
		}
		else	{
			System.out.println("The Jobtitle = " + Jobtitle+" is not present");
		}
		confirmbtn.click();
		soft.assertTrue(scsmsg.isDisplayed(), "The saved successfully popup did not appear");
		Thread.sleep(2202);
		clearsearch.click();
		globalsearch.sendKeys(Jobtitle);
		String text1 = getColumn1.getText();
		if (text1.equals(Jobtitle)) {	
			System.out.println("The Jobtitle = " + Jobtitle+" has been deleted successfully");
		}
		else	{
			System.out.println("The Jobtitle = " + Jobtitle+" is not deleted");
		}
		
	}
	@FindBy(xpath = "//span[contains(text(),'Sync Location from M365')]")
	private WebElement synclocation;
	@FindBy(xpath = "//span[text()='Job Title']")
	private WebElement jobtitle;
	@FindBy(xpath = "//span[text()='Location']")
	private WebElement location;
	@FindBy(xpath = "//i[@data-icon-name='Add']/following-sibling::span[text()='Location']")
	private WebElement addlocation;
	@FindBy(xpath = "//input[@placeholder='Enter Location']")
	private WebElement enterlocation;
	@FindBy(xpath = "(//div[contains(text(),'Add Location')]/../following::button[@title='Close'])[2]")
	private WebElement closeaddlocation;
	@FindBy(xpath = "(//div[contains(text(),'Add Location')]/../following::button[@title='Close'])[1]")
	private WebElement closelocation;
	@FindBy(xpath = "//div[contains(text(),'Edit Location')]/../following::button[@title='Close']")
	private WebElement closeeditlocation;
	
	
	public void Enable_Location() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(enableLocation));
		enableLocation.click();
		
		if(locationToggle.getAttribute("aria-checked").contains("true")) {
			System.out.println("Location feature is already enabled");
		}
		else {
			locationToggle.click();
			savebtn.click();
			System.out.println("Location Toggle is enabled now");
		}
		
	}
	
	public void Display_Location() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(displaylocation));
		displaylocation.click();
		
	}
	
	
	public void Add_Location(String Location) throws InterruptedException {
		location.click();
		SoftAssert soft = new SoftAssert();
		globalsearch.sendKeys(Location);

		try {
			String text = getColumn1.getText();
			if (text.equals(Location)) {
				System.out.println("The Location = " + Location + " is already present");
				Thread.sleep(3000);
				return;
			}
		} catch (Exception e) {
			add.click();
			addlocation.click();
			enterlocation.click();
			enterlocation.sendKeys(Location);
		}
		if (activetoggle.getAttribute("class").contains("is-checked is-enabled")) {
			System.out.println("Active Toggle already enabled");
		} else {
			activetoggle.click();
		}
		savebtn.click();
		soft.assertTrue(scsmsg.isDisplayed(), "The saved successfully popup did not appear");
		Thread.sleep(2500);
		clearsearch.click();
		globalsearch.sendKeys(Location);
		String text = getColumn1.getText();
		if (text.equals(Location)) {
			System.out.println("The Location = " + Location + " is added succesfully");
			Thread.sleep(3000);
		}
		else	{
			System.out.println("The added Location = " + Location + " is not found");
		}

	}

	public void Sync_Location() throws InterruptedException {
		location.click();
		synclocation.click();
		confirmbtn.click();
		Thread.sleep(5999);
		Assert.assertTrue((scsmsg.isDisplayed()), "Synced successfully popup did not appear");
	}
	
	public ApprovalPage MoveToApprovalPage() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(expandsidenav));
		expandsidenav.click();
		wait.until(ExpectedConditions.elementToBeClickable(administrationdrpdwn));
		administrationdrpdwn.click();
		wait.until(ExpectedConditions.elementToBeClickable(approvalflow));
		approvalflow.click();
		
		return new ApprovalPage(driver);
	}

	public void Add_Bulk_Location() throws IOException, InterruptedException {
		SoftAssert soft = new SoftAssert();
		location.click();
		add.click();
		addbulkdepartment.click();
		bulkattach.click();
		Thread.sleep(2500);
		Runtime.getRuntime()
				.exec("C:\\Users\\KushalD\\OneDrive - Cubic Logics\\ET365\\AutoIT uploads\\BulkLocations.exe");
		Thread.sleep(3333);
		bulkuploadbtn.click();
		soft.assertTrue(scsmsg.isDisplayed(), "The saved successfully popup did not appear");

	}

	public void Edit_Location(String Location, String EditLocation) throws InterruptedException	{
		globalsearch.sendKeys(Location);
		SoftAssert soft = new SoftAssert();
		try {
			String text = getColumn1.getText();
			if (text.equals(Location)) {	
				editicon.click();
				Thread.sleep(3000);
			}
		}
			catch (Exception e) {
				System.out.println("The Location = " + Location+" is not present");
			}
		enterlocation.click();
		enterlocation.clear();
		enterlocation.sendKeys(EditLocation);
		updatebtn.click();
		soft.assertTrue(scsmsg.isDisplayed(), "The saved successfully popup did not appear");
		Thread.sleep(2222);
		globalsearch.sendKeys(EditLocation);
		String text = getColumn1.getText();
		if (text.equals(EditLocation)) {
			    System.out.println("The Location = " + EditLocation+" is updated successfully");
                Thread.sleep(3000);
		}
                else  {
                	System.out.println("The Location = " + EditLocation+" is not updated successfully");
                }
				
	}
	
	public void Delete_Location(String Location) throws InterruptedException	{
		SoftAssert soft = new SoftAssert();
		location.click();
		globalsearch.sendKeys(Location);
		String text = getColumn1.getText();
		if (text.equals(Location)) {	
			deleteicon.click();
		}
		else	{
			System.out.println("The Location = " + Location+" is not present");
		}
		confirmbtn.click();
		soft.assertTrue(scsmsg.isDisplayed(), "The saved successfully popup did not appear");
		Thread.sleep(2202);
		clearsearch.click();
		globalsearch.sendKeys(Location);
		String text1 = getColumn1.getText();
		if (text1.equals(Location)) {	
			System.out.println("The Location = " + Location+" has been deleted successfully");
		}
		else	{
			System.out.println("The Location = " + Location+" is not deleted");
		}
		
	}
	@FindBy(xpath = "(//i[@title='Edit'])[1]")
	private WebElement firstedit;
	@FindBy(xpath = "(//i[@title='Delete'])[1]")
	private WebElement firstdelete;
	@FindBy(xpath = "//div[contains(text(),'Edit Department')]/../following::button[@title='Close']")
	private WebElement closeditdepartment;
	@FindBy(xpath = "//div[contains(text(),'Edit Job title')]/../following::button[@title='Close']")
	private WebElement closeeditjobtitle;
	@FindBy(xpath = "//span[text()='Bulk Delete']")
	private WebElement bulkdelete;
	@FindBy(xpath = "(//i[@data-icon-name='CircleRing'])[1]")
	private WebElement selectall;
	@FindBy(xpath = "//span[text()='Update']")
	private WebElement updatebtn;
	@FindBy(xpath = "//i[@data-icon-name='Delete']")
	private WebElement deleteicon;
	@FindBy(xpath="//div[@data-automation-key='column1']//span[contains(@class,'css')]")
	private WebElement getColumn1;
//	@FindBy(xpath="")
//	private WebElement;
//	@FindBy(xpath="")
//	private WebElement;
	@FindBy(xpath = "//span[text()='Budget Limit']")
	private WebElement budgetlimit;
	@FindBy(xpath = "//label[@title='Department']/../..//button[@type='button']")
	private WebElement budgetlimitDepartment;
	@FindBy(xpath = "//label[@title='Cost center']/../..//button[@type='button']")
	private WebElement budgetlimitCostcenter;
	@FindBy(xpath = "//label[@title='Location']/../..//button[@type='button']")
	private WebElement budgetlimitLocation;
	@FindBy(xpath = "//label[@title='Project']/../..//button[@type='button']")
	private WebElement budgetlimitProject;
	@FindBy(xpath = "//label[@title='Approver(s)']/../..//button[@type='button']")
	private WebElement budgetlimitApprover;
	
	
	public void Enable_Budget_Limit_For_CostCenter(String Department) throws InterruptedException {
		budgetlimit.click();
		
		if (budgetlimitCostcenter.getAttribute("aria-checked").contains("true")) {
			System.out.println("Budget Limit for Department is already enabled");
		}
		else {
			budgetlimitCostcenter.click();
			savebtn.click();
			System.out.println("Budget Limit for Department is enabled now");
		}
			
		}
	
	public void Enable_Budget_Limit_For_Location(String Department) throws InterruptedException {
		budgetlimit.click();
		
		if (budgetlimitLocation.getAttribute("aria-checked").contains("true")) {
			System.out.println("Budget Limit for Department is already enabled");
		}
		else {
			budgetlimitLocation.click();
			savebtn.click();
			System.out.println("Budget Limit for Department is enabled now");
		}
			
		}
	
	public void Enable_Budget_Limit_For_Department(String Department) throws InterruptedException {
		budgetlimit.click();
		
		if (budgetlimitDepartment.getAttribute("aria-checked").contains("true")) {
			System.out.println("Budget Limit for Department is already enabled");
		}
		else {
			budgetlimitDepartment.click();
			savebtn.click();
			System.out.println("Budget Limit for Department is enabled now");
		}
			
		}
	
	public void Enable_Budget_Limit_For_Project(String Department) throws InterruptedException {
		budgetlimit.click();
		
		if (budgetlimitProject.getAttribute("aria-checked").contains("true")) {
			System.out.println("Budget Limit for Department is already enabled");
		}
		else {
			budgetlimitProject.click();
			savebtn.click();
			System.out.println("Budget Limit for Department is enabled now");
		}
			
		}
	
	public void Enable_Budget_Limit_For_Approver(String Department) throws InterruptedException {
		
		
		budgetlimit.click();
		
		if (budgetlimitApprover.getAttribute("aria-checked").contains("true")) {
			System.out.println("Budget Limit for Department is already enabled");
		}
		else {
			budgetlimitApprover.click();
			savebtn.click();
			System.out.println("Budget Limit for Department is enabled now");
		}
	}
	
	
	public void Disable_Budget_Limit_For_CostCenter(String Department) throws InterruptedException {
		budgetlimit.click();
		
		if (budgetlimitCostcenter.getAttribute("aria-checked").contains("true")) {
			budgetlimitCostcenter.click();
			savebtn.click();
			System.out.println("Budget Limit for Cost Center is disabled now");
		}
		else {
			System.out.println("Budget Limit for Cost Center is already disabled");
		}
			
		}
	
	public void Disable_Budget_Limit_For_Location(String Department) throws InterruptedException {
		budgetlimit.click();
		
		if (budgetlimitLocation.getAttribute("aria-checked").contains("true")) {
			budgetlimitLocation.click();
			savebtn.click();
			System.out.println("Budget Limit for Location is disabled now");
		}
		else {
			System.out.println("Budget Limit for Location is already disabled");
		}
			
		}
	
	public void Disable_Budget_Limit_For_Department(String Department) throws InterruptedException {
		
		
		budgetlimit.click();
		
		if (budgetlimitDepartment.getAttribute("aria-checked").contains("true")) {
			budgetlimitDepartment.click();
			savebtn.click();
			System.out.println("Budget Limit for Department is disabled now");
		}
		else {
			System.out.println("Budget Limit for Department is already disabled");
		}
		
	}
		public void Disable_Budget_Limit_For_Project(String Department) throws InterruptedException {
			
			
			budgetlimit.click();
			
			if (budgetlimitProject.getAttribute("aria-checked").contains("true")) {
				budgetlimitProject.click();
				savebtn.click();
				System.out.println("Budget Limit for Project is disabled now");
			}
			else {
				System.out.println("Budget Limit for Project is already disabled");
			}
		}
		
		
		public void Disable_Budget_Limit_For_Approver(String Department) throws InterruptedException {
			
			
			budgetlimit.click();
			
			if (budgetlimitApprover.getAttribute("aria-checked").contains("true")) {
				budgetlimitApprover.click();
				savebtn.click();
				System.out.println("Budget Limit for Approver is disabled now");
			}
			else {
				System.out.println("Budget Limit for Approver is already disabled");
			}
		}
		
		public void Close_Budget_Limit_Panel() throws InterruptedException {
			budgetlimit.click();
			closeButton.click();
			System.out.println("Budget limit panel is closed");
			Thread.sleep(2000);
		}
		
		public void Add_Department_with_Budget_Limit() {
			
			selectdepartment.click();
			adddepartment.click();
			
			
			
		}

	
	
	}
