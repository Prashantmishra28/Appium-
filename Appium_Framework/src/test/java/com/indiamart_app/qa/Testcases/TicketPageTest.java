package com.indiamart_app.qa.Testcases;

import com.indiamart.qa.PageObjects.Company;
import com.indiamart.qa.PageObjects.HamburgerMenu;
import com.indiamart.qa.PageObjects.Ticket;
import com.indiamart_app.qa.Base.base;
import io.appium.java_client.android.AndroidDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TicketPageTest extends base {
    AndroidDriver driver;
    Ticket ticket;
    Company company;
    HamburgerMenu hamburgerMenu;

    public TicketPageTest() {
        super();
    }

    @BeforeMethod
    public void setUp() {
        driver = setting_up_launching_app(driver);
        ticket = new Ticket(driver);
        company = new Company(driver);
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
    public void VerifyTicketButtonIsClickableAndRedirection() {
        ticket.clickTicketButton();
        ticket.clickTicketButton();
        Assert.assertTrue(ticket.IsInternalTicketAndExternalTicketButtonVisible(), "Internal and External Ticket buttons are not visible");
    }
    @Test(priority = 2)
    public void VerifyComanyListCountAfterClickingTicketButton() {
        ticket.clickTicketButton();
        ticket.clickTicketButton();
        ticket.GetCompanyListAfterClickingTicketButton();
        Assert.assertTrue(ticket.getCompanyListSize() > 0, "Company list is not visible after clicking Ticket button");
    }
    @Test(priority = 3)
    public void VerifyInternalTicketButtonIsClickableAndEnabled() {
        ticket.clickTicketButton();
        ticket.clickOnInternalTicketButton();
        Assert.assertTrue(ticket.IsInternalTicketButtonVisible(),"Internal Ticket button is not visible or clickable");
        ticket.clickOnInternalTicketButton();
    }

    @Test(priority = 4)
    public void VerifyExternalTicketButtonIsClickableAndServiceAndDeactivationButtonsAreVisible() {
        ticket.clickTicketButton();
        ticket.clickOnExternalTicketButton();
        Assert.assertTrue(ticket.IsServiceAndDeactivationButtonVisible(), "Service and Deactivation buttons are not visible after clicking External Ticket button");
        ticket.clickOnExternalTicketButton();
    }

    @Test(priority = 5)
    public void VerifyServiceButtonsIsClickableAndSelected() {
        ticket.clickTicketButton();
        ticket.clickOnExternalTicketButton();
        ticket.clickOnServicesButton();
        Assert.assertTrue(ticket.isServicesButtonClicked(), "Services button is not clickable or not redirected");
        ticket.IsServiceButtonEnabledAndClickable();
        ticket.clickOnServiceButtonIsEnabled();
    }

    @Test(priority = 6)
    public void VerifyDeactivationButtonIsClickableAndSelected() {
        ticket.clickTicketButton();
        ticket.clickOnExternalTicketButton();
        ticket.clickOnDeactivationButton();
        Assert.assertTrue(ticket.isDeactivationButtonClicked(), "Deactivation button is not clickable or not redirected");
        ticket.IsDeactivationButtonEnabledAndClickable();
        ticket.clickOnDeactivationButtonIsEnabled();
    }
    @Test(priority = 7)
    public void VerifyClickingOnCompanyCardAndRedirectionToTheCompanyPage() {
        ticket.clickTicketButton();
        company.clickOnCompanyName("Staionary & Books");
        Assert.assertTrue(company.isTicketScreeRedirectionButtonDetailsAreVisible(), "Ticket page is not displayed after clicking on Ticket Button");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }

}

