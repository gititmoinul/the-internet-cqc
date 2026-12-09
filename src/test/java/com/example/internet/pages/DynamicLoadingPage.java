package com.example.internet.pages;

import com.example.internet.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DynamicLoadingPage extends BasePage {

    private final By dynamicLoadingLink = By.linkText("Dynamic Loading");
    private final By example1Link = By.partialLinkText("Example 1:");
    private final By startButton = By.cssSelector("#start button");
    private final By loadingIndicator = By.id("loading");
    private final By finishText = By.cssSelector("#finish h4");

    public DynamicLoadingPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        click(dynamicLoadingLink);
        click(example1Link);
    }

    @Override
    public boolean isLoaded() {
        return isDisplayed(startButton);
    }

    public void clickStart() {
        click(startButton);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loadingIndicator));
    }

    public String getLoadedText() {
        return getText(finishText);
    }
}