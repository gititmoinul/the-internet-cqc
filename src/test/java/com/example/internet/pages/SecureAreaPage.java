package com.example.internet.pages;

import com.example.internet.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SecureAreaPage extends BasePage {

    private final By pageHeading = By.cssSelector("#content h2");
    private final By successBanner = By.cssSelector("#flash.success");
    private final By logoutButton = By.cssSelector("a[href='/logout']");

    public SecureAreaPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public boolean isLoaded() {
        return isDisplayed(pageHeading);
    }

    public String getSuccessMessage() {
        return getText(successBanner);
    }

    public boolean isLogoutButtonVisible() {
        return isDisplayed(logoutButton);
    }

    public void clickLogout() {
        click(logoutButton);
    }
}