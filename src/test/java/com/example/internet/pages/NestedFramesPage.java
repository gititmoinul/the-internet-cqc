package com.example.internet.pages;

import com.example.internet.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NestedFramesPage extends BasePage {

    private final By framesLink = By.linkText("Frames");
    private final By nestedFramesLink = By.linkText("Nested Frames");
    private final By topFrame = By.name("frame-top");
    private final By middleFrame = By.name("frame-middle");
    private final By bottomFrame = By.name("frame-bottom");
    private final By middleContent = By.id("content");
    private final By bodyTag = By.tagName("body");

    public NestedFramesPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        click(framesLink);
        click(nestedFramesLink);
    }

    @Override
    public boolean isLoaded() {
        return !driver.findElements(topFrame).isEmpty();
    }

    public String getMiddleFrameText() {
        driver.switchTo().frame(driver.findElement(topFrame));
        driver.switchTo().frame(driver.findElement(middleFrame));
        String text = getText(middleContent);
        driver.switchTo().defaultContent();
        return text;
    }

    public String getBottomFrameText() {
        driver.switchTo().frame(driver.findElement(bottomFrame));
        String text = getText(bodyTag);
        driver.switchTo().defaultContent();
        return text;
    }
}