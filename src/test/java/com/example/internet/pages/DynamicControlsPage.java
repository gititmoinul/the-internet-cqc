package com.example.internet.pages;

import com.example.internet.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DynamicControlsPage extends BasePage {

    private final By dynamicControlsLink = By.linkText("Dynamic Controls");
    private final By checkboxForm = By.id("checkbox-example");
    private final By checkboxInput = By.id("checkbox");
    private final By removeAddButton = By.cssSelector("#checkbox-example button");
    private final By textInput = By.cssSelector("#input-example input");
    private final By enableDisableButton = By.cssSelector("#input-example button");
    private final By statusMessage = By.id("message");

    public DynamicControlsPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        click(dynamicControlsLink);
    }

    @Override
    public boolean isLoaded() {
        return isDisplayed(checkboxForm);
    }

    public void clickRemoveCheckbox() {
        click(removeAddButton);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(checkboxInput));
    }

    public boolean isCheckboxGone() {
        return driver.findElements(checkboxInput).isEmpty();
    }

    public void clickEnableInput() {
        click(enableDisableButton);
        wait.until(ExpectedConditions.elementToBeClickable(textInput));
    }

    public boolean isInputEnabled() {
        return driver.findElement(textInput).isEnabled();
    }

    public String getMessageText() {
        return getText(statusMessage);
    }
}