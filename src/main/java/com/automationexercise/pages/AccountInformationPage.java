package com.automationexercise.pages;

import io.qameta.allure.Step;
import io.qameta.allure.Param;
import io.qameta.allure.model.Parameter;
import com.automationexercise.model.User;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountInformationPage extends BasePage {

    @FindBy(css = ".login-form h2.title b")
    private WebElement accountInfoTitle;

    @FindBy(id = "id_gender1")
    private WebElement mrRadio;

    @FindBy(id = "id_gender2")
    private WebElement mrsRadio;

    @FindBy(css = "[data-qa='name']")
    private WebElement nameInput;

    @FindBy(css = "[data-qa='email']")
    private WebElement emailInput;

    @FindBy(css = "[data-qa='password']")
    private WebElement passwordInput;

    @FindBy(css = "[data-qa='days']")
    private WebElement daySelect;

    @FindBy(css = "[data-qa='months']")
    private WebElement monthSelect;

    @FindBy(css = "[data-qa='years']")
    private WebElement yearSelect;

    @FindBy(id = "newsletter")
    private WebElement newsletterCheckbox;

    @FindBy(id = "optin")
    private WebElement specialOffersCheckbox;

    @FindBy(css = "[data-qa='first_name']")
    private WebElement firstNameInput;

    @FindBy(css = "[data-qa='last_name']")
    private WebElement lastNameInput;

    @FindBy(css = "[data-qa='company']")
    private WebElement companyInput;

    @FindBy(css = "[data-qa='address']")
    private WebElement addressInput;

    @FindBy(css = "[data-qa='address2']")
    private WebElement address2Input;

    @FindBy(css = "[data-qa='country']")
    private WebElement countrySelect;

    @FindBy(css = "[data-qa='state']")
    private WebElement stateInput;

    @FindBy(css = "[data-qa='city']")
    private WebElement cityInput;

    @FindBy(css = "[data-qa='zipcode']")
    private WebElement zipcodeInput;

    @FindBy(css = "[data-qa='mobile_number']")
    private WebElement mobileNumberInput;

    @FindBy(css = "[data-qa='create-account']")
    private WebElement createAccountButton;

    public AccountInformationPage(WebDriver driver) {
        super(driver);
    }

    public String accountInfoTitle() {
        return actions.text(accountInfoTitle);
    }

    public String prefilledName() {
        return actions.value(nameInput);
    }

    public String prefilledEmail() {
        return actions.value(emailInput);
    }

    @Step("Fill account details")
    public AccountInformationPage fillAccountDetails(@Param(mode = Parameter.Mode.HIDDEN) User user) {
        actions.click(user.title() == User.Title.MR ? mrRadio : mrsRadio);
        actions.type(passwordInput, user.password());
        actions.selectByValue(daySelect, String.valueOf(user.dateOfBirth().getDayOfMonth()));
        actions.selectByValue(monthSelect, String.valueOf(user.dateOfBirth().getMonthValue()));
        actions.selectByValue(yearSelect, String.valueOf(user.dateOfBirth().getYear()));
        return this;
    }

    @Step("Subscribe to the newsletter and special offers")
    public AccountInformationPage subscribeToNewsletterAndOffers() {
        check(newsletterCheckbox);
        check(specialOffersCheckbox);
        return this;
    }

    @Step("Fill address details")
    public AccountInformationPage fillAddressDetails(@Param(mode = Parameter.Mode.HIDDEN) User user) {
        actions.type(firstNameInput, user.firstName());
        actions.type(lastNameInput, user.lastName());
        actions.type(companyInput, user.company());
        actions.type(addressInput, user.address());
        actions.type(address2Input, user.address2());
        actions.selectByText(countrySelect, user.country());
        actions.type(stateInput, user.state());
        actions.type(cityInput, user.city());
        actions.type(zipcodeInput, user.zipcode());
        actions.type(mobileNumberInput, user.mobileNumber());
        return this;
    }

    @Step("Click Create Account")
    public ConfirmationPage createAccount() {
        actions.click(createAccountButton);
        return new ConfirmationPage(driver);
    }

    private void check(WebElement checkbox) {
        if (!checkbox.isSelected()) {
            actions.click(checkbox);
        }
    }
}
