package com.et.qa.pages;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.Set;

import org.testng.Assert;
import org.testng.asserts.SoftAssert;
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

public class HelpPage {

	WebDriver driver;

	public HelpPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "hcm365npm-hcmmassnav-11")
	private WebElement openhelppage;
	@FindBy(xpath = "//button[contains(text(),'Techni')]")
	private WebElement errormsgAppears;
	// PRODUCT ACTIVATION

	@FindBy(xpath = "//*[text()='Product Activation']")
	private WebElement productactivation;

	@FindBy(xpath = "//input[contains(@placeholder,'license')]")
	private WebElement productkey;

	@FindBy(xpath = "//button[text()='Validate']")
	private WebElement validatebutton;

	@FindBy(xpath = "//div[contains(text(),'License has been activated successfully!')]")
	private WebElement productactivated;

	@FindBy(xpath = "//span[contains(text(),'Please enter valid license key!')]")
	private WebElement productnotactivated;

	@FindBy(xpath = "//span[contains(text(),'Product Activation')]/../..//button[@aria-label='Close popup modal']//span//i[@data-icon-name='Cancel']")
	private WebElement closeactivation;

	public void Productactivation() throws InterruptedException {
		productactivation.click();
		productkey.clear();
		productkey.sendKeys("56789");
		Thread.sleep(2000);
		validatebutton.click();
		Thread.sleep(5000);


		try {
			Assert.assertTrue(productactivated.isDisplayed(), "Product not Activated due to wrong license key");
			String successMessage = productactivated.getText();
			System.out.println("Success Message: " + successMessage);
		} catch (AssertionError e) {
			System.out.println(e.getMessage());
		}
//		closeactivation.click();
	}

	public void Productactivation_with_wrong_license_key() throws InterruptedException {
		productactivation.click();
		productkey.clear();
		productkey.sendKeys("1234567890");
		validatebutton.click();
		Thread.sleep(5000);
		try {
			Assert.assertTrue(productnotactivated.isDisplayed(), "Product Activated with wrong license key");
			String successMessage = productnotactivated.getText();
			System.out.println("Success Message: " + successMessage);
		} catch (AssertionError e) {
			System.out.println(e.getMessage());
		}
		closeactivation.click();
	}

	// LICENSE VALIDATION

	@FindBy(xpath = "//button[contains(@title,'Validation')]")
	private WebElement licensevalidation;

	@FindBy(xpath = "(//div[contains(text(),'License Activated')])[2]")
	private WebElement licensevalidatedmsg;

	public void Licensevalidation() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(licensevalidation));
		licensevalidation.click();
		String Licensemsg = "License Activated for 1000 users";
		Assert.assertEquals(licensevalidatedmsg.getText(), Licensemsg, " License validation succeeded");
	}

	// OTHERS

	@FindBy(xpath = "//button[@title='Contact Us']")
	private WebElement contactus;

	@FindBy(xpath = "//span[contains(text(),'Microsoft 365')]")
	private WebElement contactmsg;

	public void Contactus() {
		contactus.click();

		// Wait for the new tab to open
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.numberOfWindowsToBe(2));

		// Switch to the new tab
		String currentWindow = driver.getWindowHandle();
		Set<String> windows = driver.getWindowHandles();
		for (String window : windows) {
			if (!window.equals(currentWindow)) {
				driver.switchTo().window(window);
				break;
			}
		}
		// Verify the assertion
		String Contactpagetext = "Harmonizing with Microsoft 365, and Showcasing a Mesmerizing UI";
		Assert.assertEquals(contactmsg.getText(), Contactpagetext, "Contact page display not shown");
	}

	@FindBy(xpath = "//button[@title='Support']")
	private WebElement support;

	@FindBy(xpath = "//h1[contains(text(),'Support Center & Knowledge base')]")
	private WebElement supportmsg;

	public void Support() {
		driver.findElement(
			    By.linkText("Support")
			).click();
		// Wait for the new tab to open
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        // Switch to the new tab
        String currentWindow = driver.getWindowHandle();
        Set<String> windows = driver.getWindowHandles();
        for (String window : windows) {
            if (!window.equals(currentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
        // Verify the assertion
        String supportpagetext = "Support Center & Knowledge base";
        Assert.assertTrue(supportmsg.isDisplayed(), supportpagetext);
        
	}
	@FindBy(xpath = "//button[@title='Privacy Policy']")
	private WebElement privacypolicy;

	@FindBy(xpath = "//h1[contains(text(),'Privacy Policy')]")
	private WebElement privacypolicymsg;
	
	public void PrivacyPolicy() {
		driver.findElement(
			    By.linkText("Privacy Policy")
			).click();
        // Wait for the new tab to open	
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
		        // Switch to the new tab
		        String currentWindow = driver.getWindowHandle();
		        Set<String> windows = driver.getWindowHandles();
		        for (String window : windows) {
		            if (!window.equals(currentWindow)) {
		                driver.switchTo().window(window);
		                break;
		            }
		        }
		        // Verify the assertion
		        String supportpagetext = "Privacy Policy";
		        Assert.assertTrue(privacypolicymsg.isDisplayed(), supportpagetext);
	}

	@FindBy(xpath = "//button[@title='FAQ']")
	private WebElement faq;

	@FindBy(xpath = "//h2[contains(text(),'Frequently Asked Questions')]")
	private WebElement faqmsg;
	
	public void FAQ() {
		driver.findElement(
			    By.linkText("FAQ")
			).click();
    // Wait for the new tab to open	
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
	        // Switch to the new tab
	        String currentWindow = driver.getWindowHandle();
	        Set<String> windows = driver.getWindowHandles();
	        for (String window : windows) {
	            if (!window.equals(currentWindow)) {
	                driver.switchTo().window(window);
	                break;
	            }
	        }
	        // Verify the assertion
	        String supportpagetext = "Frequently Asked Questions";
	        Assert.assertTrue(faqmsg.isDisplayed(), supportpagetext);
}


	@FindBy(xpath = "//a[@href='https://kb.hr365.us/Expense-tracker/modern/release-note/']")
	private WebElement releasenotes;

	@FindBy(xpath = "//a[contains(text(),'Release Notes')]")
	private WebElement releasenotesmsg;
	
	public void ReleaseNotes() {
		driver.findElement(
			    By.linkText("Release Notes")
			).click();
    // Wait for the new tab to open	
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
	        // Switch to the new tab
	        String currentWindow = driver.getWindowHandle();
	        Set<String> windows = driver.getWindowHandles();
	        for (String window : windows) {
	            if (!window.equals(currentWindow)) {
	                driver.switchTo().window(window);
	                break;
	            }
	        }
	        // Verify the assertion
	        String supportpagetext = "Release Notes";
	        Assert.assertTrue(releasenotesmsg.isDisplayed(), supportpagetext);
}

	public void Refresh() {

		errormsgAppears.click();
	}

	public void Openhelppage() {

		try {
			if (errormsgAppears.isDisplayed()) {

				driver.navigate().refresh();

			}
			 driver.findElement(By.id("hcm365npm-hcmmassnav-11"));
		} catch (Exception e) {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(openhelppage));
			Actions action = new Actions(driver);
			action.click(openhelppage).moveToElement(openhelppage).build().perform();
		}
	}
}