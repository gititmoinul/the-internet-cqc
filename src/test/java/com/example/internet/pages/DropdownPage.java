package com.example.internet.pages;

import com.example.internet.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class DropdownPage extends BasePage {

    private final By dropdownLink = By.linkText("Dropdown");
    private final By dropdownSelect = By.id("dropdown");

    public DropdownPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        click(dropdownLink);
    }

    @Override
    public boolean isLoaded() {
        return isDisplayed(dropdownSelect);
    }

    private Select getSelect() {
        return new Select(driver.findElement(dropdownSelect));
    }

    public void selectByVisibleText(String text) {
        getSelect().selectByVisibleText(text);
    }

    public String getSelectedText() {
        return getSelect().getFirstSelectedOption().getText();
    }

    public String getSelectedValue() {
        return getSelect().getFirstSelectedOption().getAttribute("value");
    }

    public boolean isOptionEnabled(String optionText) {
        for (WebElement option : getSelect().getOptions()) {
            if (option.getText().equals(optionText)) {
                return option.isEnabled();
            }
        }
        return false;
    }
}