package com.example.internet.pages;

import com.example.internet.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class UploadPage extends BasePage {

    private final By fileUploadLink = By.linkText("File Upload");
    private final By fileInput = By.id("file-upload");
    private final By uploadButton = By.id("file-submit");
    private final By uploadedFilesLabel = By.id("uploaded-files");

    public UploadPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        click(fileUploadLink);
    }

    @Override
    public boolean isLoaded() {
        return isDisplayed(fileInput);
    }

    public void uploadFile(String absoluteFilePath) {
        driver.findElement(fileInput).sendKeys(absoluteFilePath);
        click(uploadButton);
    }

    public String getUploadedFileName() {
        return getText(uploadedFilesLabel);
    }
}