package com.indiamart.qa.PageObjects;

import com.indiamart.qa.Utils.utilities;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class Company {
    AndroidDriver driver;
    WebDriverWait wait;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, \"BuyLead\")]")
    private WebElement BuyLeadTextAfterClickingOnCompanyName;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, \"Lead Mgr\")]")
    private WebElement LeadMgrTextAfterClickingOnCompanyName;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, \"Calls\")]")
    private WebElement CallsTextAfterClickingOnCompanyName;

    @AndroidFindBy(xpath = "//android.widget.ToggleButton[@text=\"Actionable\"]")
    private WebElement ActionableToggleButtonAfterClickingOnCompanyName;

    @AndroidFindBy(xpath = "//android.widget.ToggleButton[@text=\"Engagement\"]")
    private WebElement EngagementToggleButtonAfterClickingOnCompanyName;

    @AndroidFindBy(xpath = "//android.widget.ToggleButton[@text=\"Company\"]")
    private WebElement CompanyToggleButtonAfterClickingOnCompanyName;

    @AndroidFindBy(accessibility = "Exit Whatsapp Update")
    private WebElement GSTVerifyButtonAfterClickingOnCompanyName;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Ticket\"]")
    private WebElement TicketTextAfterClickingOnCompanyName;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"Actionable\"]/android.view.View[2]/android.widget.Button")
    private WebElement TicketScreeRedirectionButtonAfterClickingOnCompanyName;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Send Brochure\"]")
    private WebElement SendBrochureTextAfterClickingOnCompanyName;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Products\"]")
    private WebElement ProductsTextAfterClickingOnCompanyName;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, \"CQS\")]")
    private WebElement CatalogScoreTextAfterClickingOnCompanyName;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Category Actionables\"]")
    private WebElement CategoryActionablesTextAfterClickingOnCompanyName;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, \"Total Categories\")]")
    private WebElement TotalCategoriesTextAfterClickingOnCompanyName;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text, \"Buylead\")]")
    private WebElement BuyLeadChartAfterClickingOnCompanyName;

    @AndroidFindBy(id = "month")
    private WebElement MonthButtonOfBuyLeadChartAfterClickingOnCompanyName;

    @AndroidFindBy(id = "week")
    private WebElement WeekButtonOfBuyLeadChartAfterClickingOnCompanyName;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Enquiry\"]")
    private WebElement EnquiryChartAfterClickingOnCompanyName;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Calls\"]")
    private WebElement CallsChartAfterClickingOnCompanyName;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Lead Mgr\"]")
    private WebElement LeadMgrChartAfterClickingOnCompanyName;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Top Categories BuyLeads Enq. & Calls\"]")
    private WebElement TopCategoriesBuyLeadsEnqAndCallsChartAfterClickingOnCompanyName;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Company Assigned to\"]")
    private WebElement CompanyAssignedToTextAfterClickingOnCompanyName;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Verify GST\"]")
    private WebElement VerifyGSTTextAfterClickingOnVerifyButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"All\"]")
    private WebElement AllTextAfterClickingOnTicketScreeRedirectionButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"rectangle\" and @text=\"Internal\"]")
    private WebElement InternalTextAfterClickingOnTicketScreeRedirectionButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"rectangle\" and @text=\"External\"]")
    private WebElement ExternalTextAfterClickingOnTicketScreeRedirectionButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"MDC\"]")
    private WebElement SendBrochureButtonForMDCService;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Select a number to chat on WhatsApp\"]")
    private WebElement SelectNumberToChatOnWhatsAppText;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"Actionable\"]/android.widget.Button[3]")
    private WebElement AddProductButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Suggested Products\"]")
    private WebElement SuggestedProductsText;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"Actionable\"]/android.view.View[7]")
    private WebElement NoSpecification3Button;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, \"No Specification\")]")
    private WebElement NoSpecificationText;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"Actionable\"]/android.view.View[9]")
    private WebElement NoPriceButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, \"No Price\")]")
    private WebElement NoPriceText;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"Actionable\"]/android.view.View[8]")
    private WebElement NoPhotoButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, \"No Photo\")]")
    private WebElement NoPhotoText;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"Actionable\"]/android.view.View[10]")
    private WebElement UnmappedButton;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text,\"Unmapped\")]")
    private WebElement UnmappedText;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text, \"B Rank\")]")
    private WebElement BRankButton;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text, \"B Rank\")]")
    private WebElement BRankText;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Category Actionables\"]")
    private WebElement CategoriesNameText;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Primary Products\"]")
    private WebElement PrimaryProductsText;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Relevant\"]")
    private WebElement RelevantButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Recent\"]")
    private WebElement RecentButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Past Leads\"]")
    private WebElement PastLeadsButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Call\"]")
    private WebElement CallButtonOnCompanyCard;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, \"Categories -\")]")
    private WebElement CategoriesText;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, \"BuyLeads\")]")
    private WebElement BuyLeadsText;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, \"Enq. & Calls\")]")
    private WebElement EnqAndCallsText;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Previous\"]")
    private WebElement PreviousServiceButton;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Services\"])[1]")
    private WebElement ServicesText;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Start Date\"])[1]")
    private WebElement StartDateText;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"End Date\"])[1]")
    private WebElement EndDateText;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Amt. Paid\"])[1]")
    private WebElement AmtPaidText;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"History\"]")
    private WebElement HistoryButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"STS\"]")
    private WebElement STSButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"CALLS\"]")
    private WebElement CallsButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"PAYMENTS\"]")
    private WebElement PaymentsButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Update\"]")
    private WebElement UpdateButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Call\"]")
    private WebElement CallButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"GENERAL\"]")
    private WebElement GeneralButton;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.widget.Button[5]")
    private WebElement CompanyCardHamburgerButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Help Chat\"]")
    private WebElement HelpChatButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Gallery\"]")
    private WebElement GalleryButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Enter Receipt\"]")
    private WebElement EnterReceiptButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Payment Link\"]")
    private WebElement PaymentLinkButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Share Video Meet\"]")
    private WebElement ShareVideoMeetButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Brochure\"]")
    private WebElement BrochureButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Notify\"]")
    private WebElement NotifyButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Custom Pay Link\"]")
    private WebElement CustomPayLinkButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Tickets\"]")
    private WebElement TicketsButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Buyleads\"]")
    private WebElement BuyLeadsButtonOnCompanyCardHamburgerMenu;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View[1]")
    private WebElement WhatsAppViewForHelpChatOption;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Board\"]")
    private WebElement BoardButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Location\"]")
    private WebElement LocationButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Products\"]")
    private WebElement ProductsButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"VC\"]")
    private WebElement VisitingCardButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Others\"]")
    private WebElement OthersButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Enter Receipt\"]")
    private WebElement EnterReceiptsButton;

    @AndroidFindBy(xpath = "//android.view.View[@text=\"Service Name\"]")
    private WebElement ServiceNameTextinPaymentLinkPage;

    @AndroidFindBy(xpath = "//android.view.View[@text=\"Duration\"]")
    private WebElement DurationTextinPaymentLinkPage;

    @AndroidFindBy(xpath = "//android.view.View[@text=\"MRP\"]")
    private WebElement MRPTextinPaymentLinkPage;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Share Brochure\"]")
    private WebElement ShareBrochureButtonText;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Notify\"]")
    private WebElement NotifyTextinNotifyPage;

    @AndroidFindBy(xpath ="//android.widget.TextView[@resource-id=\"header-text\"]")
    private WebElement CustomPayLinkButtonInCustomPayLinkPage;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, \"BL Active (6W)\")]")
    private WebElement BLActive6WTextOnCompanyCard;

    @AndroidFindBy(xpath = "(//android.view.View[@resource-id='Actionable']//android.widget.Image)[position() <= 6]")
    private List<WebElement> CrossButtonOfNACHIcons;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, \"BL Active\")]")
    private WebElement BLActiveText;

    @AndroidFindBy(id = "com.google.android.apps.maps:id/home_bottom_sheet_container")
    private WebElement GoogleMapContainer;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Dno:38-19-57, Jyoti Nagar, 104 Area, Visakhapatnam adbhehvfyuwevfj sdkvbdsiuvbg, Krushnanandapur, Odisha Locality: 104 area\"]")
    private WebElement AddressButton;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text, \"https://www.\")]")
    private WebElement CatalogButton;

    @AndroidFindBy(id = "companyCrd")
    private WebElement CompanyCardOnSellerList;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"2\"]")
    private WebElement RatingsButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Rating and Reviews\"]")
    private WebElement RatingAndReviewsText;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"3 Months\"]")
    private WebElement ThreeMonthsButtonOnHistoryPage;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"3 - 6 Months\"]")
    private WebElement ThreeToSixMonthsButtonOnHistoryPage;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\">6 Months\"]")
    private WebElement MoreThanSixMonthsButtonOnHistoryPage;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"CALLS\"]")
    private WebElement CallsButtonOnHistoryPage;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"PAYMENTS\"]")
    private WebElement PaymentsButtonOnHistoryPage;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, \"Call:\")]")
    private WebElement CallTextOnHistoryPage;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, \"Effective Connects:\")]")
    private WebElement EffectiveConnectsTextOnHistoryPage;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, \"Video Meets:\")]")
    private WebElement VideoMeetsTextOnHistoryPage;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View")
    private WebElement PaymentViewScreen;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Talked\"]")
    private WebElement TalkedTextButtonOnUpdatePage;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Not Talked\"]")
    private WebElement NotTalkedTextButtonOnUpdatePage;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"UpSell - Fresh\"]")
    private WebElement UpSellFreshTextButtonOnUpdatePage;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"UpSell - Follow Up\"]")
    private WebElement UpSellFollowUpTextButtonOnUpdatePage;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Engagement\"]")
    private WebElement EngagementTextButtonOnUpdatePage;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Feedback\"]")
    private WebElement FeedbackTextButtonOnUpdatePage;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Ticket\"]")
    private WebElement TicketTextButtonOnUpdatePage;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Others\"]")
    private WebElement OthersTextButtonOnUpdatePage;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.widget.EditText")
    private WebElement DateSelectorButtonOnUpdatePage;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Choose Saturday, November 22th, 2025\"]")
    private WebElement SelectDateOnDatePicker;

    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"updateComments\"]")
    private WebElement UpdateCommentsTextFieldOnUpdatePage;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Update\").instance(0)")
    private WebElement UpdateButtonOnUpdatePage;

    @AndroidFindBy(xpath = "//android.widget.Button[@bounds='[27,885][417,1095]']")
    private WebElement DateSelectorButtonOnGeneralUpdatePage;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.view.View\").instance(2)")
    private WebElement AppDownloadLinkButton;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.view.View\").instance(3)")
    private WebElement SendBankDetailsButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Do you want to Send App Install link to customer?\"]")
    private WebElement AppDownloadLinkText;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"No\"]")
    private WebElement NoButtonOnAppDownloadLinkPopUp;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Yes\"]")
    private WebElement YesButtonOnAppDownloadLinkPopUp;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"SMS Triggered\"]")
    private WebElement SMSTriggeredTextOnAppDownloadLinkPopUp;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"OK\")")
    private WebElement OkButtonOnAppDownloadLinkPopUp;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Please enter exact amount to create receipt automatically.\"]")
    private WebElement EnterExactAmountText;

    @AndroidFindBy(xpath = "//android.widget.EditText[@class=\"android.widget.EditText\"]")
    private WebElement EnterAmountTextField;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Cancel\"]")
    private WebElement CancelButtonOnEnterAmountPopUp;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Send\"]")
    private WebElement SendButtonOnEnterAmountPopUp;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Email - SMS sent successfully\"]")
    private WebElement EmailSMSSentSuccessfullyText;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"OK\"]")
    private WebElement OkButtonOnEmailSMSSentSuccessfullyPopUp;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"domid\"]")
    private WebElement AddChequeImageButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Add Cheque Photo!\"]")
    private WebElement AddChequePhotoText;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Camera\"]")
    private WebElement CameraButtonOnAddChequePhotoPopUp;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Device\"]")
    private WebElement DeviceButtonOnAddChequePhotoPopUp;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"✕\"]")
    private WebElement CrossButtonOnAddChequePhotoPopUp;

    @AndroidFindBy(xpath ="//android.widget.EditText[@resource-id=\"amount\"]")
    private WebElement AmountTextFieldOnEnterReceiptPage;

    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"chequeno\"]")
    private WebElement ChequeNumberTextFieldOnEnterReceiptPage;

    @AndroidFindBy(xpath = "//android.app.Dialog[@text=\"Example Modal\"]/android.view.View[2]")
    private WebElement CameraButtonOnAddChequePhotoPage;

    @AndroidFindBy(xpath = "//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View[5]/android.view.View[3]/android.view.View[2]/android.view.View")
    private WebElement PhotoSelected;

    @AndroidFindBy(id = "com.android.camera2:id/done_button")
    private WebElement DoneButtonOnAddChequePhotoPage;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Untagged Receipt(s)\"]")
    private WebElement UntaggedReceiptsText;

    @AndroidFindBy(xpath = "(//android.view.View[@resource-id=\"row-style\"])")
    private List<WebElement>  ServicePriceList;

    @AndroidFindBy(xpath = "(//android.view.View[@resource-id=\"row-style\"])[1]")
    private WebElement FirstServicePrice;

    public Company(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    private boolean isElementVisible(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
    }

    private void isElementClickable(WebElement element_click) {
        wait.until(ExpectedConditions.elementToBeClickable(element_click)).click();
    }

    public void clickOnCompanyName(String targetText) {
        boolean isFound = false;
        int maxScroll = 10;

        for (int i = 0; i < maxScroll; i++) {
            List<WebElement> visibleElements = driver.findElements(
                    By.xpath("//android.view.View[@resource-id='root']/android.view.View/android.widget.Button")
            );
            for (WebElement el : visibleElements) {
                if (el.getText().contains(targetText)) {
                    el.click();
                    isFound = true;
                    return;
                }
            }
            utilities.scrollDownToBottom(driver, 0.3);
        }
        System.out.println("Element with text '" + targetText + "' not found after scrolling.");
    }

    public boolean IsCompanyNameAfterClickingOnCompanyNameVisible(String companyName) {
        try {
            WebElement companyElement = driver.findElement(
                    By.xpath("//android.widget.TextView[contains(@text, '" + companyName + "')]")
            );
            return isElementVisible(companyElement);
        } catch (NoSuchElementException e) {
            System.out.println("Company name '" + companyName + "' not found.");
            return false;
        }
    }

    public void AllDetailsOfCompanySelectedAreVisible() {
        List<WebElement> elements = Arrays.asList(
                BuyLeadTextAfterClickingOnCompanyName,
                LeadMgrTextAfterClickingOnCompanyName,
                CallsTextAfterClickingOnCompanyName,
                ActionableToggleButtonAfterClickingOnCompanyName,
                EngagementToggleButtonAfterClickingOnCompanyName,
                CompanyToggleButtonAfterClickingOnCompanyName,
                GSTVerifyButtonAfterClickingOnCompanyName,
                TicketTextAfterClickingOnCompanyName,
                TicketScreeRedirectionButtonAfterClickingOnCompanyName,
                SendBrochureTextAfterClickingOnCompanyName,
                ProductsTextAfterClickingOnCompanyName,
                CatalogScoreTextAfterClickingOnCompanyName,
                CategoryActionablesTextAfterClickingOnCompanyName,
                TotalCategoriesTextAfterClickingOnCompanyName,
                BuyLeadChartAfterClickingOnCompanyName,
                EnquiryChartAfterClickingOnCompanyName,
                CallsChartAfterClickingOnCompanyName,
                LeadMgrChartAfterClickingOnCompanyName,
                TopCategoriesBuyLeadsEnqAndCallsChartAfterClickingOnCompanyName,
                CompanyAssignedToTextAfterClickingOnCompanyName
        );

        for (WebElement el : elements) {
            boolean found = scrollAndWaitUntilVisible(el, 50, 1);
            if (found) {
                System.out.println("Element visible: " + el.getText());
            } else {
                System.out.println("Element NOT visible: " + el.toString());
            }
        }
    }
    public boolean scrollAndWaitUntilVisible(WebElement element, int maxScrolls, int waitSeconds) {
        int scrollCount = 0;
        while (scrollCount < maxScrolls) {
            try {
                wait.withTimeout(Duration.ofSeconds(waitSeconds))
                        .until(ExpectedConditions.visibilityOf(element));
                return true;
            } catch (Exception e) {
                utilities.scrollDownToBottom(driver, 0.3);
                scrollCount++;
            }
        }
        return false;
    }

    public boolean DetailsOfCompanySelectedAreVisible(){
        return isElementVisible(BuyLeadTextAfterClickingOnCompanyName) && isElementVisible(LeadMgrTextAfterClickingOnCompanyName)
                && isElementVisible(CallsTextAfterClickingOnCompanyName) && isElementVisible(ActionableToggleButtonAfterClickingOnCompanyName)
                && isElementVisible(EngagementToggleButtonAfterClickingOnCompanyName) && isElementVisible(CompanyToggleButtonAfterClickingOnCompanyName);
    }

    public void ClickOnActionableToggleButtonAfterClickingOnCompanyName() {
        isElementClickable(ActionableToggleButtonAfterClickingOnCompanyName);
    }
    public boolean isActionableToggleDetailsAreVisible(){
        return isElementVisible(GSTVerifyButtonAfterClickingOnCompanyName) && isElementVisible(TicketTextAfterClickingOnCompanyName)
                && isElementVisible(SendBrochureTextAfterClickingOnCompanyName) && isElementVisible(ProductsTextAfterClickingOnCompanyName)
                && isElementVisible(CatalogScoreTextAfterClickingOnCompanyName);
    }
    public void ClickOnEngagementToggleButtonAfterClickingOnCompanyName() {
        isElementClickable(EngagementToggleButtonAfterClickingOnCompanyName);
    }
    public boolean isEngagementToggleDetailsAreVisible() {
        return isElementVisible(BuyLeadChartAfterClickingOnCompanyName) &&
        isElementVisible(EnquiryChartAfterClickingOnCompanyName);
    }
    public void ClickOnCompanyToggleButtonAfterClickingOnCompanyName() {
        isElementClickable(CompanyToggleButtonAfterClickingOnCompanyName);
    }
    public boolean isCompanyToggleDetailsAreVisible() {
        return isElementVisible(CompanyAssignedToTextAfterClickingOnCompanyName);
    }
    public void clickOnVerifyButtonBesideGST() {
        isElementClickable(GSTVerifyButtonAfterClickingOnCompanyName);
    }
    public boolean isVerifyGSTTextAfterClickingOnVerifyButtonVisible() {
        return isElementVisible(VerifyGSTTextAfterClickingOnVerifyButton);
    }
    public void clickOnTicketScreeRedirectionButtonAfterClickingOnCompanyName() {
        isElementClickable(TicketScreeRedirectionButtonAfterClickingOnCompanyName);
    }

    public boolean isTicketScreeRedirectionButtonDetailsAreVisible() {
        return isElementVisible(InternalTextAfterClickingOnTicketScreeRedirectionButton) &&
                isElementVisible(ExternalTextAfterClickingOnTicketScreeRedirectionButton);
    }

    public void clickingOnSendBrochureButtonForMDCService() {
        isElementClickable(SendBrochureButtonForMDCService);
    }

    public boolean isSendBrochureButtonForMDCServicePopUpIsVisible() {
        return isElementVisible(SelectNumberToChatOnWhatsAppText);
    }

    public void clickOnAddProductButton() {
        isElementClickable(AddProductButton);
    }

    public boolean isSuggestedProductsTextVisible() {
        return isElementVisible(SuggestedProductsText);
    }

    public void clickOnNoSpecification3Button() {
        isElementClickable(NoSpecification3Button);
    }
    public boolean isNoSpecificationTextVisible() {
        return isElementVisible(NoSpecificationText);
    }
    public void clickOnNoPriceButton() {
        isElementClickable(NoPriceButton);
    }
    public boolean isNoPriceTextVisible() {
        return isElementVisible(NoPriceText);
    }
    public void clickOnNoPhotoButton() {
        isElementClickable(NoPhotoButton);
    }
    public boolean isNoPhotoTextVisible() {
        return isElementVisible(NoPhotoText);
    }
    public void clickOnUnmappedButton() {
        isElementClickable(UnmappedButton);
    }
    public boolean isUnmappedTextVisible() {
        return isElementVisible(UnmappedText);
    }
    public void clickOnBRankButton() {
        By BRank = By.xpath("//android.widget.Button[contains(@text, \"B Rank\")]");
        boolean found = utilities.scrollToElement(driver, BRank,0.5, 20);
        if(found){
        isElementClickable(BRankButton);
        }
        else{
            System.out.println("B Rank Button is not found");
        }
    }
    public boolean isBRankTexAndCategoryNameTextAndPrimaryProductTextVisible() {
        return isElementVisible(BRankText) && isElementVisible(CategoriesNameText);
    }

    public void clickOnBuyLeadButtonOnEngagementSection() {
        isElementClickable(EngagementToggleButtonAfterClickingOnCompanyName);
        By BuyLeadOnChart = By.xpath("//android.widget.Button[contains(@text, \"Buylead\")]");
        boolean found = utilities.scrollToElement(driver, BuyLeadOnChart,0.5, 20);
        if(found){
            isElementClickable(BuyLeadChartAfterClickingOnCompanyName);
        }
        else{
            System.out.println("BuyLead Button on Engagement Section is not found");
        }
    }
    public boolean IsBuyLeadScreenOptionsAreVisible() {
        return isElementVisible(RelevantButton) && isElementVisible(RecentButton) && isElementVisible(PastLeadsButton);
    }
    public void clickOnTopCategoriesButton() {
        isElementClickable(CallButtonOnCompanyCard);
    }
    public boolean isTopCategoriesDetailsVisible() {
        return isElementVisible(CategoriesText) && isElementVisible(BuyLeadsText) && isElementVisible(EnqAndCallsText);
    }

    public void clickOnPreviousServiceButton() {
        By PreviousService = By.xpath("//android.widget.Button[@text=\"Previous\"]");;
        boolean found = utilities.scrollToElement(driver, PreviousService,0.5, 20);
        if(found){
        isElementClickable(PreviousServiceButton);
        }
        else{
            System.out.println("Previous Service Button is not found");
        }
    }
    public boolean isPreviousServiceDetailsVisible() {
        return isElementVisible(ServicesText) && isElementVisible(StartDateText) && isElementVisible(EndDateText) && isElementVisible(AmtPaidText);
    }
    public void clickOnHistoryButton() {
        isElementClickable(HistoryButton);
    }
    public boolean isHistoryDetailsVisible() {
        return isElementVisible(STSButton) && isElementVisible(CallsButton) && isElementVisible(PaymentsButton);
    }
    public void clickOnUpdateButton() {
        isElementClickable(UpdateButton);
    }
    public boolean isUpdateDetailsVisible() {
        return isElementVisible(CallButton) && isElementVisible(GeneralButton);
    }
    public void clickOnCompanyCardHamburgerButton() {
        isElementClickable(CompanyCardHamburgerButton);
    }
    public boolean isHamburgerMenuDetailsAreVisible() {
        return isElementVisible(HelpChatButton) && isElementVisible(GalleryButton) && isElementVisible(EnterReceiptButton)
                && isElementVisible(PaymentLinkButton) && isElementVisible(ShareVideoMeetButton) && isElementVisible(BrochureButton)
                && isElementVisible(NotifyButton) && isElementVisible(CustomPayLinkButton) && isElementVisible(TicketsButton)
                && isElementVisible(BuyLeadsButtonOnCompanyCardHamburgerMenu);
    }
    public void clickOnHelpChatOptionInCompanyCardHamburgerMenu() {
        isElementClickable(HelpChatButton);
    }
    public boolean isWhatsAppViewForHelpChatOptionVisible() {
        return isElementVisible(WhatsAppViewForHelpChatOption);
    }
    public void clickOnGalleryOptionInCompanyCardHamburgerMenu() {
        isElementClickable(GalleryButton);
    }
    public boolean isGalleryDetailsAreVisible() {
        return isElementVisible(BoardButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu) &&
                isElementVisible(LocationButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu) &&
                isElementVisible(ProductsButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu) &&
                isElementVisible(OthersButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu) &&
                isElementVisible(VisitingCardButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu);
    }

    public void clickOnEnterReceiptsOptionInCompanyCardHamburgerMenu() {
        isElementClickable(EnterReceiptButton);
    }
    public boolean isEnterReceiptsDetailsAreVisible() {
        return isElementVisible(EnterReceiptsButton);
    }
    public void clickOnPaymentLinkOptionInCompanyCardHamburgerMenu() {
        isElementClickable(PaymentLinkButton);
    }
    public boolean isPaymentDetailsAreVisible() {
        return isElementVisible(ServiceNameTextinPaymentLinkPage) && isElementVisible(DurationTextinPaymentLinkPage)
                && isElementVisible(MRPTextinPaymentLinkPage);
    }
    public void clickOnBrochureOptionInCompanyCardHamburgerMenu() {
        isElementClickable(BrochureButton);
    }
    public boolean isBrochureDetailsAreVisible() {
        return isElementVisible(ShareBrochureButtonText);
    }
    public void clickOnNotifyOptionInCompanyCardHamburgerMenu() {
        isElementClickable(NotifyButton);
    }
    public boolean isNotifyTextVisible() {
        return isElementVisible(NotifyTextinNotifyPage);
    }
    public void clickOnCustomPayLinkOptionInCompanyCardHamburgerMenu() {
        isElementClickable(CustomPayLinkButton);
    }
    public boolean isCustomPayLinkButtonVisible() {
        return isElementVisible(CustomPayLinkButtonInCustomPayLinkPage);
    }
    public void clickOnTicketsOptionInCompanyCardHamburgerMenu() {
        isElementClickable(TicketsButton);
    }
    public void clickOnBuyLeadsButtonOnCompanyCardHamburgerMenu() {
        isElementClickable(BuyLeadsButtonOnCompanyCardHamburgerMenu);
    }
    public boolean isNACHDateAndAmountTextVisible() {
        return isElementVisible(BLActive6WTextOnCompanyCard);
    }

    public boolean isBLActiveTextVisible() {
        return isElementVisible(BLActiveText);
    }

    public int getCrossButtonCount() {
        return CrossButtonOfNACHIcons.size();
    }

    public void VisibilityOnAddressButton() {
        By Address = By.xpath("//android.widget.Button[@text=\"Dno:38-19-57, Jyoti Nagar, 104 Area, Visakhapatnam adbhehvfyuwevfj sdkvbdsiuvbg, Krushnanandapur, Odisha Locality: 104 area\"]");
        boolean found = utilities.scrollToElement(driver, Address,0.5, 20);
        if(found) {
            isElementVisible(AddressButton);
        }
        else{
            System.out.println("Address Button is not found");
        }
    }

    public boolean isGoogleMapContainerVisible() {
        return isElementVisible(GoogleMapContainer);
    }

    public void VisibilityOfCatalogURL() {
        By Catalog = By.xpath("//android.widget.Button[contains(@text, \"https://www.\")]");
        boolean found = utilities.scrollToElement(driver, Catalog,0.5, 20);
        if(found) {
            isElementClickable(CatalogButton);
        }
        else{
            System.out.println("Catalog Button is not found");
        }
    }
    public boolean isCompanyCardOnSellerListVisible() {
        return isElementVisible(CompanyCardOnSellerList);
    }
    public void clickOnRatingsButton() {
        By Ratings = By.xpath("//android.widget.Button[@text=\"2\"]");
        boolean found = utilities.scrollToElement(driver, Ratings,0.5, 20);
        if(found) {
            isElementClickable(RatingsButton);
        }
        else{
            System.out.println("Ratings Button is not found");
        }
    }
    public boolean isRatingAndReviewsTextVisible() {
        return isElementVisible(RatingAndReviewsText);
    }

    public boolean isThreeMonthsButtonOnHistoryPageVisible() {
        return isElementVisible(ThreeMonthsButtonOnHistoryPage);
    }
    public boolean isThreeToSixMonthsButtonOnHistoryPageVisible() {
        return isElementVisible(ThreeToSixMonthsButtonOnHistoryPage);
    }
    public boolean isMoreThanSixMonthsButtonOnHistoryPageVisible() {
        return isElementVisible(MoreThanSixMonthsButtonOnHistoryPage);
    }

    public void clickOnCallsButtonOnHistoryPage() {
        isElementClickable(CallsButtonOnHistoryPage);
    }
    public boolean isCallTextOnHistoryPageVisible() {
        return isElementVisible(CallTextOnHistoryPage);
    }
    public boolean isEffectiveConnectsTextOnHistoryPageVisible() {
        return isElementVisible(EffectiveConnectsTextOnHistoryPage);
    }
    public boolean isVideoMeetsTextOnHistoryPageVisible() {
        return isElementVisible(VideoMeetsTextOnHistoryPage);
    }

    public void clickOnPaymentsButtonOnHistoryPage() {
        isElementClickable(PaymentsButtonOnHistoryPage);
    }
    public boolean isPaymentViewScreenVisible() {
        return isElementVisible(PaymentViewScreen);
    }

    public boolean isTalkedTextButtonOnUpdatePageVisible() {
        return isElementVisible(TalkedTextButtonOnUpdatePage);
    }
    public boolean isNotTalkedTextButtonOnUpdatePageVisible() {
        return isElementVisible(NotTalkedTextButtonOnUpdatePage);
    }
    public void clickOnTalkedTextButtonOnUpdatePage() {
        isElementClickable(TalkedTextButtonOnUpdatePage);
    }
    public void clickOnNotTalkedTextButtonOnUpdatePage() {
        isElementClickable(NotTalkedTextButtonOnUpdatePage);
    }
    public boolean isTalkedOptionAreVisible() {
        return isElementVisible(UpSellFreshTextButtonOnUpdatePage) &&
                isElementVisible(UpSellFollowUpTextButtonOnUpdatePage) &&
                isElementVisible(EngagementTextButtonOnUpdatePage) &&
                isElementVisible(FeedbackTextButtonOnUpdatePage) &&
                isElementVisible(TicketTextButtonOnUpdatePage) &&
                isElementVisible(OthersTextButtonOnUpdatePage);
    }

    public void clickOnUpSellFreshTextButtonOnUpdatePage() {
        isElementClickable(UpSellFreshTextButtonOnUpdatePage);
    }
    public void clickOnUpSellFollowUpTextButtonOnUpdatePage() {
        isElementClickable(UpSellFollowUpTextButtonOnUpdatePage);
    }
    public void clickOnEngagementTextButtonOnUpdatePage() {
        isElementClickable(EngagementTextButtonOnUpdatePage);
    }
    public void clickOnFeedbackTextButtonOnUpdatePage() {
        isElementClickable(FeedbackTextButtonOnUpdatePage);
    }
    public void clickOnTicketTextButtonOnUpdatePage() {
        isElementClickable(TicketTextButtonOnUpdatePage);
    }
    public void clickOnOthersTextButtonOnUpdatePage() {
        isElementClickable(OthersTextButtonOnUpdatePage);
    }
    public boolean NotTalkedOptionIsFocused() {
        return "true".equals(NotTalkedTextButtonOnUpdatePage.getAttribute("focused"));
    }

    public void clickOnDateSelectorButtonOnUpdatePage() {
        isElementClickable(DateSelectorButtonOnUpdatePage);
        isElementClickable(SelectDateOnDatePicker);
    }
    public void enterUpdateComments(String comments) {
        UpdateCommentsTextFieldOnUpdatePage.clear();
        UpdateCommentsTextFieldOnUpdatePage.sendKeys(comments);
    }
    public void clickOnUpdateButtonOnUpdatePage() {
        isElementClickable(UpdateButtonOnUpdatePage);
    }

    public void clickOnGeneralButtonOnUpdatePage() {
        isElementClickable(GeneralButton);
    }

    public boolean GeneralUpdateButtonIsFocused() {
        return "true".equals(GeneralButton.getAttribute("focused"));
    }

    public void clickOnDateSelectorButtonOnGeneralUpdatePage() {
        isElementClickable(DateSelectorButtonOnGeneralUpdatePage);
    }
    public void clickOnAppDownloadLinkButton() {
        isElementClickable(AppDownloadLinkButton);
    }
    public boolean isAppDownloadLinkTextVisible() {
        return isElementVisible(AppDownloadLinkText);
    }

    public void clickOnNoButtonOnAppDownloadLinkPopUp() {
        isElementClickable(NoButtonOnAppDownloadLinkPopUp);
    }
    public void clickOnYesButtonOnAppDownloadLinkPopUp() {
        isElementClickable(YesButtonOnAppDownloadLinkPopUp);
    }
    public boolean isSMSTriggeredTextOnAppDownloadLinkPopUpVisible() {
        return isElementVisible(SMSTriggeredTextOnAppDownloadLinkPopUp);
    }
    public void clickOnOkButtonOnAppDownloadLinkPopUp() {
        isElementClickable(OkButtonOnAppDownloadLinkPopUp);
    }
    public void clickOnSendBankDetailsButton() {
        isElementClickable(SendBankDetailsButton);
    }

    public boolean isEnterExactAmountTextVisible() {
        return isElementVisible(EnterExactAmountText);
    }

    public void enterAmount(String amountInNotifyMePage) {
        EnterAmountTextField.click();
        EnterAmountTextField.sendKeys(amountInNotifyMePage);
    }

    public void clickOnCancelButtonOnEnterAmountPopUp() {
        isElementClickable(CancelButtonOnEnterAmountPopUp);
    }
    public void clickOnSendButtonOnEnterAmountPopUp() {
        isElementClickable(SendButtonOnEnterAmountPopUp);
    }

    public boolean isEmailSMSSentSuccessfullyTextVisible() {
        return isElementVisible(EmailSMSSentSuccessfullyText);
    }
    public void clickOnOkButtonOnEmailSMSSentSuccessfullyPopUp() {
        isElementClickable(OkButtonOnEmailSMSSentSuccessfullyPopUp);
    }

    public void clickOnBoardButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu() {
        isElementClickable(BoardButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu);
    }
    public void clickOnLocationButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu() {
        isElementClickable(LocationButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu);
    }
    public void clickOnProductsButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu() {
        isElementClickable(ProductsButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu);
    }
    public void clickOnVisitingCardButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu() {
        isElementClickable(VisitingCardButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu);
    }
    public boolean isBoardButtonFocused() {
        return "true".equals(BoardButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu.getAttribute("focused"));
    }
    public boolean isLocationButtonFocused() {
        return "true".equals(LocationButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu.getAttribute("focused"));
    }
    public boolean isProductsButtonFocused() {
        return "true".equals(ProductsButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu.getAttribute("focused"));
    }
    public boolean isVisitingCardButtonFocused() {
        return "true".equals(VisitingCardButtonUponClickingGalleryOptionInCompanyCardHamburgerMenu.getAttribute("focused"));
    }
    public void clickOnAddChequeImageButton() {
        isElementClickable(AddChequeImageButton);
    }
    public boolean isAddChequePhotoTextVisible() {
        return isElementVisible(AddChequePhotoText);
    }
    public boolean isCameraButtonOnAddChequePhotoPopUpVisible() {
        return isElementVisible(CameraButtonOnAddChequePhotoPopUp);
    }
    public boolean isDeviceButtonOnAddChequePhotoPopUpVisible() {
        return isElementVisible(DeviceButtonOnAddChequePhotoPopUp);
    }
    public void clickOnCloseButtonOnAddChequePhotoPopUp() {
        isElementClickable(CrossButtonOnAddChequePhotoPopUp);
    }

    public void enterAmountOnEnterReceiptPage(String amount) {
        AmountTextFieldOnEnterReceiptPage.clear();
        AmountTextFieldOnEnterReceiptPage.sendKeys(amount);
    }
    public void enterChequeNumberOnEnterReceiptPage(String chequeNumber) {
        ChequeNumberTextFieldOnEnterReceiptPage.clear();
        ChequeNumberTextFieldOnEnterReceiptPage.sendKeys(chequeNumber);
    }
    public void clickOnEnterReceiptButton() {
        isElementClickable(EnterReceiptButton);
    }

    public void clickOnCameraButtonOnAddChequePhotoPage() {
        isElementClickable(CameraButtonOnAddChequePhotoPage);
    }
    public void clickOnCameraShutterButton() {
        isElementClickable(PhotoSelected);
    }
    public void clickOnDoneButtonOnAddChequePhotoPage() {
        isElementClickable(DoneButtonOnAddChequePhotoPage);
    }

    public boolean isUntaggedReceiptsTextVisible() {
        return isElementVisible(UntaggedReceiptsText);
    }

    public int getServicePriceListCount() {
        return ServicePriceList.size();
    }
    public void clickOnFirstServicePrice() {
        isElementClickable(FirstServicePrice);
    }
}
