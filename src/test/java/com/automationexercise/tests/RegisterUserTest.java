package com.automationexercise.tests;

import com.automationexercise.base.BaseTest;
import com.automationexercise.config.ConfigReader;
import com.automationexercise.driver.DriverManager;
import com.automationexercise.model.User;
import com.automationexercise.pages.AccountCreatedPage;
import com.automationexercise.pages.AccountDeletedPage;
import com.automationexercise.pages.AccountInformationPage;
import com.automationexercise.pages.HomePage;
import com.automationexercise.pages.SignupLoginPage;
import com.automationexercise.utils.TestDataGenerator;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class RegisterUserTest extends BaseTest {

    @Test(description = "Test Case 1: Register User")
    public void registerUser() {
        User user = TestDataGenerator.randomUser();

        // Steps 1-3
        HomePage homePage = new HomePage(DriverManager.get()).open(ConfigReader.baseUrl());
        assertTrue(homePage.isVisible(), "Home page is not visible");

        // Steps 4-5
        SignupLoginPage signupPage = homePage.clickSignupLogin();
        assertEquals(signupPage.signupHeading(), "New User Signup!");

        // Steps 6-8 (the site upper-cases headings with CSS)
        AccountInformationPage accountPage = signupPage.signup(user.name(), user.email());
        assertTrue(accountPage.heading().equalsIgnoreCase("Enter Account Information"),
                "'ENTER ACCOUNT INFORMATION' is not visible");

        // Steps 9-13
        assertEquals(accountPage.prefilledName(), user.name());
        assertEquals(accountPage.prefilledEmail(), user.email());
        AccountCreatedPage createdPage = accountPage
                .fillAccountDetails(user)
                .subscribeToNewsletterAndOffers()
                .fillAddressDetails(user)
                .createAccount();

        // Step 14
        assertTrue(createdPage.heading().equalsIgnoreCase("Account Created!"), "'ACCOUNT CREATED!' is not visible");

        // Steps 15-16
        homePage = createdPage.clickContinue();
        assertEquals(homePage.loggedInText(), "Logged in as " + user.name());

        // Steps 17-18
        AccountDeletedPage deletedPage = homePage.clickDeleteAccount();
        assertTrue(deletedPage.heading().equalsIgnoreCase("Account Deleted!"), "'ACCOUNT DELETED!' is not visible");
        assertTrue(deletedPage.clickContinue().isVisible(), "Home page is not visible after deleting the account");
    }
}
