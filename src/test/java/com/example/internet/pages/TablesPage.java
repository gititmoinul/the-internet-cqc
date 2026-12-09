package com.example.internet.pages;

import com.example.internet.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class TablesPage extends BasePage {

    private final By sortableDataTablesLink = By.linkText("Sortable Data Tables");
    private final By table1 = By.id("table1");
    private final By lastNameHeader = By.cssSelector("#table1 thead th:first-child");
    private final By tableRows = By.cssSelector("#table1 tbody tr");
    private final By lastNameCells = By.cssSelector("#table1 tbody tr td:nth-child(1)");

    public TablesPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        click(sortableDataTablesLink);
    }

    @Override
    public boolean isLoaded() {
        return isDisplayed(table1);
    }

    public String getDueAmountByLastName(String lastName) {
        for (WebElement row : driver.findElements(tableRows)) {
            String rowLastName = row.findElement(By.cssSelector("td:nth-child(1)")).getText();
            if (rowLastName.equals(lastName)) {
                return row.findElement(By.cssSelector("td:nth-child(4)")).getText();
            }
        }
        return "";
    }

    public void sortByLastName() {
        click(lastNameHeader);
    }

    public List<String> getAllLastNames() {
        List<String> names = new ArrayList<>();
        for (WebElement cell : driver.findElements(lastNameCells)) {
            names.add(cell.getText());
        }
        return names;
    }
}