package com.example.internet.pages;

import com.example.internet.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class KeyPressesPage extends BasePage {

    private final By keyPressesLink = By.linkText("Key Presses");
    private final By targetInput = By.id("target");
    private final By resultText = By.id("result");

    public KeyPressesPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        click(keyPressesLink);
    }

    @Override
    public boolean isLoaded() {
        return isDisplayed(targetInput);
    }

    public void pressKey(Keys key) {
        driver.findElement(targetInput).sendKeys(key);
    }

    public String getResultText() {
        return getText(resultText);
    }
}