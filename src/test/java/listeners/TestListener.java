package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import utils.LoggerUtils;
import utils.ScreenshotUtils;

public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        LoggerUtils.info("Test started: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        LoggerUtils.info("Test passed: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        LoggerUtils.error("Test failed: " + result.getName());
        LoggerUtils.error("Failure reason: " + result.getThrowable());
        ScreenshotUtils.captureScreenshot(result.getName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        LoggerUtils.warn("Test skipped: " + result.getName());
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        LoggerUtils.warn("Test failed but within success %: " + result.getName());
    }

    @Override
    public void onStart(ITestContext context) {
        LoggerUtils.info("Test context started: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        LoggerUtils.info("Test context finished: " + context.getName());
    }
}