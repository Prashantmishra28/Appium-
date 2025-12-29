package com.indiamart_app.qa.Testcases;

import com.indiamart.qa.PageObjects.HamburgerMenu;
import com.indiamart.qa.PageObjects.Notifications;
import com.indiamart_app.qa.Base.base;
import io.appium.java_client.android.AndroidDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class NotificationTest extends base
{
    AndroidDriver driver;
    Notifications notifications;
    HamburgerMenu hamburgerMenu;

    public NotificationTest() {
        super();
    }

    @BeforeMethod
    public void setUp() {
        driver = setting_up_launching_app(driver);
        notifications = new Notifications(driver);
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
    public void verify_notification_button_functionality() {
        notifications.clickNotificationButton();
        Assert.assertTrue(notifications.visibilitiesOfButtonsOnNotificationScreen(), "Buttons on notification screen are not visible");
    }

    @Test(priority = 2)
    public void VerifyClickingOnHotLeadButtonAndVerifyItIsEnabled() {
        notifications.clickNotificationButton();
        notifications.clickOnHotLeadButtonOnNotificationScreen();
        Assert.assertTrue(notifications.HotLeadsButtonOnNotificationScreenIsSelected(), "Hot Lead button is not enabled");
        notifications.clickOnHotLeadButtonOnNotificationScreen();
    }

    @Test(priority = 3)
    public void VerifyClickingOnIncomingButtonAndVerifyItIsEnabled() {
        notifications.clickNotificationButton();
        notifications.clickOnIncomingButtonOnNotificationScreen();
        Assert.assertTrue(notifications.IncomingButtonOnNotificationScreenIsSelected(), "Incoming button is not enabled");
        notifications.clickOnIncomingButtonOnNotificationScreen();
    }
    @Test(priority = 4)
    public void VerifyClickingOnBackButtonAndVerifyHomeScreen() {
        notifications.clickNotificationButton();
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
        Assert.assertTrue(notifications.HomeScreenRedirectionFromNotificationScreen(), "Outgoing button is not enabled");
    }
}
