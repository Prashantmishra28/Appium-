package com.indiamart_app.qa.Testcases;

import com.indiamart.qa.PageObjects.Company;
import com.indiamart.qa.PageObjects.HamburgerMenu;
import com.indiamart.qa.PageObjects.HomePage;
import com.indiamart_app.qa.Base.base;
import io.appium.java_client.android.AndroidDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CompanyCardTest extends base {

    AndroidDriver driver;
    Company company;
    HamburgerMenu hamburgerMenu;
    HomePage homePage;

    public CompanyCardTest(){
        super();
    }

    @BeforeMethod
    public void setUp() {
        driver = setting_up_launching_app(driver);
        company = new Company(driver);
        hamburgerMenu = new HamburgerMenu(driver);
        homePage = new HomePage(driver);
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
    public void VerifyClickinOnCompanyCardAndRedirectionToTheCompanyPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        Assert.assertTrue(company.DetailsOfCompanySelectedAreVisible(), "Company page is not displayed after clicking on the company card");
        Assert.assertTrue(company.IsCompanyNameAfterClickingOnCompanyNameVisible("Staionary & Books"), "Company name is not visible after clicking on the company card");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 2)
    public void VerifyCLickingOnActionableToggleButtonAndRedirectionToEngagementPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.ClickOnActionableToggleButtonAfterClickingOnCompanyName();
        Assert.assertTrue(company.isActionableToggleDetailsAreVisible(), "Actionable details of company is not Visible after clicking on Actionable Toggle Button");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 3)
    public void VerifyClickingOnEngagementToggleButtonAndRedirectionToEngagementPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.ClickOnEngagementToggleButtonAfterClickingOnCompanyName();
        Assert.assertTrue(company.isEngagementToggleDetailsAreVisible(), "Engagement details of company is not Visible after clicking on Engagement Toggle Button");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 4)
    public void VerifyClickingOnCompanyCardAndRedirectionToTheCompanyPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.ClickOnCompanyToggleButtonAfterClickingOnCompanyName();
        Assert.assertTrue(company.isCompanyToggleDetailsAreVisible(), "Company page is not displayed after clicking on the company card");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 5)
    public void VerifyCLickingOnVerifyButtonAndVisiblityOfVerifyGSTPopup() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnVerifyButtonBesideGST();
        Assert.assertTrue(company.isVerifyGSTTextAfterClickingOnVerifyButtonVisible(), "Verify GST popup is not visible after clicking on Verify Button");
        driver.navigate().back();
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 6)
    public void VerifyClickingOnTicketRedirectionButtonAndRedirectionToTicketPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnTicketScreeRedirectionButtonAfterClickingOnCompanyName();
        Assert.assertTrue(company.isTicketScreeRedirectionButtonDetailsAreVisible(), "Ticket page is not displayed after clicking on Ticket Button");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 7)
    public void VerifyClickingOnSendBrochureButtonForMDCServiceAndRedirectionToSendBrochurePage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickingOnSendBrochureButtonForMDCService();
        Assert.assertTrue(company.isSendBrochureButtonForMDCServicePopUpIsVisible(), "Send Brochure page is not displayed after clicking on Send Brochure Button");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 8)
    public void VerifyClickingOnAddProductButtonAndRedirectionToAddProductPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnAddProductButton();
        Assert.assertTrue(company.isSuggestedProductsTextVisible(), "Add Product page is not displayed after clicking on Add Product Button");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 9)
    public void VerifyClickingOnNoSpecificationButtonAndRedirectionToNoSpecificationPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnNoSpecification3Button();
        Assert.assertTrue(company.isNoSpecificationTextVisible(), "No Specification page is not displayed after clicking on No Specification Button");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 10)
    public void VerifyClickingOnNoPriceButtonAndRedirectionToNoPricePage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnNoPriceButton();
        Assert.assertTrue(company.isNoPriceTextVisible(), "No Products page is not displayed after clicking on No Products Button");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 11)
    public void VerifyCLickingOnNoPhotoButtonAndRedirectionToNoPhotoPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnNoPhotoButton();
        Assert.assertTrue(company.isNoPhotoTextVisible(), "No Photo page is not displayed after clicking on No Photo Button");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 12)
    public void VerifyClickingOnUnmappedButtonAndRedirectionToUnmappedPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnUnmappedButton();
        Assert.assertTrue(company.isUnmappedTextVisible(), "Unmapped page is not displayed after clicking on Unmapped Button");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 13)
    public void VerifyClickingOnBRankButtonAndRedirectionToBRankPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnBRankButton();
        Assert.assertTrue(company.isBRankTexAndCategoryNameTextAndPrimaryProductTextVisible(), "BRank page is not displayed after clicking on BRank Button");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 16)
    public void VerifyClickingOnBuyLeadButtonAndRedirectionToBuyLeadPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnBuyLeadButtonOnEngagementSection();
        Assert.assertTrue(company.IsBuyLeadScreenOptionsAreVisible(), "Buy Lead page is not displayed after clicking on Buy Lead Button");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 15)
    public void VerifyClickingOnTopCategoriesButtonAndRedirectionToTopCategoriesPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnTopCategoriesButton();
        driver.navigate().back();
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 14)
    public void VerifyCLickingOnPreviousServiceButtonAndRedirectionToPreviousServicePage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnPreviousServiceButton();
        Assert.assertTrue(company.isPreviousServiceDetailsVisible(), "Previous Service page is not displayed after clicking on Previous Service Button");
        driver.navigate().back();
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 17)
    public void VerifyClickingOnHistoryButtonAndRedirectionToHistoryPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnHistoryButton();
        Assert.assertTrue(company.isHistoryDetailsVisible(), "History page is not displayed after clicking on History Button");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 18)
    public void VerifyClickingOnUpdateButtonAndRedirectionToUpdatePage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnUpdateButton();
        Assert.assertTrue(company.isUpdateDetailsVisible(), "Update page is not displayed after clicking on Update Button");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 19)
    public void VerifyClickingOnCompanyCardHamburgerMenuButtonAndRedirectionToHamburgerMenuPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnCompanyCardHamburgerButton();
        Assert.assertTrue(company.isHamburgerMenuDetailsAreVisible(), "Hamburger Menu page is not displayed after clicking on Hamburger Menu Button");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 20)
    public void VerifyClickingOnHelpChatOptionInCompanyCardHamburgerMenuAndRedirectionToHelpChatPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnCompanyCardHamburgerButton();
        company.clickOnHelpChatOptionInCompanyCardHamburgerMenu();
        Assert.assertTrue(company.isWhatsAppViewForHelpChatOptionVisible(), "Help Chat page is not displayed after clicking on Help Chat Option in Hamburger Menu");
        driver.navigate().back();
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 21)
    public void VerifyClickingOnGalleryOptionInCompanyCardHamburgerMenuAndRedirectionToGalleryPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnCompanyCardHamburgerButton();
        company.clickOnGalleryOptionInCompanyCardHamburgerMenu();
        Assert.assertTrue(company.isGalleryDetailsAreVisible(), "Gallery page is not displayed after clicking on Gallery Option in Hamburger Menu");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 22)
    public void VerifyClickingOnEnterReceiptsOptionInCompanyCardHamburgerMenuAndRedirectionToEnterReceiptsPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnCompanyCardHamburgerButton();
        company.clickOnEnterReceiptsOptionInCompanyCardHamburgerMenu();
        Assert.assertTrue(company.isEnterReceiptsDetailsAreVisible(), "Enter Receipts page is not displayed after clicking on Enter Receipts Option in Hamburger Menu");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 23)
    public void VerifyCLickingOnPaymentLinkOptionInCompanyCardHamburgerMenuAndRedirectionToPaymentPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnCompanyCardHamburgerButton();
        company.clickOnPaymentLinkOptionInCompanyCardHamburgerMenu();
        Assert.assertTrue(company.isPaymentDetailsAreVisible(), "Payment page is not displayed after clicking on Payment Option in Hamburger Menu");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 24)
    public void VerifyClickingOnBrochureOptionInCompanyCardHamburgerMenuAndRedirectionToBrochurePage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnCompanyCardHamburgerButton();
        company.clickOnBrochureOptionInCompanyCardHamburgerMenu();
        Assert.assertTrue(company.isBrochureDetailsAreVisible(), "Brochure page is not displayed after clicking on Brochure Option in Hamburger Menu");
        driver.navigate().back();
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 25)
    public void VerifyClickingOnNotifyOptionInCompanyCardHamburgerMenuAndRedirectionToNotifyMePage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnCompanyCardHamburgerButton();
        company.clickOnNotifyOptionInCompanyCardHamburgerMenu();
        Assert.assertTrue(company.isNotifyTextVisible(), "Notify Me page is not displayed after clicking on Notify Me Option in Hamburger Menu");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 26)
    public void VerifyClickingOnCustomPayLinkOptionInCompanyCardHamburgerMenuAndRedirectionToCustomPayLinkPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnCompanyCardHamburgerButton();
        company.clickOnCustomPayLinkOptionInCompanyCardHamburgerMenu();
        Assert.assertTrue(company.isCustomPayLinkButtonVisible(), "Custom Pay Link page is not displayed after clicking on Custom Pay Link Option in Hamburger Menu");
        driver.navigate().back();
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 27)
    public void VerifyClickingOnTicketOptionInCompanyCardHamburgerMenuAndRedirectionToTicketPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnCompanyCardHamburgerButton();
        company.clickOnTicketsOptionInCompanyCardHamburgerMenu();
        Assert.assertTrue(company.isTicketScreeRedirectionButtonDetailsAreVisible(), "Ticket page is not displayed after clicking on Ticket Option in Hamburger Menu");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 28)
    public void VerifyClickingOnBuyLeadOptionInCompanyCardHamburgerMenuAndRedirectionToBuyLeadPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnCompanyCardHamburgerButton();
        company.clickOnBuyLeadsButtonOnCompanyCardHamburgerMenu();
        Assert.assertTrue(company.IsBuyLeadScreenOptionsAreVisible(), "Buy Lead page is not displayed after clicking on Buy Lead Option in Hamburger Menu");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 29)
    public void VerifyVisibilityOfNACHDateAndNachAmountOnCompanyCard() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        Assert.assertTrue(company.isNACHDateAndAmountTextVisible(), "Nach Date and Nach Amount are not visible on Company Card");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 30)
    public void VerifyCrossButtonVisibilityAndBLActiveTextOnCompanyCard() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        if (company.getCrossButtonCount() > 2) {
            Assert.assertTrue(company.isBLActiveTextVisible(), "BL Active text is not visible on Company Card");
        }
        else {
            Assert.assertTrue(company.getCrossButtonCount() < 2, "Cross button count is less than 2 Company Card");
        }
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 31)
    public void VerifyClickingOnAddressButtonAndRedirectionToGoogleMaps() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.VisibilityOnAddressButton();
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 32)
    public void VerifyClickingOnCatalogURLButtonAndRedirectionToCatalogPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.VisibilityOfCatalogURL();
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 33)
    public void VerifyClickingOnRatingsButtonAndRedirectionToRatingsPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnRatingsButton();
        Assert.assertTrue(company.isRatingAndReviewsTextVisible(), "Ratings page is not displayed after clicking on Ratings Button");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 34)
    public void VerifyHistoryScreenFunctionality() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnHistoryButton();
        Assert.assertTrue(company.isHistoryDetailsVisible(), "History page is not displayed after clicking on History Button");
        Assert.assertTrue(company.isThreeMonthsButtonOnHistoryPageVisible(), "Three Months Button is not visible on History Page");
        Assert.assertTrue(company.isThreeToSixMonthsButtonOnHistoryPageVisible(), "Six Months Button is not visible on History Page");
        Assert.assertTrue(company.isMoreThanSixMonthsButtonOnHistoryPageVisible(), "More than Six Months Button is not visible on History Page");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 35)
    public void VerifyClickingOnCallButtonOnHistoryPageAndRedirectionToCallPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnHistoryButton();
        company.clickOnCallsButtonOnHistoryPage();
        Assert.assertTrue(company.isCallTextOnHistoryPageVisible(), "Call page is not displayed after clicking on Call Button on History Page");
        Assert.assertTrue(company.isEffectiveConnectsTextOnHistoryPageVisible(), "Effective Connects text is not visible on Call page");
        Assert.assertTrue(company.isVideoMeetsTextOnHistoryPageVisible(), "Video Meets text is not visible on Call page");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 36)
    public void VerifyClickingOnPaymentButtonOnHistoryPageAndRedirectionToPaymentPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnHistoryButton();
        company.clickOnPaymentsButtonOnHistoryPage();
        Assert.assertTrue(company.isPaymentViewScreenVisible(), "Payment page is not displayed after clicking on Payment Button on History Page");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 37)
    public void VerifyClickingOnUpdateCallButtonAndRedirectionToUpdateCallPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnUpdateButton();
        Assert.assertTrue(company.isUpdateDetailsVisible() , "Update Call page is not displayed after clicking on Update Call Button on History Page");
        Assert.assertTrue(company.isTalkedTextButtonOnUpdatePageVisible(), "Talked Text Button is not visible on Update Call Page");
        Assert.assertTrue(company.isNotTalkedTextButtonOnUpdatePageVisible(), "Not Talked Text Button is not visible on Update Call Page");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 38)
    public void VerifyClickingOnTalkedTextButtonOnUpdatePageAndRedirectionToTalkedPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnUpdateButton();
        company.clickOnTalkedTextButtonOnUpdatePage();
        Assert.assertTrue(company.isTalkedOptionAreVisible(), "Talked Options are not visible after clicking on Talked Text Button on Update Page");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 39)
    public void VerifyClickingOnNotTalkedTextButtonOnUpdatePageAndRedirectionToNotTalkedPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnUpdateButton();
        company.clickOnNotTalkedTextButtonOnUpdatePage();
        Assert.assertTrue(company.NotTalkedOptionIsFocused(), "Not Talked Options are not visible after clicking on Not Talked Text Button on Update Page");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 40)
    public void VerifyCallUpdateFunctionality() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Akshatha Enterprises");
        company.clickOnUpdateButton();
        company.clickOnTalkedTextButtonOnUpdatePage();
        company.clickOnOthersTextButtonOnUpdatePage();
        company.enterUpdateComments("Test Comment");
        company.clickOnUpdateButtonOnUpdatePage();
        Assert.assertTrue(company.DetailsOfCompanySelectedAreVisible(), "Company page is not displayed after clicking on the company card");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 41)
    public void VerifyClickingOnGeneralButtonOnUpdatePageAndRedirectionToGeneralPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnUpdateButton();
        company.clickOnGeneralButtonOnUpdatePage();
        Assert.assertTrue(company.GeneralUpdateButtonIsFocused(), "General page is not displayed after clicking on General Button on Update Page");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
    @Test(priority = 42)
    public void VerifyGeneralUpdateFunctionality() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnUpdateButton();
        company.clickOnGeneralButtonOnUpdatePage();
        company.enterUpdateComments("Test Comment");
        company.clickOnUpdateButtonOnUpdatePage();
        Assert.assertTrue(company.DetailsOfCompanySelectedAreVisible(), "Company page is not displayed after clicking on the company card");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
//    @Test(priority = 43)
//    public void VerifyClickingOnNotifyButtonAndValidatingTheFunctionalityOfNotifyMePage() {
//        company.clickOnCompanyName("Staionary & Books");
//        company.clickOnCompanyCardHamburgerButton();
//        company.clickOnNotifyOptionInCompanyCardHamburgerMenu();
//        assert company.isNotifyTextVisible() : "Notify Me page is not displayed after clicking on Notify Button";
//        company.clickOnAppDownloadLinkButton();
//        assert company.isAppDownloadLinkTextVisible() : "App Download Link is not visible on Notify Me Page";
//        company.clickOnNoButtonOnAppDownloadLinkPopUp();
//        assert company.isNotifyTextVisible() : "Notify Me page is not displayed after clicking on No Button on App Download Link Pop Up";
//        company.clickOnAppDownloadLinkButton();
//        company.clickOnYesButtonOnAppDownloadLinkPopUp();
//        assert company.isSMSTriggeredTextOnAppDownloadLinkPopUpVisible() : "SMS Triggered text is not visible on App Download Link Pop Up";
//        company.clickOnOkButtonOnAppDownloadLinkPopUp();
//        assert company.isNotifyTextVisible() : "Notify Me page is not displayed after clicking on Notify Button";
//        company.clickOnSendBankDetailsButton();
//        assert company.isEnterExactAmountTextVisible() : "Enter Exact Amount text is not visible after clicking on Send Bank Details Button";
//        company.clickOnCancelButtonOnEnterAmountPopUp();
//        assert company.isNotifyTextVisible() : "Notify Me page is not displayed after clicking on Notify Button";
//        company.clickOnSendBankDetailsButton();
//        company.enterAmount("3500");
//        company.clickOnSendButtonOnEnterAmountPopUp();
//        assert company.isEmailSMSSentSuccessfullyTextVisible() : "Email and SMS sent successfully text is not visible after entering invalid amount";
//        company.clickOnOkButtonOnEmailSMSSentSuccessfullyPopUp();
//        assert company.isNotifyTextVisible() : "Notify Me page is not displayed after clicking on Ok Button on Email SMS Sent Successfully Pop Up";
//    }
    @Test(priority = 44)
    public void VerifyClickingOnGalleryButtonAndValidatingTheFunctionalityOfGalleryPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnCompanyCardHamburgerButton();
        company.clickOnGalleryOptionInCompanyCardHamburgerMenu();
        Assert.assertTrue(company.isGalleryDetailsAreVisible(), "Gallery page is not displayed after clicking on Gallery Button");
        company.clickOnBoardButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu();
        Assert.assertTrue(company.isBoardButtonFocused(), "Board Button is not focused after clicking on Board Button upon clicking Gallery Option in Company Card Hamburger Menu");
        company.clickOnLocationButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu();
        Assert.assertTrue(company.isLocationButtonFocused(), "Location Button is not focused after clicking on Location Button upon clicking Gallery Option in Company Card Hamburger Menu");
        company.clickOnProductsButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu();
        Assert.assertTrue(company.isProductsButtonFocused(), "Products Button is not focused after clicking on Products Button upon clicking Gallery Option in Company Card Hamburger Menu");
        company.clickOnVisitingCardButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu();
        Assert.assertTrue(company.isVisitingCardButtonFocused(), "Visiting Card Button is not focused after clicking on Visiting Card Button upon clicking Gallery Option in Company Card Hamburger Menu");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }
//    @Test(priority = 45)
//    public void VerifyClickingOnEnterReceiptsButtonAndValidatingTheFunctionalityOfEnterReceiptsPage() {
//        company.clickOnCompanyName("Staionary & Books");
//        company.clickOnCompanyCardHamburgerButton();
//        company.clickOnEnterReceiptsOptionInCompanyCardHamburgerMenu();
//        assert company.isEnterReceiptsDetailsAreVisible() : "Enter Receipts page is not displayed after clicking on Enter Receipts Button";
//        company.clickOnAddChequeImageButton();
//        assert company.isAddChequePhotoTextVisible() : "Add Cheque Photo text is not visible after clicking on Add Cheque Image Button";
//        assert company.isCameraButtonOnAddChequePhotoPopUpVisible() : "Camera Button is not visible on Add Cheque Photo Pop Up";
//        assert company.isDeviceButtonOnAddChequePhotoPopUpVisible() : "Device Button is not visible on Add Cheque Photo Pop Up";
//        company.clickOnCameraButtonOnAddChequePhotoPage();
//        company.clickOnCameraShutterButton();
//        company.clickOnDoneButtonOnAddChequePhotoPage();
//        assert company.isEnterReceiptsDetailsAreVisible() : "Enter Receipts page is not displayed after clicking on Enter Receipts Button";
//        company.enterAmountOnEnterReceiptPage("5000");
//        company.enterChequeNumberOnEnterReceiptPage("1234567890");
//        company.clickOnEnterReceiptButton();
//        assert company.isUntaggedReceiptsTextVisible() : "Untagged Receipts text is not visible after entering amount and cheque number on Enter Receipts Page";
//        hamburgerMenu.clickOnHamburgerMenuButton();
//        hamburgerMenu.clickOnMyCompaniesButton();
//        assert hamburgerMenu.isHomeButtonVisible() : "My Companies Screen is not Visible";
//    }
    @Test(priority = 46)
    public void VerifyClickingOnPaymentLinkButtonAndValidatingTheFunctionalityOfPaymentLinkPage() {
        homePage.clickOnEmployeeDropdownButton();
        homePage.selectEmployeeFromDropDownList();
        company.clickOnCompanyName("Staionary & Books");
        company.clickOnCompanyCardHamburgerButton();
        company.clickOnPaymentLinkOptionInCompanyCardHamburgerMenu();
        Assert.assertTrue(company.isPaymentDetailsAreVisible(),"Payment Link page is not displayed after clicking on Payment Link Button");
        Assert.assertEquals(company.getServicePriceListCount(), 11, "Service Price List count is not equal to 11 on Payment Link Page");
        company.clickOnFirstServicePrice();
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(), "My Companies Screen is not Visible");
    }

}
