package com.et.qa.base;

import java.io.File;
import java.io.FileInputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.et.qa.pages.AdministrationPage;
import com.et.qa.pages.ApprovalPage;
import com.et.qa.pages.DebugAttachHelper;
import com.et.qa.pages.DebugUser;
import com.et.qa.pages.DebugUserContext;
import com.et.qa.pages.DebuggerPortResolver;
import com.et.qa.pages.DriverManagerr;
import com.et.qa.pages.HomePage;
import com.et.qa.pages.LoginPage;
import com.et.qa.pages.ReportsPage;
import com.et.qa.pages.SettingsPage;
import com.et.qa.utils.Utilities;

public class Base {

	public static WebDriver driver;
	public Properties prop;
	public Properties dataProp;
	public LoginPage login;
	public AdministrationPage admin;
	public HomePage home;
	public SettingsPage page;
	public ReportsPage report;
	public ApprovalPage approval;

	public Base() {

		prop = new Properties();
		File propFile = new File(
				System.getProperty("user.dir") + "\\src\\main\\java\\com\\et\\qa\\config\\config.properties");

		dataProp = new Properties();
		File dataPropFile = new File(
				System.getProperty("user.dir") + "\\src\\main\\java\\com\\et\\qa\\testdata\\testdata.properties");

		try {
			FileInputStream dataFis = new FileInputStream(dataPropFile);
			dataProp.load(dataFis);
		} catch (Throwable e) {
			e.printStackTrace();
		}

		try {
			FileInputStream fis = new FileInputStream(propFile);
			prop.load(fis);
		} catch (Throwable e) {
			e.printStackTrace();
		}

	}

	@SuppressWarnings("unchecked")
	protected void ensureDriver() {
		if (driver != null)
			return;

		String browserName = prop.getProperty("browserName", "chrome");
		DebugUser desiredUser = DebugUserContext.get();
		Integer port = DebuggerPortResolver.resolvePort(desiredUser);

		try {
			boolean attachMode = false;

			if ("chrome".equalsIgnoreCase(browserName)) {

				ChromeOptions options = new ChromeOptions();
				options.addArguments("--remote-allow-origins=*");
				options.addArguments("--disable-notifications");
				options.addArguments("--no-sandbox");
				options.addArguments("--disable-gpu");
				options.addArguments("--disable-dev-shm-usage");
				
				attachMode = (port != null);

				if (attachMode) {

					DebugAttachHelper.ensureChromeRunning(desiredUser);

					if (!waitForDevTools(port, 8000)) {
						throw new RuntimeException("DevTools not reachable on ws://localhost:" + port);
					}

					// ✅ Attach to the manually opened Chrome instance
					options.setExperimentalOption("debuggerAddress", "localhost:" + port);
					log("✅ Attaching to Chrome on port " + port + " for user: " + desiredUser);

				} else {
					options.addArguments("--start-maximized");
					log("✅ Launching fresh Chrome instance (no attach mode).");
				}

				// ✅ Explicit ChromeDriver path
//				System.setProperty("webdriver.chrome.driver",
//						"C:\\Users\\ShasidharAvula(INT)\\OneDrive - Cubic Logics\\ExpenseTracker365\\Drivers\\chromedriver.exe");

				// ✅ CDP fallback (Chrome 146 has no matching CDP from Selenium)
//				try {
//					options.setCapability("se:cdpVersion", "v120");
//				} catch (Exception ignored) {
//				}

				driver = new ChromeDriver(options);
				DriverManagerr.setDriver(driver);

				if (!attachMode) {
					try {
						driver.manage().window().maximize();
					} catch (Exception ignored) {
					}
				}
			}

			else if ("firefox".equalsIgnoreCase(browserName)) {
				driver = new FirefoxDriver();
				DriverManagerr.setDriver(driver);
				try {
					driver.manage().window().maximize();
				} catch (Exception ignored) {
				}
			}

			else if ("edge".equalsIgnoreCase(browserName)) {
				EdgeOptions opt = new EdgeOptions();
				opt.addArguments("--guest");
				driver = new EdgeDriver(opt);
				DriverManagerr.setDriver(driver);
				try {
					driver.manage().window().maximize();
				} catch (Exception ignored) {
				}
			}

			else if ("safari".equalsIgnoreCase(browserName)) {
				driver = new SafariDriver();
				DriverManagerr.setDriver(driver);
			}

			else {
				throw new IllegalArgumentException("Unknown browserName: " + browserName);
			}

			String url = prop.getProperty("Appurl");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

			if (attachMode) {
				focusExistingTabOrNavigate(driver, url, true);
			}

			wait.until(d -> "complete".equals(((JavascriptExecutor) d).executeScript("return document.readyState")));

		} catch (Exception e) {
			logError("❌ ensureDriver failed: " + e.getClass().getSimpleName() + " - " + e.getMessage(), e);
			throw (e instanceof RuntimeException) ? (RuntimeException) e : new RuntimeException(e);
		}
	}

	private boolean waitForDevTools(int port, int timeoutMs) {
		long end = System.currentTimeMillis() + timeoutMs;
		while (System.currentTimeMillis() < end) {
			try {
				URL url = new URL("http://localhost:" + port + "/json");
				HttpURLConnection conn = (HttpURLConnection) url.openConnection();
				conn.setConnectTimeout(500);
				conn.setReadTimeout(500);
				if (conn.getResponseCode() == 200) {
					return true;
				}
			} catch (Exception ignored) {
			}
			sleepQuiet(300);
		}
		return false;
	}

	private void log(String msg) {
		System.out.println("[Driver] " + msg);
	}

	private void logError(String msg, Throwable t) {
		System.err.println("[Driver][ERROR] " + msg);
		t.printStackTrace();
	}

	private boolean focusExistingTabOrNavigate(WebDriver driver, String targetUrl, boolean closeBlankNewTabs) {
		// Give ChromeDriver a brief moment to finish tab creation
		sleepQuiet(300);

		Set<String> handles = driver.getWindowHandles();
		String normalizedTarget = normalizeUrl(targetUrl);

		String foundHandle = null;
		for (String h : handles) {
			try {
				driver.switchTo().window(h);
				String u = safeGetUrl(driver);
				if (u != null && !u.isBlank()) {
					if (normalizeUrl(u).startsWith(normalizedTarget)) {
						foundHandle = h;
						break;
					}
				}
			} catch (Exception ignored) {
			}
		}

		if (foundHandle != null) {
			if (closeBlankNewTabs) {
				// Close any obviously blank/new-tab pages that aren't the one we want
				for (String h : new ArrayList<>(handles)) {
					if (!h.equals(foundHandle)) {
						try {
							driver.switchTo().window(h);
							String u = safeGetUrl(driver);
							if (isBlankLike(u)) {
								try {
									driver.close();
								} catch (Exception ignored) {
								}
							}
						} catch (Exception ignored) {
						}
					}
				}
			}
			driver.switchTo().window(foundHandle);
			return true;
		} else {
			// Not found — reuse the current tab (no additional tabs will be created here)
			try {
				driver.switchTo().window(driver.getWindowHandle());
			} catch (Exception ignored) {
			}
			driver.get(targetUrl);
			return false;
		}
	}

	private String safeGetUrl(WebDriver driver) {
		try {
			return driver.getCurrentUrl();
		} catch (Exception e) {
			return null;
		}
	}

	private String normalizeUrl(String raw) {
		if (raw == null)
			return "";
		String u = raw.trim();
		// We compare scheme+host+path (ignore query/hash and trailing '/')
		try {
			java.net.URL url = new java.net.URL(u);
			String proto = url.getProtocol().toLowerCase();
			String host = url.getHost().toLowerCase();
			String path = url.getPath().replaceAll("/+$", ""); // strip trailing slashes
			return proto + "://" + host + path;
		} catch (Exception e) {
			return u.toLowerCase().replaceAll("/+$", "");
		}
	}

	private boolean isBlankLike(String u) {
		if (u == null)
			return true;
		String x = u.toLowerCase();
		return x.startsWith("about:blank") || x.startsWith("chrome://newtab") || x.startsWith("chrome://new-tab-page")
				|| x.startsWith("data:");
	}

	private void sleepQuiet(long ms) {
		try {
			Thread.sleep(ms);
		} catch (InterruptedException ignored) {
		}
	}

	public WebDriver initializeBrowserAndOpenApplicationURL(String browserName) {

		if (browserName.equalsIgnoreCase("chrome")) {

			System.setProperty("webdriver.http.factory", "jdk-http-client");
			driver = new ChromeDriver();

		} else if (browserName.equalsIgnoreCase("firefox")) {
			System.setProperty("webdriver.firefox.logfile", "NUL");
//			System.setProperty(FirefoxDriver.SystemProperty.BROWSER_LOGFILE, "null");
			driver = new FirefoxDriver();

		} else if (browserName.equalsIgnoreCase("edge")) {

			driver = new EdgeDriver();

		} else if (browserName.equalsIgnoreCase("safari")) {

			driver = new SafariDriver();

		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Utilities.IMPLICIT_WAIT_TIME));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Utilities.PAGE_LOAD_TIME));
		driver.get(prop.getProperty("Appurl"));

		return driver;

	}

	public WebDriver initializeBrowserAndOpenOutlookURL(String browserName) {

		if (browserName.equalsIgnoreCase("chrome")) {

			driver = new ChromeDriver();

		} else if (browserName.equalsIgnoreCase("firefox")) {
			System.setProperty(FirefoxDriver.SystemProperty.BROWSER_LOGFILE, "null");
			driver = new FirefoxDriver();

		} else if (browserName.equalsIgnoreCase("edge")) {

			driver = new EdgeDriver();

		} else if (browserName.equalsIgnoreCase("safari")) {

			driver = new SafariDriver();

		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Utilities.IMPLICIT_WAIT_TIME));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Utilities.PAGE_LOAD_TIME));
		driver.get(prop.getProperty("Outlookurl"));

		return driver;

	}

	public WebDriver Quit() {

		driver.quit();
		return driver;
	}

	public void loginAsUser() throws InterruptedException {
		login = new LoginPage(driver);
		login.Login(prop.getProperty("UserMail"), prop.getProperty("UserPassword"));

	}

	public void loginAsAdmin() throws InterruptedException {
		login = new LoginPage(driver);
		login.Login(prop.getProperty("AdminEmail"), prop.getProperty("AdminPassword"));

	}

	public void loginAsMoM() throws InterruptedException {
		login = new LoginPage(driver);
		login.Login(prop.getProperty("ManagerOfManagerEmail"), prop.getProperty("ManagerOfManagerPassword"));
	}

	public void loginAsManager() throws InterruptedException {
		login = new LoginPage(driver);
		login.Login(prop.getProperty("ManagerEmail"), prop.getProperty("ManagerPassword"));
	}

	public void loginAsHR() throws InterruptedException {
		login = new LoginPage(driver);
		login.Login(prop.getProperty("HREmail"), prop.getProperty("HRPassword"));
	}

	public void loginAsManagerEmailTwo() throws InterruptedException {
		login = new LoginPage(driver);
		login.Login(prop.getProperty("ManagerEmailTwo"), prop.getProperty("ManagerPasswordTwo"));
	}

	public void untilClickable(WebElement element) {
		new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(element));
	}

	protected void loginAsAdminDebugger() {
		DebugUserContext.set(DebugUser.ADMIN_ISAIAH);
		ensureDriver(); // initializes and attaches to Isaiah's debugger
		// Now proceed with your login/navigation if needed
	}

	protected void loginAsJoniDebugger() {

		DebugUserContext.set(DebugUser.USER_JONI);
		ensureDriver();

	}

	public void toSettingsPage() {
		login = new LoginPage(driver);
		page = login.MoveToSettingsPage();

	}

	public void toHomePage() {
		login = new LoginPage(driver);
		home = login.MoveToHomePage();

	}

	public void toAdministrationPage() {
		login = new LoginPage(driver);
		admin = login.MoveToAdministrationPage();

	}

	public void toReportsPage() {
		login = new LoginPage(driver);
		home = login.MoveToHomePage();
		report = login.MoveToReportsPage();

	}

	public void initPages() {

		if (driver == null) {
			throw new RuntimeException("Driver not initialized before page creation");
		}

		page = new SettingsPage(driver);
		admin = new AdministrationPage(driver);
		approval = new ApprovalPage(driver);
		home = new HomePage(driver);

	}

}
