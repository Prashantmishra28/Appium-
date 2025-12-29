package com.indiamart_app.qa.Testcases;

import com.indiamart.qa.PageObjects.HamburgerMenu;
import com.indiamart_app.qa.Base.base;
import io.appium.java_client.android.AndroidDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HamBurgerMenuTest extends base {

    AndroidDriver driver;
    HamburgerMenu hamburgerMenu;

    public HamBurgerMenuTest(){
        super();
    }
    @BeforeMethod
    public void setUp() {
        driver = setting_up_launching_app(driver);
        hamburgerMenu = new HamburgerMenu(driver);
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
    public void VerifyHamburgerMenuButtonIsClickableAndRedirection() {
        hamburgerMenu.clickOnHamburgerMenuButton();
        Assert.assertTrue(hamburgerMenu.visibilityOfHamBurgerMenuOptions(), "Hamburger menu Options are not Visible");
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 2)
    public void VerifyMyCompaniesButtonIsClickableAndRedirection() {
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 3)
    public void VerifyActivityTrackerButtonIsClickableAndRedirection() {
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnActivityTrackerButton();
        Assert.assertTrue(hamburgerMenu.isEmpTrackerTimelineNameTextVisible(), "Activity Tracker Screen is not Visible");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 4)
    public void VerifyMyVCButtonIsClickableAndRedirection() {
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyVCButton();
        Assert.assertTrue(hamburgerMenu.isEmpVCNameTextVisible(),"My VC Screen is not Visible");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 5)
    public void VerifyMyPerformanceButtonIsClickableAndRedirection() {
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyPerformanceButton();
        Assert.assertTrue(hamburgerMenu.IsEmpTrackerTimelineNameText(),"My Performance Screen is not Visible");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 6)
    public void VerifyGiveFeedbackButtonIsClickableAndRedirection() {
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnGiveFeedbackButton();
        Assert.assertTrue(hamburgerMenu.IsFeedbackTextVisible(), "Give Feedback Screen is not Visible");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 7)
    public void VerifyKnowledgeBaseButtonIsClickableAndRedirection() {
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnKnowledgeBaseButton();
        Assert.assertTrue(hamburgerMenu.isLogInToSupportPortalTextVisibleAfterClickingKnowledgeButton(), "Knowledge Base Screen is not Visible");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 8)
    public void VerifyDailyDigestButtonIsClickableAndRedirection() {
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnDailyDigestButton();
        Assert.assertTrue(hamburgerMenu.IsCSDAndKCDButtonsVisibleAfterClickingDailyDigestButton(),"Daily Digest Screen is not Visible");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 9)
    public void VerifyGetVersionButtonIsClickableAndRedirection() {
        hamburgerMenu.clickOnHamburgerMenuButton();
        Assert.assertTrue(hamburgerMenu.getVersionText().contains("Version"),"Check For Update Screen is not Visible");
        hamburgerMenu.clickOnMyCompaniesButton();
    }
}