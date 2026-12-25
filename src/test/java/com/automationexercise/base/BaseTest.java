package com.automationexercise.base;

import com.automationexercise.config.ConfigReader;
import com.automationexercise.driver.BrowserType;
import com.automationexercise.driver.DriverManager;
import com.automationexercise.listeners.TestListener;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

@Listeners(TestListener.class)
public abstract class BaseTest {

    /** The browser comes from the TestNG suite parameter, otherwise from configuration. */
    @Parameters("browser")
    @BeforeMethod(alwaysRun = true)
    public void startBrowser(@Optional("") String suiteBrowser) {
        BrowserType browser = BrowserType.from(suiteBrowser.isBlank() ? ConfigReader.browser() : suiteBrowser);
        if (!browser.isSupportedOnThisOs()) {
            throw new SkipException(browser + " is only available on macOS");
        }
        DriverManager.start(browser, ConfigReader.headless());
    }

    @AfterMethod(alwaysRun = true)
    public void quitBrowser() {
        DriverManager.quit();
    }
}
