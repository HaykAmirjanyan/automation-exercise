package com.automationexercise.base;

import com.automationexercise.api.ApiClient;
import com.automationexercise.config.ConfigReader;
import com.automationexercise.driver.BrowserType;
import com.automationexercise.driver.DriverManager;
import com.automationexercise.listeners.TestListener;
import com.automationexercise.model.User;
import com.automationexercise.pages.HomePage;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Listeners(TestListener.class)
public abstract class BaseTest {

    protected final ApiClient api = new ApiClient(ConfigReader.baseUrl(), ConfigReader.timeout());

    private final List<User> accountsToDelete = new ArrayList<>();

    /** The browser comes from the TestNG suite parameter, otherwise from configuration. */
    @Parameters("browser")
    @BeforeMethod(alwaysRun = true)
    public void startBrowser(@Optional("") String suiteBrowser) {
        BrowserType browser = BrowserType.from(suiteBrowser.isBlank() ? ConfigReader.browser() : suiteBrowser);
        DriverManager.start(browser, ConfigReader.headless());
    }

    @AfterMethod(alwaysRun = true)
    public void quitBrowser() {
        DriverManager.quit();
    }

    /** Removes accounts a test left behind, so a failed run does not pollute the site. */
    @AfterMethod(alwaysRun = true)
    public void deleteTestAccounts() {
        try {
            accountsToDelete.forEach(api::deleteAccount);
        } finally {
            accountsToDelete.clear();
        }
    }

    protected void deleteAfterTest(User user) {
        accountsToDelete.add(user);
    }

    /** Steps 1-3, common to every test case: open the site and check the home page. */
    protected HomePage openHomePage() {
        HomePage homePage = new HomePage(DriverManager.get()).open(ConfigReader.baseUrl());
        assertThat(homePage.isVisible()).as("Home page is not visible").isTrue();
        return homePage;
    }
}
