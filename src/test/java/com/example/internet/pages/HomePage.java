package com.example.internet.pages;

import com.example.internet.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class HomePage extends BasePage {

    private final By mainHeading = By.cssSelector("h1.heading");
    private final By exampleLinks = By.cssSelector("#content ul li a");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @Override
    public boolean isLoaded() {
        return isDisplayed(mainHeading);
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public String getMainHeading() {
        return getText(mainHeading);
    }

    public List<WebElement> getExampleLinks() {
        return driver.findElements(exampleLinks);
    }
}