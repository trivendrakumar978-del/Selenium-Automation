package com.learning.utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.learning.testcases.BaseClass;

public class Listener_Methodswith_ExtentReport1 implements ITestListener {

    ExtentSparkReporter htmlReporter;
    ExtentReports reports;
    ExtentTest test;
    String reportPath;

    public void configureReport() {
        ReadConfig readConfig = new ReadConfig();
        String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        String reportName = "MyStoreTestReport-" + timestamp + ".html";
        reportPath = System.getProperty("user.dir") + File.separator + "//Reports//" + File.separator + reportName;

        htmlReporter = new ExtentSparkReporter(reportPath);
        reports = new ExtentReports();
        reports.attachReporter(htmlReporter);

        // System Info
        reports.setSystemInfo("Machine", "testpc1");
        reports.setSystemInfo("OS", "Windows 11");
        reports.setSystemInfo("Browser", readConfig.getBrowser());
        reports.setSystemInfo("User", "Prachi");

        // Report config
        htmlReporter.config().setDocumentTitle("Extent Listener Report Demo");
        htmlReporter.config().setReportName("This is my First Report");
        htmlReporter.config().setTheme(Theme.DARK);
    }

    @Override
    public void onStart(ITestContext context) {
        configureReport();
        System.out.println("On Start method invoked....");
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("On Finished method invoked....");
        reports.flush();

        // ✅ Open report in default browser
        try {
            File file = new File(reportPath);
            if (file.exists()) {
                Desktop.getDesktop().browse(file.toURI());
                System.out.println("📄 Report opened: " + file.getAbsolutePath());
            } else {
                System.err.println("❌ Report file not found: " + file.getAbsolutePath());
            }
        } catch (IOException e) {
            System.err.println("❌ Failed to open Extent Report: " + e.getMessage());
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("Name of test method failed: " + result.getName());
        test = reports.createTest(result.getName());
        test.log(Status.FAIL, MarkupHelper.createLabel("Test Case Failed: " + result.getName(), ExtentColor.RED));

        // Capture screenshot
        try {
            if (BaseClass.driver != null) {
            	//it will take screenshot
                new BaseClass().captureScreenShot(BaseClass.driver, result.getName());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
//this path of screenshot is for extent report 
        String screenShotPath = System.getProperty("user.dir") + File.separator + "Screenshots" + File.separator + result.getName() + ".png";
        File screenShotFile = new File(screenShotPath);
        if (screenShotFile.exists()) {
            test.fail("Screenshot:").addScreenCaptureFromPath(screenShotPath);
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("Test skipped: " + result.getName());
        test = reports.createTest(result.getName());
        test.log(Status.SKIP, MarkupHelper.createLabel("Test Case Skipped: " + result.getName(), ExtentColor.YELLOW));
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("Test started: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test passed: " + result.getName());
        test = reports.createTest(result.getName());
        test.log(Status.PASS, MarkupHelper.createLabel("Test Case Passed: " + result.getName(), ExtentColor.GREEN));
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // Not used
    }
}
