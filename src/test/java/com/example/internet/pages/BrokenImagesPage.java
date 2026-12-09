package com.example.internet.pages;

import com.example.internet.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class BrokenImagesPage extends BasePage {

    private final By brokenImagesLink = By.linkText("Broken Images");
    private final By exampleImages = By.cssSelector(".example img");

    public BrokenImagesPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        click(brokenImagesLink);
    }

    @Override
    public boolean isLoaded() {
        return isDisplayed(exampleImages);
    }

    public int getBrokenImagesCount() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        int brokenCount = 0;

        for (WebElement img : driver.findElements(exampleImages)) {
            Long naturalWidth = (Long) js.executeScript("return arguments[0].naturalWidth;", img);
            if (naturalWidth == null || naturalWidth == 0) {
                brokenCount++;
            }
        }
        return brokenCount;
    }

    public Path captureScreenshot(String outputPath) {
        try {
            Path destination = Paths.get(outputPath);
            Files.createDirectories(destination.getParent());
            Path source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath();
            Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING);
            return destination;
        } catch (IOException e) {
            throw new RuntimeException("Failed to save screenshot to " + outputPath, e);
        }
    }
}