package com.example.internet.pages;

import com.example.internet.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class HoversPage extends BasePage {

    private final By hoversLink = By.linkText("Hovers");
    private final By figureCards = By.cssSelector(".figure");
    private final By captionBlock = By.cssSelector(".figcaption");
    private final By captionTitle = By.cssSelector(".figcaption h5");
    private final By profileLink = By.cssSelector(".figcaption a");

    public HoversPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        click(hoversLink);
    }

    @Override
    public boolean isLoaded() {
        return isDisplayed(figureCards);
    }

    private WebElement getFigure(int index) {
        List<WebElement> figures = driver.findElements(figureCards);
        return figures.get(index);
    }

    public void hoverOverAvatar(int index) {
        new Actions(driver).moveToElement(getFigure(index)).perform();
    }

    public boolean isCaptionDisplayed(int index) {
        return getFigure(index).findElement(captionBlock).isDisplayed();
    }

    public String getCaptionUsername(int index) {
        return getFigure(index).findElement(captionTitle).getText();
    }

    public boolean isViewProfileLinkDisplayed(int index) {
        return getFigure(index).findElement(profileLink).isDisplayed();
    }
}