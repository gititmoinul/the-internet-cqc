package com.example.internet.pages;

import com.example.internet.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CheckboxesPage extends BasePage {

    private final By checkboxesLink = By.linkText("Checkboxes");
    private final By checkboxesForm = By.id("checkboxes");
    private final By checkboxInputs = By.cssSelector("#checkboxes input[type='checkbox']");

    public CheckboxesPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        click(checkboxesLink);
    }

    @Override
    public boolean isLoaded() {
        return isDisplayed(checkboxesForm);
    }

    private List<WebElement> getCheckboxes() {
        return driver.findElements(checkboxInputs);
    }

    public boolean isCheckboxSelected(int index) {
        return getCheckboxes().get(index).isSelected();
    }

    public void toggleCheckbox(int index) {
        getCheckboxes().get(index).click();
    }
}