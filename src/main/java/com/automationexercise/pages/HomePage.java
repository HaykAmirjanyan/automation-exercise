package com.automationexercise.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(id = "slider")
    private WebElement slider;

    @FindBy(css = ".navbar-nav a[href='/login']")
    private WebElement signupLoginLink;

    @FindBy(xpath = "//a[contains(., 'Logged in as')]")
    private WebElement loggedInAs;

    @FindBy(css = "a[href='/delete_account']")
    private WebElement deleteAccountLink;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open(String url) {
        driver.get(url);
        return this;
    }

    public boolean isVisible() {
        return actions.waitForVisible(slider).isDisplayed();
    }

    public SignupLoginPage clickSignupLogin() {
        actions.click(signupLoginLink);
        return new SignupLoginPage(driver);
    }

    public String loggedInText() {
        return actions.text(loggedInAs);
    }

    public AccountDeletedPage clickDeleteAccount() {
        actions.click(deleteAccountLink);
        return new AccountDeletedPage(driver);
    }
}
