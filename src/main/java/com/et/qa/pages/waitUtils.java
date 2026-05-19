package com.et.qa.pages;

import java.time.Duration;
import java.time.LocalDate;

import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.netty.handler.timeout.TimeoutException;

public class waitUtils {
	


    private WebDriver driver;
    private WebDriverWait wait;


    public waitUtils(WebDriver driver, Duration duration) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, duration);

    }

    @FindBy(xpath = "//div[@role='menu']//div")
	private List<WebElement> dropdownSelection;
    
    @FindBy(xpath = "//div[@role='menu']//div//span")
    private List<WebElement> dropdownSelection2;

    @FindBy(xpath = "//div[@role='dialog']//button[@aria-label='Close this dialog']")
	private WebElement closeThisDialog;

    @FindBy(xpath = "//button[@aria-label='Close']")
	private WebElement closeButton;

	@FindBy(xpath = "//div[@id='SettingModals-DismissRegular_div']")
	private WebElement closeButtonForSettings;

	@FindBy(xpath = "//div[@data-sp-feature-tag='TimeOffManagerWebPart web part (Time-off Manager 365)']")
	private WebElement webpartTOM;
	
	@FindBy(xpath = "//span[contains(text(),'This request has been cancelled')]")
	private WebElement requestAlreadyCancelled;
	
	@FindBy(xpath = "//span[contains(text(),'This request has been rejected')]")
	private WebElement requestAlreadyRejected;

    public void waitForElementVisible(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public void waitForElementClickable(WebElement clickable) {
        wait.until(ExpectedConditions.elementToBeClickable(clickable));
    }

    public void selectTitleFromDropdown(String titleText) {
		List<WebElement> titleOptions = dropdownSelection;

		for (WebElement option : titleOptions) {
			if (option.getText().trim().equalsIgnoreCase(titleText)) {
				option.click();
				break;
			}
		}
	}

	public void selectTitleFromDropdown2(String titleText) {
		
		List<WebElement> dropdownSelectionOptions = driver.findElements(By.xpath("//div[@role='menu']//div"));

		if (dropdownSelectionOptions == null || dropdownSelectionOptions.isEmpty()) {
			System.out.println("Dropdown options are not available.");
			return;
		}

		for (WebElement option : dropdownSelectionOptions) {
			String optionTitle = option.getAttribute("title");
			if (optionTitle != null && optionTitle.trim().equalsIgnoreCase(titleText)) {
				option.click();
				break;
			}
		}

	}
    
    public void Refresh() {

		driver.navigate().refresh();
	}

    public void waitUntilPopupCloses() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.invisibilityOf(closeThisDialog));
	}

    public void waitForJsScrollIntoView(WebElement element) {

		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOf(element));

			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView(true);", element);
		} catch (Exception e) {
			System.out.println("Failed to scroll element into view: " + e.getMessage());
		}

	}

    public void waitForPopupToClose() {

		By popupLocator = By.xpath("//div[@id='tm365npm-settmodals-2']");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(4));

		try {
			// Wait until the popup is invisible
			wait.until(ExpectedConditions.invisibilityOfElementLocated(popupLocator));
			System.out.println("Popup is already closed or became invisible.");
		} catch (TimeoutException e) {
			System.out.println("Popup is still visible. Attempting to close it...");

			try {
				if (closeButtonForSettings.isDisplayed()) {
					waitForActionClick(closeButtonForSettings);
				} else if (closeButton.isDisplayed()) {
					waitForActionClick(closeButton);
				}
			} catch (Exception ex) {
				System.out.println("Unable to close the popup: " + ex.getMessage());
			}

		}
	}

public void waitForActionClick(WebElement element) {

		Actions action = new Actions(driver);
	//	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(element));
		action.moveToElement(element).click(element).build().perform();


	}

	public boolean isDisplayed(WebElement element) {
		try {
			return element.isDisplayed();
		} catch (Exception e) {
			return false;
		}
		
		

	}
	
	public boolean isDisplayedAndEnabled(WebElement element) {
		try {
			return element.isDisplayed()&&element.isEnabled();
		} catch (Exception e) {
			return false;
		}

	}
	
	public void waitForClickEnter(WebElement element) {
		
		try {
			Actions action = new Actions(driver);
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(element));
			
			action.moveToElement(element).click(element).sendKeys(Keys.ENTER).build().perform();
		}catch(Exception e){
			System.out.println("Not able to click ENTER");
		}
		
	}
	

	public void closeCurrentTab() {
		driver.close();
		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(0)); // Switch back to main tab
	}

	public void clearField(WebElement element) {
		try {
			
			if (element.isDisplayed() && element.isEnabled()) {
				element.clear(); // Clears the field
			//	System.out.println("Field cleared successfully.");
			} else {
				System.out.println("Field is not interactable.");
			}
		} catch (NoSuchElementException e) {
			System.out.println("Element not found: " + element);
		} catch (Exception e) {
			System.out.println("Error while clearing field: " + e.getMessage());
		}
	}

	public void waitUntilClickAndType(WebElement element, String text) {
        try {
        	Actions action = new Actions(driver);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(element));


            action.moveToElement(element)
                   .click(element)
                   .sendKeys(text)
                   .build()
                   .perform();
        } catch (Exception e) {
            System.out.println("Failed to click and type: " + e.getMessage());
        }
    }


	public WebElement getTOMPage() {
		waitUntilVisible(webpartTOM);
		return webpartTOM;
	}


	public void isPopupDisplayed(WebElement popupElement) {
        try {
        	
            waitForPopup(popupElement);
            String popUpText = popupElement.getText().trim();
            System.out.println("Validation popup is: " + popUpText);

        } catch (Exception e) {
            System.out.println("Popup not displayed: " + e.getMessage());
        }
    }


	public void waitUntilVisible(WebElement element) {

		new WebDriverWait(driver, Duration.ofSeconds(20)).until(ExpectedConditions.visibilityOf(element));

	}
	
	public void waitForPopup(WebElement element) {

		new WebDriverWait(driver, Duration.ofSeconds(2)).until(ExpectedConditions.visibilityOf(element));


	}

	public void clickWhenClickable(WebElement element) {

		new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(element))
				.click();

	}
	
	public WebElement findElementByExactText(String text) {
		String xpath = "//*[text()='" + text + "']";
		return driver.findElement(By.xpath(xpath));
	}



	public static void waitForPageToLoad(WebDriver driver, WebElement contentLocator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));


		 try {
		        wait.until(d -> {
		            Object readyState = ((JavascriptExecutor) d).executeScript("return document.readyState");
		            return "complete".equals(readyState); // safe null check
		        });

		        wait.until(ExpectedConditions.visibilityOf(contentLocator));

		    } catch (Exception e) {
		        System.err.println("Page failed to load within the configured timeout period.");
		    //    System.err.println("Error: " + e.getClass().getSimpleName() + " - " + e.getMessage());
			// e.printStackTrace();
		}

	}

	public boolean isRequestInvalid() {
		return isDisplayed(requestAlreadyCancelled) || isDisplayed(requestAlreadyRejected);
	}

public static String convertMonthToNumber(String monthText) {
    if (monthText == null) return "0"; // handle null input

    switch (monthText.toLowerCase()) {
        case "jan": return "1";
        case "feb": return "2";
        case "mar": return "3";
        case "apr": return "4";
        case "may": return "5";
        case "jun": return "6";
        case "jul": return "7";
        case "aug": return "8";
        case "sep": return "9";
        case "oct": return "10";
        case "nov": return "11";
        case "dec": return "12";
        default: return "0"; 
    }
}


//public LocalDate parseDate(String dateStr) {
//    String[] formats = {
//        "M/d/yyyy", "d/M/yyyy", "yyyy-MM-dd", "MMMM d, yyyy"
//    };
//    for (String format : formats) {
//        try {
//            return LocalDate.parse(dateStr, DateTimeFormatter.ofPattern(format, Locale.ENGLISH));
//        } catch (DateTimeParseException ignored) {}
//    }
//    return null;
//}

//public LocalDate extractDateFromText(String text) {
//    // You can use regex or NLP to extract date-like substrings and try parsing them
//	String[] possibleDates = text.split(" "); // Simplified
//	for (String part : possibleDates) {
//		LocalDate date = parseDate(part.replaceAll("[^0-9a-zA-Z/,-]", ""));
//		if (date != null)
//			return date;
//	}
//	return null;
//}

public boolean isElementDisplayed(By locator) {
	List<WebElement> elements = driver.findElements(locator);
	return !elements.isEmpty() && elements.get(0).isDisplayed();
}

}
