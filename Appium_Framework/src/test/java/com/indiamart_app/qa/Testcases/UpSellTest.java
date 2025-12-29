package com.indiamart_app.qa.Testcases;

import com.indiamart.qa.PageObjects.HamburgerMenu;
import com.indiamart.qa.PageObjects.UpSell;
import com.indiamart_app.qa.Base.base;
import io.appium.java_client.android.AndroidDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class UpSellTest extends base {

    AndroidDriver driver;
    UpSell upSell;
    HamburgerMenu hamburgerMenu;

    public UpSellTest() {
        super();
    }

    @BeforeMethod
    public void setUp() {
        driver = setting_up_launching_app(driver);
        upSell = new UpSell(driver);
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
    public void VerifyUpSellButtonIsClickableAndRedirection() {
        upSell.clickUpsellButton();
        Assert.assertTrue(upSell.isProposalsTextVisible(), "UpSell button is not clickable or not redirected to the Proposals page");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }

    @Test(priority = 2)
    public void VerifyPlusIconButtonIsVisibleAndClickable() {
        upSell.clickUpsellButton();
        upSell.clickPlusIconButton();
        Assert.assertTrue(upSell.isSelectCompanyTextVisible(), "Plus icon button is not visible");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }

    @Test(priority = 3)
    public void VerifyClickOnSelectCompanyText() {
        upSell.clickUpsellButton();
        upSell.clickPlusIconButton();
        upSell.clickSelectCompanyPlaceholder();
        Assert.assertTrue(upSell.GetCompanyListAfterClickingPlusIcon(), "Select company text is not visible");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }

    @Test(priority = 4)
    public void VerifyClickOnSelectCompanyFromDropdownAndCreatingProposal() {
        upSell.clickUpsellButton();
        upSell.clickPlusIconButton();
        upSell.clickSelectCompanyPlaceholder();
        Assert.assertTrue(upSell.GetCompanyListAfterClickingPlusIcon(), "Select company text is not visible");
        upSell.clickCompanySelectionForProposal();
        Assert.assertTrue(upSell.isSelectedCompanyFromTheListOnProposalPageVisible(), "Proposal is not created after selecting the company from the list");
        upSell.clickTrustSeal1YButton();
        upSell.clickCreateProposalButton();
        Assert.assertTrue(upSell.isCancelAndSendForApprovalButtonVisible(), "Proposal is not created after clicking on Create Proposal button");
        upSell.clickSendForApprovalButton();
        Assert.assertTrue(upSell.isSuccessfullySentToastMessageVisible(), "Proposal is not sent for approval after clicking on Send for Approval button");
        upSell.clickOkButtonOnSuccessToast();
        Assert.assertTrue(upSell.isProposalsTextVisible(), "UpSell button is not clickable or not redirected to the Proposals page");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }

    @Test(priority = 5,invocationCount = 5)
    public void VerifyAmountOnSendProposalScreenForTrustSeal1year() {
        upSell.clickUpsellButton();
        upSell.clickPlusIconButton();
        upSell.clickSelectCompanyPlaceholder();
        Assert.assertTrue(upSell.GetCompanyListAfterClickingPlusIcon(), "Select company text is not visible");
        upSell.clickCompanySelectionForProposal();
        Assert.assertTrue(upSell.isSelectedCompanyFromTheListOnProposalPageVisible(), "Proposal is not created after selecting the company from the list");
        upSell.clickTrustSeal1YButton();
        upSell.clickCreateProposalButton();
        Assert.assertTrue(upSell.isCancelAndSendForApprovalButtonVisible(), "Proposal is not created after clicking on Create Proposal button");
        Assert.assertTrue(upSell.isTrustSeal1YearTextAndPriceDetailsOnSendProposalScreenVisible(), "Trust Seal 1 Year text and price details are not visible on Send Proposal screen");
        Assert.assertEquals(upSell.getMRPAmountOnSendProposalScreen(),"40000","MRP Amount on Send Proposal screen is not correct");
        Assert.assertEquals(upSell.getDealAmountOnSendProposalScreen(), "47200","Deal Amount on Send Proposal screen is not correct");
        Assert.assertEquals(upSell.getNetAmountOfTS1OnSendProposalScreen(),"47200","Net Amount on Send Proposal screen is not correct");
        Assert.assertEquals(upSell.getPayableAmountOfTS1OnSendProposalScreen(),"47200","Net Amount on Send Proposal screen is not correct");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }

    @Test(priority = 6,invocationCount = 5)
    public void VerifyAmountOnSendProposalScreenForTrustSeal2Years() {
        upSell.clickUpsellButton();
        upSell.clickPlusIconButton();
        upSell.clickSelectCompanyPlaceholder();
        Assert.assertTrue(upSell.GetCompanyListAfterClickingPlusIcon(), "Select company text is not visible");
        upSell.clickCompanySelectionForProposal();
        Assert.assertTrue(upSell.isSelectedCompanyFromTheListOnProposalPageVisible(), "Proposal is not created after selecting the company from the list");
        upSell.clickTrustSeal2YButton();
        upSell.clickCreateProposalButton();
        Assert.assertTrue(upSell.isCancelAndSendForApprovalButtonVisible(), "Proposal is not created after clicking on Create Proposal button");
        Assert.assertTrue(upSell.isTrustSeal2YearTextAndPriceDetailsOnSendProposalScreenVisible(), "Trust Seal 1 Year text and price details are not visible on Send Proposal screen");
        Assert.assertEquals(upSell.getMRPAmountOfTS2YOnSendProposalScreen(),"80000","MRP Amount on Send Proposal screen is not correct");
        Assert.assertEquals(upSell.getDealAmountOfTS2YOnSendProposalScreen(), "94400","Deal Amount on Send Proposal screen is not correct");
        Assert.assertEquals(upSell.getNetAmountOfTS2YOnSendProposalScreen(),"94400","Net Amount on Send Proposal screen is not correct");
        Assert.assertEquals(upSell.getPayableAmountOfTS2YOnSendProposalScreen(),"94400","Net Amount on Send Proposal screen is not correct");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }

    @Test(priority = 7,invocationCount = 5)
    public void VerifyAmountOnSendProposalScreenForTrustSeal3Years() {
        upSell.clickUpsellButton();
        upSell.clickPlusIconButton();
        upSell.clickSelectCompanyPlaceholder();
        Assert.assertTrue(upSell.GetCompanyListAfterClickingPlusIcon(), "Select company text is not visible");
        upSell.clickCompanySelectionForProposal();
        Assert.assertTrue(upSell.isSelectedCompanyFromTheListOnProposalPageVisible(), "Proposal is not created after selecting the company from the list");
        upSell.clickTrustSeal3YButton();
        upSell.clickCreateProposalButton();
        Assert.assertTrue(upSell.isCancelAndSendForApprovalButtonVisible(), "Proposal is not created after clicking on Create Proposal button");
        Assert.assertTrue(upSell.isTrustSeal3YearTextAndPriceDetailsOnSendProposalScreenVisible(), "Trust Seal 1 Year text and price details are not visible on Send Proposal screen");
        Assert.assertEquals(upSell.getMRPAmountOfTS3YOnSendProposalScreen(), "100000", "MRP Amount on Send Proposal screen is not correct");
        Assert.assertEquals(upSell.getDealAmountOfTS3YOnSendProposalScreen(), "118000", "Deal Amount on Send Proposal screen is not correct");
        Assert.assertEquals(upSell.getNetAmountOfTS3YOnSendProposalScreen(), "118000", "Net Amount on Send Proposal screen is not correct");
        Assert.assertEquals(upSell.getPayableAmountOfTS3YOnSendProposalScreen(), "118000", "Net Amount on Send Proposal screen is not correct");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }

    @Test(priority = 8, invocationCount = 5)
    public void VerifyAmountOnSendProposalScreenForMDCAnnual() {
        upSell.clickUpsellButton();
        upSell.clickPlusIconButton();
        upSell.clickSelectCompanyPlaceholder();
        Assert.assertTrue(upSell.GetCompanyListAfterClickingPlusIcon(), "Select company text is not visible");
        upSell.clickCompanySelectionForProposal();
        Assert.assertTrue(upSell.isSelectedCompanyFromTheListOnProposalPageVisible(), "Proposal is not created after selecting the company from the list");
        upSell.clickMDCAnnualButton();
        upSell.clickCreateProposalButton();
        Assert.assertTrue(upSell.isCancelAndSendForApprovalButtonVisible(), "Proposal is not created after clicking on Create Proposal button");
        Assert.assertTrue(upSell.isMDCAnnualTextAndPriceDetailsOnSendProposalScreenVisible(), "MDC Annual text and price details are not visible on Send Proposal screen");
        Assert.assertEquals(upSell.getMRPAmountOfMDCAnnualOnSendProposalScreen(), "32000", "MRP Amount on Send Proposal screen is not correct");
        Assert.assertEquals(upSell.getDealAmountOfMDCAnnualOnSendProposalScreen(), "37760", "Deal Amount on Send Proposal screen is not correct");
        Assert.assertEquals(upSell.getNetAmountOfMDCAnnualOnSendProposalScreen(), "37760", "Net Amount on Send Proposal screen is not correct");
        Assert.assertEquals(upSell.getPayableAmountOfMDCAnnualOnSendProposalScreen(), "37760", "Net Amount on Send Proposal screen is not correct");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }

}
