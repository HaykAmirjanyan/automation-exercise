package com.automationexercise.tests;

import com.automationexercise.constants.AccountInformationText;
import com.automationexercise.constants.ConfirmationText;
import com.automationexercise.constants.HeaderText;
import com.automationexercise.constants.SignupLoginText;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.TmsLink;
import com.automationexercise.base.BaseTest;
import com.automationexercise.model.User;
import com.automationexercise.pages.AccountInformationPage;
import com.automationexercise.pages.ConfirmationPage;
import com.automationexercise.pages.HomePage;
import com.automationexercise.pages.SignupLoginPage;
import com.automationexercise.utils.TestDataGenerator;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Automation Exercise")
@Feature("Account")
public class RegisterUserTest extends BaseTest {

    @Severity(SeverityLevel.BLOCKER)
    @TmsLink("TC-1")
    @Test(description = "Verify that it is possible to create a user")
    public void registerUser() {
        User user = TestDataGenerator.randomUser();
        deleteAfterTest(user);
        HomePage homePage = openHomePage();
        SignupLoginPage signupPage = homePage.header().clickSignupLogin();
        assertThat(signupPage.signupHeading()).isEqualTo(SignupLoginText.NEW_USER_SIGNUP);
        AccountInformationPage accountPage = signupPage.signup(user.name(), user.email());
        assertThat(accountPage.accountInfoTitle()).isEqualTo(AccountInformationText.ENTER_ACCOUNT_INFORMATION_TITLE);
        assertThat(accountPage.prefilledName()).isEqualTo(user.name());
        assertThat(accountPage.prefilledEmail()).isEqualTo(user.email());
        ConfirmationPage createdPage = accountPage
                .fillAccountDetails(user)
                .subscribeToNewsletterAndOffers()
                .fillAddressDetails(user)
                .createAccount();
        assertThat(createdPage.heading()).isEqualTo(ConfirmationText.ACCOUNT_CREATED);
        homePage = createdPage.clickContinue();
        assertThat(homePage.header().loggedInText()).isEqualTo(HeaderText.LOGGED_IN_AS + " " + user.name());
        ConfirmationPage deletedPage = homePage.header().clickDeleteAccount();
        assertThat(deletedPage.heading()).isEqualTo(ConfirmationText.ACCOUNT_DELETED);
        assertThat(deletedPage.clickContinue().isVisible()).as( "Home page is not visible after deleting the account").isTrue();
    }
}
