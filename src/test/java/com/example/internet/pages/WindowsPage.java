package com.example.internet.pages;

import com.example.internet.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class WindowsPage extends BasePage {

    private final By multipleWindowsLink = By.linkText("Multiple Windows");
    private final By pageHeading = By.cssSelector(".example h3");
    private final By clickHereLink = By.cssSelector("a[href='/windows/new']");
    private String originalWindowHandle;

    public WindowsPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        click(multipleWindowsLink);
    }

    @Override
    public boolean isLoaded() {
        return isDisplayed(pageHeading);
    }

    public String getHeadingText() {
        return getText(pageHeading);
    }

    public void openNewWindowAndSwitch() {
        originalWindowHandle = driver.getWindowHandle();
        click(clickHereLink);
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalWindowHandle)) {
                driver.switchTo().window(handle);
                break;
            }
        }
    }

    public void closeCurrentAndSwitchBack() {
        driver.close();
        driver.switchTo().window(originalWindowHandle);
    }
}