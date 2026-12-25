package com.automationexercise.pages;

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

    public SignupLoginPage(WebDriver driver) {
        super(driver);
    }

    public String signupHeading() {
        return actions.text(signupHeading);
    }

    public AccountInformationPage signup(String name, String email) {
        actions.type(nameInput, name);
        actions.type(emailInput, email);
        actions.click(signupButton);
        return new AccountInformationPage(driver);
    }
}
