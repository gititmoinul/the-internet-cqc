package com.example.internet.tests;

import com.example.internet.base.BaseTest;
import com.example.internet.pages.JavaScriptAlertsPage;
import com.example.internet.pages.NestedFramesPage;
import com.example.internet.pages.WindowsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlertsFramesWindowsTest extends BaseTest {

    @Test(priority = 10)
    public void steps10To12_javaScriptAlertsConfirmAndPrompt() {
        JavaScriptAlertsPage alertsPage = new JavaScriptAlertsPage(driver);
        alertsPage.open();
        Assert.assertTrue(alertsPage.isLoaded());

        // Step 10: JS Alert
        alertsPage.triggerAlert();
        Assert.assertEquals(alertsPage.getAlertTextAndAccept(), "I am a JS Alert");
        Assert.assertEquals(alertsPage.getResultText(), "You successfully clicked an alert");

        // Step 11: JS Confirm
        alertsPage.triggerConfirm();
        alertsPage.dismissAlert();
        Assert.assertEquals(alertsPage.getResultText(), "You clicked: Cancel");

        // Step 12: JS Prompt
        alertsPage.triggerPrompt();
        alertsPage.sendTextToPromptAndAccept("Hello CQC");
        Assert.assertEquals(alertsPage.getResultText(), "You entered: Hello CQC");
    }

    @Test(priority = 11)
    public void step13_nestedFrames() {
        NestedFramesPage framesPage = new NestedFramesPage(driver);
        framesPage.open();
        Assert.assertTrue(framesPage.isLoaded());

        Assert.assertEquals(framesPage.getMiddleFrameText(), "MIDDLE");
        Assert.assertEquals(framesPage.getBottomFrameText(), "BOTTOM");
    }

    @Test(priority = 12)
    public void step14_multipleWindows() {
        WindowsPage windowsPage = new WindowsPage(driver);
        windowsPage.open();
        Assert.assertTrue(windowsPage.isLoaded());

        Assert.assertEquals(windowsPage.getHeadingText(), "Opening a new window");

        windowsPage.openNewWindowAndSwitch();
        Assert.assertEquals(windowsPage.getHeadingText(), "New Window");

        windowsPage.closeCurrentAndSwitchBack();
        Assert.assertEquals(windowsPage.getHeadingText(), "Opening a new window");
    }
}