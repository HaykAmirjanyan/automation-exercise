package com.automationexercise.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountDeletedPage extends BasePage {

    @FindBy(css = "[data-qa='account-deleted']")
    private WebElement heading;

    @FindBy(css = "[data-qa='continue-button']")
    private WebElement continueButton;

    public AccountDeletedPage(WebDriver driver) {
        super(driver);
    }

    public String heading() {
        return actions.text(heading);
    }

    public HomePage clickContinue() {
        actions.click(continueButton);
        return new HomePage(driver);
    }
}
