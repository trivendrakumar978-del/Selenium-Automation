package ExtentReportDemo;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.SkipException;
import org.testng.annotations.*;

public class BasicExtentReportClass {

    // class variables
    ExtentSparkReporter htmlReporter;
    ExtentReports reports;
    ExtentTest test;

    @BeforeTest
    public void startReport() {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String reportPath = System.getProperty("user.dir") + "\\Reports\\";
        new File(reportPath).mkdirs(); // Ensure folder exists

        String reportName = "ExtentReportDemo-" + timestamp + ".html";
        htmlReporter = new ExtentSparkReporter(reportPath + reportName);

        reports = new ExtentReports();
        reports.attachReporter(htmlReporter);

        reports.setSystemInfo("Machine", "testpc1");
        reports.setSystemInfo("OS", "Windows 10");
        reports.setSystemInfo("User", "Akash");
        reports.setSystemInfo("Browser", "Chrome");

        htmlReporter.config().setDocumentTitle("Selenium Automation Report");
        htmlReporter.config().setReportName("Test Execution Report");
        htmlReporter.config().setTheme(Theme.STANDARD);
        htmlReporter.config().setEncoding("utf-8");
        htmlReporter.config().setTimeStampFormat("EEEE, MMMM dd, yyyy, hh:mm a '('zzz')'");
    }

    

    // Sample test cases
    @Test
    public void LaunchBrowserAndOpenUrl() {
        test = reports.createTest("Launch Browser and open Url");
        Assert.assertTrue(true); // pass
    }

    @Test
    public void verifyTitle() {
        test = reports.createTest("verify Title");
        Assert.assertTrue(false); // fail
    }

    @Test
    public void verifyLogo() {
        test = reports.createTest("verify Logo");
        Assert.assertTrue(true); // pass
    }

    @Test
    public void verifyEmail() {
        test = reports.createTest("verify Email");
        throw new SkipException("Skipping this test case with exception"); // skip
    }

    @Test
    public void verifyUsername() {
        test = reports.createTest("verify Username");
        Assert.assertTrue(true); // pass
    }

    @AfterMethod
    public void getResult(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            test.log(Status.FAIL, MarkupHelper.createLabel(result.getName() + " - Test Case Failed", ExtentColor.RED));
            test.fail(result.getThrowable());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.log(Status.PASS, MarkupHelper.createLabel(result.getName() + " - Test Case Passed", ExtentColor.GREEN));
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.log(Status.SKIP, MarkupHelper.createLabel(result.getName() + " - Test Case Skipped", ExtentColor.ORANGE));
        }
    }

    @AfterTest
    public void teardown() {
        reports.flush(); // mandatory
    }
}
