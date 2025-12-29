package com.indiamart_app.qa.Testcases;

import com.indiamart.qa.PageObjects.HamburgerMenu;
import com.indiamart.qa.PageObjects.HomePage;
import com.indiamart.qa.PageObjects.Notifications;
import com.indiamart_app.qa.Base.base;
import io.appium.java_client.android.AndroidDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomePageTest extends base {
    AndroidDriver driver;
    HomePage homePage;
    Notifications notifications;
    HamburgerMenu hamburgerMenu;

    public HomePageTest() {
        super();
    }

    @BeforeMethod
    public void setUp(){
        driver = setting_up_launching_app(driver);
        homePage = new HomePage(driver);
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
    public void Verify_companies_assigned_to_me() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        homePage.get_companies_name_assigned_to_me();
        Assert.assertTrue(homePage.count_of_companies_assigned_to_me() > 0, "Companies assigned to me are not visible");
    }
    @Test(priority = 2)
    public void verifyHotLeadsButtonFunctionality() {
        homePage.ClickOnHotLeadsButton();
        Assert.assertTrue(homePage.VisibilityOfHotLeadsFilters(), "Hot Leads Filters are not visible");
        homePage.ClickOnHotLeadsButton();
    }
    @Test(priority = 3)
    public void verifyNachButtonFunctionality() {
        homePage.ClickOnNachButton();
        Assert.assertTrue(homePage.VisibilityOfNachFilters(), "NACH Filters are not visible");
        homePage.ClickOnNachButton();
    }
    @Test(priority = 4)
    public void verifyConnectButtonFunctionality() {
        homePage.ClickOnConnectButton();
        Assert.assertTrue(homePage.VisibilityOfConnectFilters(), "Connect Filters are not visible");
        homePage.ClickOnConnectButton();
    }
    @Test(priority = 5)
    public void verifyBLActiveButtonFunctionality() {
        homePage.ClickOnBLActiveButton();
        Assert.assertTrue(homePage.VisibilityOfBLActiveFilters(), "BL Active Filters are not visible");
        homePage.ClickOnBLActiveButton();
    }
    @Test(priority = 6)
    public void verifyClickingOnNotificationButtonAndRedirectionToNotificationScreen() {
        homePage.clickNotificationButton();
        Assert.assertTrue(homePage.visibilitiesOfButtonsOnNotificationScreen(), "Hot Leads Filters are not visible");
        notifications.clickOnBackButtonOnNotificationScreen();
        Assert.assertTrue(notifications.HomeScreenRedirectionFromNotificationScreen(), "Outgoing button is not enabled");
    }
    @Test(priority = 7)
    public void verifyClickOnMenuButtonAndVisibilityOfHamBurgerMenuOptions(){
        homePage.clickOnMenuButton();
        Assert.assertTrue(homePage.visibilityOfHamBurgerMenuOptions(), "Ham Burger Menu Options are not visible");
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }

    @Test(priority = 8)
    public void clickingOnNach05Filter(){
        homePage.ClickOnNachButton();
        homePage.clickOnNACH05Button();
        Assert.assertTrue(homePage.isZero5TextAfterSelectionInNACHVisible(), "NACH 05 Filter is not applied");
        homePage.resetFilterSectionOfNACH();
    }

    @Test(priority = 9)
    public void ClickingOnNach10Filter(){
        homePage.ClickOnNachButton();
        homePage.ClickOnNACH10Button();
        Assert.assertTrue(homePage.isTenthTextAfterSelectionInNACHVisible(), "NACH 10 Filter is not applied");
        homePage.resetFilterSectionOfNACH();
    }

    @Test(priority = 10)
    public void ClickingOnNach15Filter() {
        homePage.ClickOnNachButton();
        homePage.ClickOnNACH15Button();
        Assert.assertTrue(homePage.isFifteenTextAfterSelectionInNACHVisible(), "NACH 15 Filter is not applied");
        homePage.resetFilterSectionOfNACH();
    }

    @Test(priority = 11)
    public void ClickingOnNach20Filter() {
        homePage.ClickOnNachButton();
        homePage.ClickOnNACH20Button();
        Assert.assertTrue(homePage.isTwentyTextAfterSelectionInNACHVisible(), "NACH 20 Filter is not applied");
        homePage.resetFilterSectionOfNACH();
    }

    @Test(priority = 12)
    public void ClickingOnNach25Filter() {
        homePage.ClickOnNachButton();
        homePage.ClickOnNACH25Button();
        Assert.assertTrue(homePage.isTwentyFiveTextAfterSelectionInNACHVisible(), "NACH 25 Filter is not applied");
        homePage.resetFilterSectionOfNACH();
    }

    @Test(priority = 13)
    public void ClickingOnNach30Filter() {
        homePage.ClickOnNachButton();
        homePage.ClickOnNACH30Button();
        Assert.assertTrue(homePage.isThirtyTextAfterSelectionInNACHVisible(), "NACH 30 Filter is not applied");
        homePage.resetFilterSectionOfNACH();
    }

    @Test(priority = 14)
    public void ClickingOnHotLeadsUntouchedFilter() {
        homePage.ClickOnHotLeadsButton();
        homePage.clickOnUntouchedFilter();
        Assert.assertTrue(homePage.isUntouchedFilterTextVisible(), "Hot Leads Filter is not applied");
        homePage.resetFilterSectionOfHotLead();
    }

    @Test(priority = 15)
    public void ClickingOnHotLeadsNotTalkedFilter() {
        homePage.ClickOnHotLeadsButton();
        homePage.clickOnNotTalkedFilter();
        Assert.assertTrue(homePage.isNotTalkedFilterTextVisible(), "Hot Leads Filter is not applied");
        homePage.resetFilterSectionOfHotLead();
    }

    @Test(priority = 16)
    public void ClickingOnConnectUntouchedFilter() {
        homePage.ClickOnConnectButton();
        homePage.clickOnConnectUntouchedFilter();
        Assert.assertTrue(homePage.isConnectUntouchedFilterTextVisible(), "Connect Untouched Filter is not applied");
        homePage.resetFilterSectionOfConnect();
    }

    @Test(priority = 17)
    public void ClickingOnConnect15DaysFilter() {
        homePage.ClickOnConnectButton();
        homePage.clickOnConnect15DFilter();
        Assert.assertTrue(homePage.isConnect15DFilterTextVisible(), "Connect 15 Days Filter is not applied");
        homePage.resetFilterSectionOfConnect();
    }

    @Test(priority = 18)
    public void ClickingOnConnect60DaysFilter() {
        homePage.ClickOnConnectButton();
        homePage.clickOnConnect60DFilter();
        Assert.assertTrue(homePage.isConnect60DFilterTextVisible(), "Connect 30 Days Filter is not applied");
        homePage.resetFilterSectionOfConnect();
    }

    @Test(priority = 19)
    public void ClickingOnBLActiveLowFilter() {
        homePage.ClickOnBLActiveButton();
        homePage.ClickOnBLActiveLowFilter();
        Assert.assertTrue(homePage.isBLActiveLowFilterVisible(), "BL Active Low Filter is not applied");
        homePage.resetFilterSectionOfBLActive();
    }

    @Test(priority = 20)
    public void ClickingOnBLActiveMediumFilter() {
        homePage.ClickOnBLActiveButton();
        homePage.ClickOnBLActiveMediumFilter();
        Assert.assertTrue(homePage.isBLActiveMediumFilterVisible(), "BL Active Medium Filter is not applied");
        homePage.resetFilterSectionOfBLActive();
    }

    @Test(priority = 21)
    public void ClickingOnBLActiveHighFilter() {
        homePage.ClickOnBLActiveButton();
        homePage.ClickOnBLActiveHighFilter();
        Assert.assertTrue(homePage.isBLActiveHighFilterVisible(), "BL Active High Filter is not applied");
        homePage.resetFilterSectionOfBLActive();
    }

    @Test(priority = 22)
    public void VerifyingClickingOnCompanyNameAndRedirectionToCompanyPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        homePage.clickOnCompanyName("Staionary & Books");
        Assert.assertTrue(homePage.IsCompanyNameAfterClickingOnCompanyNameVisible("160542664"),"Company name is not visible after clicking on it");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
}
