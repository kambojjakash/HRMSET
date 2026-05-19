package com.et.qa.listeners;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.et.qa.pages.DriverManagerr;
import com.et.qa.utils.ExtentReporter;
import com.et.qa.utils.ScreenRecorderUtil;
import com.et.qa.utils.Utilities;

public class MyListeners implements ITestListener {
    
    private WebDriver driver;
    private ExtentReports extentReport;
    private ExtentTest extentTest;

    @Override
    public void onStart(ITestContext context) {
        extentReport = ExtentReporter.generateExtentReport();
    }
    
   

    @Override
    public void onTestStart(ITestResult result) {
        extentTest = extentReport.createTest(result.getName());
        extentTest.log(Status.INFO, result.getName() + " started executing");
    
        
        int priority = result.getMethod().getPriority();
        String className = result.getTestClass().getName();
        
        String GREEN = "\u001B[32m";
        String CYAN = "\u001B[36m";
        String PURPLE = "\u001B[35m";
        String RESET = "\u001B[0m";


        System.out.println(GREEN + "=>Running test: " + result.getMethod().getMethodName() +
        		PURPLE +  " | Module: " + className + CYAN +
                           " | Priority: " + priority + RESET);

        extentTest.log(Status.INFO, "Module: " + className);
        extentTest.log(Status.INFO, "Priority: " + priority);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        if (extentTest != null) {
            extentTest.log(Status.PASS, result.getName() + " got successfully executed");
        }

        // Stop recording if test passes
        try {
//            ScreenRecorderUtil.stopRecording();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

	@Override
	public void onTestFailure(ITestResult result) {

//		WebDriver driver = DriverManagerr.getDriver();
//
//		try {
//			String screenshotPath = Utilities.captureScreenshot(driver, result.getName());
//			if (extentTest != null) {
//				extentTest.addScreenCaptureFromPath(screenshotPath);
//				extentTest.log(Status.INFO, result.getThrowable());
//				extentTest.log(Status.FAIL, result.getName() + " got failed");
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//		}

        // Stop recording if test fails
        
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        if (extentTest != null) {
            extentTest.log(Status.INFO, result.getThrowable());
            extentTest.log(Status.SKIP, result.getName() + " got skipped");
        }

        // Stop recording if test is skipped
        try {
            ScreenRecorderUtil.stopRecording();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        extentReport.flush();

        String pathOfExtentReport = System.getProperty("user.dir") + File.separator + "test-output" + File.separator + "ExtentReports" + File.separator + "extentReport.html";
        File extentReportFile = new File(pathOfExtentReport);
        
        try {
            Desktop.getDesktop().browse(extentReportFile.toURI());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
