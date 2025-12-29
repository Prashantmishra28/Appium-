package com.indiamart_app.qa.Testcases;

import com.indiamart.qa.PageObjects.Reminder;
import com.indiamart_app.qa.Base.base;
import io.appium.java_client.android.AndroidDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ReminderTest extends base {

    AndroidDriver driver;
    Reminder reminder;

    public ReminderTest() {
        super();
    }

    @BeforeMethod
    public void setUp(){
        driver = setting_up_launching_app(driver);
        reminder = new Reminder(driver);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        try {
            if (result.getStatus() == ITestResult.FAILURE || result.getStatus() == ITestResult.SKIP) {
                try {
                    driver.terminateApp("com.telemerp");
                    driver.activateApp("com.telemerp");
                } catch (Exception e) {
                    try { driver.quit(); } catch (Exception ignored) {}
                    driver = setting_up_launching_app(driver);
                    return;
                }
            }
            driver.quit();
        } catch (Exception ignored) {}
    }

    @Test(priority = 1)
    public void VerifyReminderButtonVisibilityAndClickability() {
        reminder.clickOnReminderButton();
        Assert.assertTrue(reminder.isMonthAndYearTextVisible(),"Month and Year text is not visible");
        Assert.assertTrue(reminder.isAllDaysVisible(), "All days are not visible");
    }
    @Test(priority = 2)
    public void VerifyClickingOnMondayButton() {
        reminder.clickOnMondayButton();
        if (reminder.GetCompaniesListCount() != 0){
            Assert.assertTrue(reminder.GetCompaniesListCount() > 0, "Companies list is empty");
        }
        else {
            Assert.assertTrue(reminder.isReminderTextVisible(), "Reminder text is not visible");
        }
    }
    @Test(priority = 3)
    public void VerifyClickingOnTuesdayButton() {
        reminder.clickOnTuesdayButton();
        if (reminder.GetCompaniesListCount() != 0){
            Assert.assertTrue(reminder.GetCompaniesListCount() > 0, "Companies list is empty");
        }
        else {
            Assert.assertTrue(reminder.isReminderTextVisible(), "Reminder text is not visible");
        }
    }
    @Test(priority = 4)
    public void VerifyClickingOnWednesdayButton() {
        reminder.clickOnWednesdayButton();
        if (reminder.GetCompaniesListCount() != 0){
            Assert.assertTrue(reminder.GetCompaniesListCount() > 0, "Companies list is empty");
        }
        else {
            Assert.assertTrue(reminder.isReminderTextVisible(), "Reminder text is not visible");
        }
    }
    @Test(priority = 5)
    public void VerifyClickingOnThursdayButton() {
        reminder.clickOnThursdayButton();
        if (reminder.GetCompaniesListCount() != 0){
            Assert.assertTrue(reminder.GetCompaniesListCount() > 0, "Companies list is empty");
        }
        else {
            Assert.assertTrue(reminder.isReminderTextVisible(), "Reminder text is not visible");
        }
    }
    @Test(priority = 6)
    public void VerifyClickingOnFridayButton() {
        reminder.clickOnFridayButton();
        if (reminder.GetCompaniesListCount() != 0){
            Assert.assertTrue(reminder.GetCompaniesListCount() > 0, "Companies list is empty");
        }
        else {
            Assert.assertTrue(reminder.isReminderTextVisible(), "Reminder text is not visible");
        }
    }
    @Test(priority = 7)
    public void VerifyClickingOnSaturdayButton() {
        reminder.clickOnSaturdayButton();
        if (reminder.GetCompaniesListCount() != 0){
            Assert.assertTrue(reminder.GetCompaniesListCount() > 0, "Companies list is empty");
        }
        else {
            Assert.assertTrue(reminder.isReminderTextVisible(), "Reminder text is not visible");
        }
    }
    @Test(priority = 8)
    public void VerifyClickingOnSundayButton() {
        reminder.clickOnSundayButton();
        if (reminder.GetCompaniesListCount() != 0){
            Assert.assertTrue(reminder.GetCompaniesListCount() > 0, "Companies list is empty");
        }
        else {
            Assert.assertTrue(reminder.isReminderTextVisible(), "Reminder text is not visible");
        }
    }
    @Test(priority = 9)
    public void VerifyNoReminderTextVisibility() {
        if(reminder.GetCompaniesListCount() == 0) {
            Assert.assertTrue(reminder.isReminderTextVisible(), "Reminder text is not visible");
        }
    }

}
