package com.indiamart_app.qa.Testcases;

import com.indiamart.qa.PageObjects.Feedback;
import com.indiamart.qa.PageObjects.HamburgerMenu;
import com.indiamart.qa.PageObjects.HomePage;
import com.indiamart_app.qa.Base.base;
import io.appium.java_client.android.AndroidDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FeedbackTest extends base {

    AndroidDriver driver;
    Feedback feedback;
    HomePage homePage;
    HamburgerMenu hamburgerMenu;


    @BeforeMethod
    public void setUp() {
        driver = setting_up_launching_app(driver);
        feedback = new Feedback(driver);
        homePage = new HomePage(driver);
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
    public void VerifyGiveFeedbackButtonIsClickableAndRedirection() {
        feedback.clickHamburgerMenuButtonForFeedback();
        feedback.clickGiveFeedbackButton();
        Assert.assertTrue(feedback.isGiveFeedbackTextVisible(), "Give Feedback button is not clickable or not redirected");
    }
    @Test(priority = 2)
    public void VerifyFeedbackInputFieldIsCLickableAndSubmitButtonIsEnabled() {
        feedback.clickHamburgerMenuButtonForFeedback();
        feedback.clickGiveFeedbackButton();
        feedback.enterFeedback("This is a test feedback.");
        feedback.clickSubmitButton();
        Assert.assertTrue(feedback.isFeedbackSuccessMessageVisible(), "Feedback submission success message is not visible");
        feedback.clickOkButtonAfterFeedbackSubmission();
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
}
