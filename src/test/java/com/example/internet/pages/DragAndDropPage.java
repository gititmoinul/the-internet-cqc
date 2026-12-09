package com.example.internet.pages;

import com.example.internet.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropPage extends BasePage {

    private final By dragAndDropLink = By.linkText("Drag and Drop");
    private final By columnsContainer = By.id("columns");
    private final By columnA = By.id("column-a");
    private final By columnB = By.id("column-b");
    private final By columnAHeader = By.cssSelector("#column-a header");
    private final By columnBHeader = By.cssSelector("#column-b header");

    public DragAndDropPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        click(dragAndDropLink);
    }

    @Override
    public boolean isLoaded() {
        return isDisplayed(columnsContainer);
    }

    public String getColumnAHeader() {
        return getText(columnAHeader);
    }

    public String getColumnBHeader() {
        return getText(columnBHeader);
    }

    public void dragAToB() {
        new Actions(driver)
                .dragAndDrop(driver.findElement(columnA), driver.findElement(columnB))
                .perform();
    }
}