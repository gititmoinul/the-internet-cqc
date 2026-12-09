package com.example.internet.tests;

import com.example.internet.base.BaseTest;
import com.example.internet.pages.AddRemoveElementsPage;
import com.example.internet.pages.CheckboxesPage;
import com.example.internet.pages.DropdownPage;
import com.example.internet.pages.DynamicControlsPage;
import com.example.internet.pages.DynamicLoadingPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormControlsTest extends BaseTest {

    @Test(priority = 5)
    public void step5_checkboxes() {
        CheckboxesPage checkboxesPage = new CheckboxesPage(driver);
        checkboxesPage.open();
        Assert.assertTrue(checkboxesPage.isLoaded());

        Assert.assertFalse(checkboxesPage.isCheckboxSelected(0));
        Assert.assertTrue(checkboxesPage.isCheckboxSelected(1));

        checkboxesPage.toggleCheckbox(0);
        checkboxesPage.toggleCheckbox(1);

        Assert.assertTrue(checkboxesPage.isCheckboxSelected(0));
        Assert.assertFalse(checkboxesPage.isCheckboxSelected(1));
    }

    @Test(priority = 6)
    public void step6_dropdown() {
        DropdownPage dropdownPage = new DropdownPage(driver);
        dropdownPage.open();
        Assert.assertTrue(dropdownPage.isLoaded());

        dropdownPage.selectByVisibleText("Option 2");

        Assert.assertEquals(dropdownPage.getSelectedText(), "Option 2");
        Assert.assertEquals(dropdownPage.getSelectedValue(), "2");
        Assert.assertFalse(dropdownPage.isOptionEnabled("Please select an option"));
    }

    @Test(priority = 7)
    public void step7_addRemoveElements() {
        AddRemoveElementsPage addRemovePage = new AddRemoveElementsPage(driver);
        addRemovePage.open();
        Assert.assertTrue(addRemovePage.isLoaded());

        addRemovePage.addElements(3);
        Assert.assertEquals(addRemovePage.getDeleteButtonsCount(), 3);

        addRemovePage.deleteFirstElement();
        Assert.assertEquals(addRemovePage.getDeleteButtonsCount(), 2);
    }

    @Test(priority = 8)
    public void step8_dynamicLoadingExample1() {
        DynamicLoadingPage dynamicLoadingPage = new DynamicLoadingPage(driver);
        dynamicLoadingPage.open();
        Assert.assertTrue(dynamicLoadingPage.isLoaded());

        dynamicLoadingPage.clickStart();
        Assert.assertEquals(dynamicLoadingPage.getLoadedText(), "Hello World!");
    }

    @Test(priority = 9)
    public void step9_dynamicControls() {
        DynamicControlsPage dynamicControlsPage = new DynamicControlsPage(driver);
        dynamicControlsPage.open();
        Assert.assertTrue(dynamicControlsPage.isLoaded());

        dynamicControlsPage.clickRemoveCheckbox();
        Assert.assertTrue(dynamicControlsPage.isCheckboxGone());
        Assert.assertEquals(dynamicControlsPage.getMessageText(), "It's gone!");

        dynamicControlsPage.clickEnableInput();
        Assert.assertTrue(dynamicControlsPage.isInputEnabled());
        Assert.assertEquals(dynamicControlsPage.getMessageText(), "It's enabled!");
    }
}