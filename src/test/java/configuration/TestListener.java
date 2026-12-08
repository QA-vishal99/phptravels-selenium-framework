package configuration;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import testCases.BaseTest;

public class TestListener implements ITestListener {

    private static ExtentReports extent = ExtentReportManager.createInstance();
    private static ThreadLocal<Object> extentTest = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        // Triggered when test tag starts in testng.xml
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        extentTest.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ((ExtentTest) extentTest.get()).log(Status.PASS, "Test Passed: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ((ExtentTest) extentTest.get()).log(Status.FAIL, "Test Failed: " + result.getMethod().getMethodName());
        ((ExtentTest) extentTest.get()).log(Status.FAIL, result.getThrowable());

        // Capture screenshot on failure
        try {
            String screenshotPath = BaseTest.captureScreenshot(result.getMethod().getMethodName());
            ((ExtentTest) extentTest.get()).addScreenCaptureFromPath(screenshotPath);
        } catch (Exception e) {
            ((ExtentTest) extentTest.get()).log(Status.INFO, "Failed to attach screenshot: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ((ExtentTest) extentTest.get()).log(Status.SKIP, "Test Skipped: " + result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        if (extent != null) {
            extent.flush();
        }
    }
}