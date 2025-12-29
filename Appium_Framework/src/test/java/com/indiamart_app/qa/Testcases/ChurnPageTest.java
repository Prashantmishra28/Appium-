package com.indiamart_app.qa.Testcases;

import com.indiamart.qa.PageObjects.Churn;
import com.indiamart_app.qa.Base.base;
import io.appium.java_client.android.AndroidDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class ChurnPageTest extends base {

    AndroidDriver driver;
    Churn churn;

    public ChurnPageTest(){
        super();
    }

    @BeforeMethod
    public void setUp() {
        driver = setting_up_launching_app(driver);
        churn = new Churn(driver);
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
    public void VerifyChurnButtonIsClickableAndRedirection() {
        churn.clickChurnButton();
        Assert.assertTrue(churn.isChurnButtonClickable(),"Churn button is not clickable or not redirected");
        churn.clickChurnButton();
    }
    @Test(priority = 2)
    public void VerifyDTRequestButtonIsClickableAndSelected() {
        churn.clickDtRequestButton();
        Assert.assertTrue(churn.isDtRequestButtonSelected(), "DT Request button is not selected or not clickable");
        churn.clickDtRequestButton();
    }
    @Test(priority = 3)
    public void VerifyOneBounceButtonIsClickableAndSelected() {
        churn.clickOneBounceButton();
        Assert.assertTrue(churn.isOneBounceButtonSelected(), "1 Bounce button is not selected or not clickable");
        churn.clickOneBounceButton();
    }
    @Test(priority = 4)
    public void VerifyTwoBounceButtonIsClickableAndSelected() {
        churn.clickTwoBounceButton();
        Assert.assertTrue(churn.isTwoBounceButtonSelected(), "2 Bounce button is not selected or not clickable");
        churn.clickTwoBounceButton();
    }
    @Test(priority = 5)
    public void VerifyThreeBounceButtonIsClickableAndSelected() {
        churn.clickThreeBounceButton();
        Assert.assertTrue(churn.isThreeBounceButtonSelected(), "3 Bounce button is not selected or not clickable");
        churn.clickThreeBounceButton();
    }
    @Test(priority = 6)
    public void VerifyDeactivationButtonIsClickableAndSelected() {
        churn.clickDeactivationButton();
        Assert.assertTrue(churn.isDeactivationButtonSelected(), "Deactivation button is not selected or not clickable");
        churn.clickDeactivationButton();
    }
    @Test(priority = 7)
    public void VerifyNoDataAvailableMessageWhenNoDataExists() {
        churn.clickChurnButton(); // Assuming this will reset the state
        Assert.assertTrue(churn.isNoDataAvailableMessageDisplayed(),"No data available message is not displayed when no data exists");
    }
}
