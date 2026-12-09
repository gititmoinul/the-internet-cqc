package com.example.internet.pages;

import com.example.internet.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By formAuthLink = By.linkText("Form Authentication");
    private final By pageHeading = By.cssSelector("#content h2");
    private final By usernameInput = By.id("username");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By errorBanner = By.cssSelector("#flash.error");
    private final By successBanner = By.cssSelector("#flash.success");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        click(formAuthLink);
    }

    @Override
    public boolean isLoaded() {
        return isDisplayed(pageHeading);
    }

    public void loginAs(String username, String password) {
        type(usernameInput, username);
        type(passwordInput, password);
        click(loginButton);
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(errorBanner);
    }

    public String getErrorMessage() {
        return getText(errorBanner);
    }

    public String getLogoutSuccessMessage() {
        return getText(successBanner);
    }
}