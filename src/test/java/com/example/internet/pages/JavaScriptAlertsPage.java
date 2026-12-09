package com.example.internet.pages;

import com.example.internet.base.BasePage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class JavaScriptAlertsPage extends BasePage {

    private final By jsAlertsLink = By.linkText("JavaScript Alerts");
    private final By jsAlertButton = By.cssSelector("button[onclick='jsAlert()']");
    private final By jsConfirmButton = By.cssSelector("button[onclick='jsConfirm()']");
    private final By jsPromptButton = By.cssSelector("button[onclick='jsPrompt()']");
    private final By resultText = By.id("result");

    public JavaScriptAlertsPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        click(jsAlertsLink);
    }

    @Override
    public boolean isLoaded() {
        return isDisplayed(jsAlertButton);
    }

    public void triggerAlert() {
        click(jsAlertButton);
    }

    public void triggerConfirm() {
        click(jsConfirmButton);
    }

    public void triggerPrompt() {
        click(jsPromptButton);
    }

    public String getAlertTextAndAccept() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String text = alert.getText();
        alert.accept();
        return text;
    }

    public void dismissAlert() {
        wait.until(ExpectedConditions.alertIsPresent()).dismiss();
    }

    public void sendTextToPromptAndAccept(String input) {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(input);
        alert.accept();
    }

    public String getResultText() {
        return getText(resultText);
    }
}