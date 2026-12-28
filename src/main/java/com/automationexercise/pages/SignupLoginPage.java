package com.automationexercise.pages;

import io.qameta.allure.Step;
import io.qameta.allure.Param;
import io.qameta.allure.model.Parameter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SignupLoginPage extends BasePage {

    @FindBy(css = ".signup-form h2")
    private WebElement signupHeading;

    @FindBy(css = "[data-qa='signup-name']")
    private WebElement nameInput;

    @FindBy(css = "[data-qa='signup-email']")
    private WebElement emailInput;

    @FindBy(css = "[data-qa='signup-button']")
    private WebElement signupButton;

    @FindBy(css = "[data-qa='login-email']")
    private WebElement loginEmailInput;

    @FindBy(css = "[data-qa='login-password']")
    private WebElement loginPasswordInput;

    @FindBy(css = "[data-qa='login-button']")
    private WebElement loginButton;

    public SignupLoginPage(WebDriver driver) {
        super(driver);
    }

    public String signupHeading() {
        return actions.text(signupHeading);
    }

    @Step("Sign up as {name} ({email})")
    public AccountInformationPage signup(String name, String email) {
        actions.type(nameInput, name);
        actions.type(emailInput, email);
        actions.click(signupButton);
        return new AccountInformationPage(driver);
    }

    @Step("Log in as {email}")
    public HomePage login(String email, @Param(mode = Parameter.Mode.MASKED) String password) {
        actions.type(loginEmailInput, email);
        actions.type(loginPasswordInput, password);
        actions.click(loginButton);
        return new HomePage(driver);
    }
}
