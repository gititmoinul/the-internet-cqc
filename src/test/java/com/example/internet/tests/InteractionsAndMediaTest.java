package com.example.internet.tests;

import com.example.internet.base.BaseTest;
import com.example.internet.pages.BrokenImagesPage;
import com.example.internet.pages.DragAndDropPage;
import com.example.internet.pages.HoversPage;
import com.example.internet.pages.KeyPressesPage;
import com.example.internet.pages.TablesPage;
import com.example.internet.pages.UploadPage;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InteractionsAndMediaTest extends BaseTest {

    @Test(priority = 13)
    public void step15_hovers() {
        HoversPage hoversPage = new HoversPage(driver);
        hoversPage.open();
        Assert.assertTrue(hoversPage.isLoaded());

        Assert.assertFalse(hoversPage.isCaptionDisplayed(0));

        hoversPage.hoverOverAvatar(0);
        Assert.assertTrue(hoversPage.isCaptionDisplayed(0));
        Assert.assertEquals(hoversPage.getCaptionUsername(0), "name: user1");
        Assert.assertTrue(hoversPage.isViewProfileLinkDisplayed(0));
    }

    @Test(priority = 14)
    public void step16_dragAndDrop() {
        DragAndDropPage dragAndDropPage = new DragAndDropPage(driver);
        dragAndDropPage.open();
        Assert.assertTrue(dragAndDropPage.isLoaded());

        Assert.assertEquals(dragAndDropPage.getColumnAHeader(), "A");
        Assert.assertEquals(dragAndDropPage.getColumnBHeader(), "B");

        dragAndDropPage.dragAToB();
        Assert.assertEquals(dragAndDropPage.getColumnAHeader(), "B");
        Assert.assertEquals(dragAndDropPage.getColumnBHeader(), "A");
    }

    @Test(priority = 15)
    public void step17_keyPresses() {
        KeyPressesPage keyPressesPage = new KeyPressesPage(driver);
        keyPressesPage.open();
        Assert.assertTrue(keyPressesPage.isLoaded());

        keyPressesPage.pressKey(Keys.ESCAPE);
        Assert.assertEquals(keyPressesPage.getResultText(), "You entered: ESCAPE");

        keyPressesPage.pressKey(Keys.TAB);
        Assert.assertEquals(keyPressesPage.getResultText(), "You entered: TAB");
    }

    @Test(priority = 16)
    public void step18_sortableDataTables() {
        TablesPage tablesPage = new TablesPage(driver);
        tablesPage.open();
        Assert.assertTrue(tablesPage.isLoaded());

        Assert.assertEquals(tablesPage.getDueAmountByLastName("Conway"), "$50.00");

        tablesPage.sortByLastName();
        List<String> actualLastNames = tablesPage.getAllLastNames();
        List<String> expectedSorted = new ArrayList<>(actualLastNames);
        Collections.sort(expectedSorted);
        Assert.assertEquals(actualLastNames, expectedSorted);
    }

    @Test(priority = 17)
    public void step19_fileUpload() {
        UploadPage uploadPage = new UploadPage(driver);
        uploadPage.open();
        Assert.assertTrue(uploadPage.isLoaded());

        String filePath = Paths.get("src", "test", "resources", "sample-upload.txt")
                .toAbsolutePath()
                .toString();

        uploadPage.uploadFile(filePath);
        Assert.assertEquals(uploadPage.getUploadedFileName(), "sample-upload.txt");
    }

    @Test(priority = 18)
    public void step20_brokenImagesAndScreenshot() {
        BrokenImagesPage brokenImagesPage = new BrokenImagesPage(driver);
        brokenImagesPage.open();
        Assert.assertTrue(brokenImagesPage.isLoaded());

        Assert.assertTrue(brokenImagesPage.getBrokenImagesCount() >= 2);

        Path screenshotPath = brokenImagesPage.captureScreenshot("target/screenshots/broken-images.png");
        Assert.assertTrue(Files.exists(screenshotPath));
    }
}