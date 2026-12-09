package com.example.internet.pages;

import com.example.internet.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddRemoveElementsPage extends BasePage {

    private final By addRemoveElementsLink = By.linkText("Add/Remove Elements");
    private final By addElementButton = By.cssSelector("button[onclick='addElement()']");
    private final By deleteButtons = By.cssSelector("#elements button.added-manually");

    public AddRemoveElementsPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        click(addRemoveElementsLink);
    }

    @Override
    public boolean isLoaded() {
        return isDisplayed(addElementButton);
    }

    public void addElements(int count) {
        for (int i = 0; i < count; i++) {
            click(addElementButton);
        }
    }

    public int getDeleteButtonsCount() {
        return driver.findElements(deleteButtons).size();
    }

    public void deleteFirstElement() {
        click(deleteButtons);
    }
}