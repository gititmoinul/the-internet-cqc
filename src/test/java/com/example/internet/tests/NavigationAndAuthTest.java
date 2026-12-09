package com.example.internet.tests;

import com.example.internet.base.BaseTest;
import com.example.internet.pages.HomePage;
import com.example.internet.pages.LoginPage;
import com.example.internet.pages.SecureAreaPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NavigationAndAuthTest extends BaseTest {

    @Test(priority = 1)
    public void step1_verifyHomePageLoads() {
        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(homePage.isLoaded(), "Home page should load");
        Assert.assertEquals(homePage.getTitle(), "The Internet");
        Assert.assertTrue(homePage.getMainHeading().contains("Welcome to the-internet"));
        Assert.assertFalse(homePage.getExampleLinks().isEmpty());
    }

    @Test(priority = 2)
    public void steps2To4_loginValidationAndLogoutFlow() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        Assert.assertTrue(loginPage.isLoaded(), "Login page should load");

        // Step 2: Invalid password
        loginPage.loginAs("tomsmith", "wrong123");
        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error banner should be displayed");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Your password is invalid!"));

        // Step 3: Clear fields & login with valid credentials
        loginPage.loginAs("tomsmith", "SuperSecretPassword!");

        SecureAreaPage secureAreaPage = new SecureAreaPage(driver);
        Assert.assertTrue(secureAreaPage.isLoaded(), "Secure Area page should load");
        Assert.assertTrue(secureAreaPage.getSuccessMessage().contains("You logged into a secure area!"));
        Assert.assertTrue(secureAreaPage.isLogoutButtonVisible());

        // Step 4: Logout
        secureAreaPage.clickLogout();
        Assert.assertTrue(loginPage.isLoaded(), "Login page should reload after logout");
        Assert.assertTrue(loginPage.getLogoutSuccessMessage().contains("You logged out of the secure area!"));
    }
}