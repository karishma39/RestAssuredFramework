package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    private static ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        System.out.println("=== Test Execution Started ===");
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentReports extent = ExtentReportManager.getInstance();
        if (extent != null) {
            extent.flush();
            System.out.println("=== Report Flushed ===");
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentReports extent = ExtentReportManager.getInstance();
        if (extent != null) {
            ExtentTest test = extent.createTest(result.getMethod().getMethodName());
            testThread.set(test);
            test.log(Status.INFO, "Starting test: " + result.getMethod().getMethodName());
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        testThread.get().log(Status.PASS, "Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        testThread.get().log(Status.FAIL, "Test failed: " + result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        testThread.get().log(Status.SKIP, "Test skipped");
    }
}
