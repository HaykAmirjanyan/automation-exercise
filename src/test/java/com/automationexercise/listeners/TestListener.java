package com.automationexercise.listeners;

import com.automationexercise.driver.DriverManager;
import com.automationexercise.utils.ScreenshotUtils;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.util.logging.Level;
import java.util.logging.Logger;

/** Saves a screenshot to target/screenshots when a test fails. */
public class TestListener implements ITestListener {

    private static final Logger LOG = Logger.getLogger(TestListener.class.getName());

    @Override
    public void onTestFailure(ITestResult result) {
        if (!DriverManager.isStarted()) {
            return;
        }
        try {
            String name = result.getTestContext().getName() + "-" + result.getMethod().getMethodName();
            LOG.info("Screenshot saved: " + ScreenshotUtils.capture(DriverManager.get(), name.replace(' ', '_')));
        } catch (RuntimeException e) {
            LOG.log(Level.WARNING, "Could not capture a screenshot", e);
        }
    }
}
