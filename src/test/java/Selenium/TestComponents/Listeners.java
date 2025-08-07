package Selenium.TestComponents;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import Selenium.TestComponents.BaseTest;
import Selenium.resources.ExtentReportsNG;

public class Listeners implements ITestListener {
	ExtentReports extent = ExtentReportsNG.getReportObject();
    ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName()
                + " - " + result.getParameters()[0]); // Log email for better trace
        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().log(Status.PASS, "Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.get().fail(result.getThrowable());
        String filePath = null;
        try {
            filePath = new BaseTest().getScreenshot(result.getMethod().getMethodName(), ((BaseTest) result.getInstance()).driver);
        } catch (IOException e) {
            e.printStackTrace();
        }
        test.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}
