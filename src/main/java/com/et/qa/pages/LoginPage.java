package com.et.qa.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

//import com.et.qa.pages.SettingsPage;
import com.et.qa.utils.Utilities;

public class LoginPage {

	
	public WebDriver driver;

	@FindBy(xpath = "//input[@type='email']")
	private WebElement emailAddressField;

	@FindBy(xpath = "//input[@type='submit']")
	private WebElement submitButton;

	@FindBy(xpath = "//input[@type='password']")
	private WebElement passwordField;

	@FindBy(xpath = "//input[@value='Sign in']")
	private WebElement signinButton;

	@FindBy(xpath = "//input[@value='Yes']")
	private WebElement popupButtonafterSignin;
	
	@FindBy(xpath = "//button[@id='neterrorTryAgainButton']")
	private WebElement tryAgainButton;

	public LoginPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	public void enterEmailAddress(String emailText) {

		emailAddressField.sendKeys(emailText);

	}

	public void clickSubmitButton() {

		submitButton.click();

	}

	public void enterPassword(String passwordText) {

		passwordField.sendKeys(passwordText);

	}

	public void signinButton() {
		signinButton.click();
	}



	@FindBy(xpath = "(//i[@data-icon-name='Home'])[2]")
	private WebElement Home;
	
	
	public void Login(String Email, String Password) throws InterruptedException {

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Utilities.IMPLICIT_WAIT_TIME_ELEMENTS));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Utilities.PAGE_LOAD_TIME));
		emailAddressField.sendKeys(Email);
		submitButton.click();
		Thread.sleep(3333);
		passwordField.sendKeys(Password);
		signinButton.click();

	}
	
	

//
//	public ValidateMailsPage MoveToValidateMailsPage() {
//
//		 popupButtonafterSignin.click();
//		
//		 return new ValidateMailsPage(driver);
//	}
//	
//	
	
	public static void retryOnTimeout(WebDriver driver, WebElement tryAgainButtonLocator) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(120));

	    for (int attempt = 1; attempt <= 3; attempt++) {
	        try {

	            WebElement tryAgainButton = wait.until(ExpectedConditions.visibilityOf(tryAgainButtonLocator));

	         //   System.out.print("Attempt " + attempt + ": Clicking 'Try Again' button...  ,");
	            tryAgainButton.click();

	            // Optional: wait for page to reload
	            wait.until(d -> ((JavascriptExecutor) d)
	                    .executeScript("return document.readyState").equals("complete"));

	            // Break if no timeout error appears again
	            break;

	        } catch (TimeoutException e) {
	          //  System.out.print(" Attempt " + attempt + ": 'Try Again' button not found or not clickable... ,");
	        }
	    }
	}
	
	
	
	public ApprovalPage MoveToApprovalPage() {

		 popupButtonafterSignin.click();
		 GoToET(driver);
		 return new ApprovalPage(driver);
	}

	public SettingsPage MoveToSettingsPage() {

		 popupButtonafterSignin.click();
		 GoToET(driver);
		 return new SettingsPage(this.driver);
	}
	
	public  HelpPage MoveToHelpPage() {
	    try {
	        popupButtonafterSignin.click();
	        GoToET(driver);
	        return new HelpPage(driver);
	    } catch (Exception e) {
	        System.out.println("Failed to click popup button after sign-in: " + e.getMessage());
	        // You might want to handle this error, for example, by logging or throwing an exception
	        return null;
	    }
	}
	public void GoToET(WebDriver driver) {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    // Wait for main container
	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.cssSelector("div.HCMParentBox")
	    ));

	    By timeOffLocator = By.xpath("//div[contains(@class,'appItem')]//span[normalize-space()='Expense']");
	    By threeDotsLocator = By.cssSelector("span[aria-haspopup='menu']");

	    int maxAttempts = 3;

	    // 🔥 STEP 1: Try direct click (3 times)
	    for (int attempt = 1; attempt <= maxAttempts; attempt++) {
	        try {
	            System.out.println("Direct click attempt: " + attempt);

	            WebElement el = wait.until(
	                    ExpectedConditions.elementToBeClickable(timeOffLocator)
	            );

	            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", el);
	            el.click();

	            System.out.println("Clicked Expense directly");
	            return;

	        } catch (Exception e) {
	            System.out.println("Direct attempt failed: " + attempt);
	            try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
	        }
	    }

	    // 🔥 STEP 2: Try 3 dots menu (ONLY AFTER LOOP)
	    try {
	        System.out.println("Trying 3 dots menu after retries");

	        WebElement threeDots = wait.until(
	                ExpectedConditions.elementToBeClickable(threeDotsLocator)
	        );
	        threeDots.click();

	        WebElement menuItem = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//span[normalize-space()='Expense']")
	                )
	        );

	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", menuItem);
	        menuItem.click();

	        System.out.println("Clicked Expense from 3 dots menu");
	        return;

	    } catch (Exception e) {
	        System.out.println("3 dots fallback failed");
	    }

	    // ❌ FINAL fallback (JS click)
	    try {
	        WebElement el = driver.findElement(timeOffLocator);
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
	        System.out.println("Clicked using JS fallback");
	    } catch (Exception ex) {
	        throw new RuntimeException("Failed to click Expense after all attempts");
	    }
	}
	    
	public HomePage MoveToHomePage() {

		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
			WebElement yesButton = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Yes']")));
			popupButtonafterSignin.click();
			 GoToET(driver);
		} catch (TimeoutException e) {
			// silently skip
		} catch (NoSuchElementException e) {
			// silently skip
		} catch (WebDriverException e) {
			retryOnTimeout(driver, tryAgainButton);
		}

		return new HomePage(driver);

	}

//		
//		public SettingsPage MoveToSettingsPage() {
//
//			 popupButtonafterSignin.click();
//			
//			 return new SettingsPage(driver);
//		}
	public ReportsPage MoveToReportsPage() {

		 popupButtonafterSignin.click();
		
		 return new ReportsPage(driver);
	}
		public HomePage navigate_to_HomePage() {

			 popupButtonafterSignin.click();
			
			 return new HomePage(driver);
		}

		public AdministrationPage MoveToAdministrationPage() {

			 popupButtonafterSignin.click();
			 GoToET(driver);
			
			 return new AdministrationPage(driver);
		}
		
		public ApprovalPage MoveToApprovalFlowPage() {

			 popupButtonafterSignin.click();
			 GoToET(driver);
			 return new ApprovalPage(driver);
		
}	
}

		
		
	
		

