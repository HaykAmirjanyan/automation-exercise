package com.automationexercise.listeners;

import com.automationexercise.config.ConfigReader;
import com.automationexercise.driver.DriverManager;
import com.automationexercise.utils.ScreenshotUtils;
import io.qameta.allure.Allure;
import io.qameta.allure.AttachmentOptions;
import org.testng.IInvokedMethod;
import org.testng.IInvokedMethodListener;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestResult;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Adds failure evidence and run details to the reports. Evidence is collected right after the
 * test method, while Allure still has the test open and the browser is still running.
 */
public class TestListener implements IInvokedMethodListener, ISuiteListener {

    private static final Logger LOG = Logger.getLogger(TestListener.class.getName());

    @Override
    public void afterInvocation(IInvokedMethod method, ITestResult result) {
        if (!method.isTestMethod() || result.getStatus() != ITestResult.FAILURE || !DriverManager.isStarted()) {
            return;
        }
        try {
            String name = result.getTestContext().getName() + "-" + result.getMethod().getMethodName();
            Path screenshot = ScreenshotUtils.capture(DriverManager.get(), name.replace(' ', '_'));
            LOG.info("Screenshot saved: " + screenshot);
            try (var png = Files.newInputStream(screenshot)) {
                Allure.attachment("Screenshot", "image/png", png, AttachmentOptions.withFileExtension(".png"));
            }
            Allure.attachment("Page URL", DriverManager.get().getCurrentUrl());
        } catch (IOException | RuntimeException e) {
            LOG.log(Level.WARNING, "Could not capture failure evidence", e);
        }
    }

    /** Fills the "Environment" panel of the Allure report. */
    @Override
    public void onFinish(ISuite suite) {
        Properties environment = new Properties();
        environment.setProperty("URL", ConfigReader.baseUrl());
        environment.setProperty("Suite", suite.getName());
        environment.setProperty("Headless", String.valueOf(ConfigReader.headless()));
        environment.setProperty("OS", System.getProperty("os.name") + " " + System.getProperty("os.version"));
        environment.setProperty("Java", System.getProperty("java.version"));

        Path directory = Path.of(System.getProperty("allure.results.directory", "target/allure-results"));
        try {
            Files.createDirectories(directory);
            try (OutputStream out = Files.newOutputStream(directory.resolve("environment.properties"))) {
                environment.store(out, null);
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
