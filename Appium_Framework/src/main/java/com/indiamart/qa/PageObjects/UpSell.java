package com.indiamart.qa.PageObjects;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class UpSell {

    AndroidDriver driver;
    WebDriverWait wait;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Upsell\"]")
    private WebElement upsellButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Proposals\"]")
    private WebElement proposalsText;

    @AndroidFindBy(xpath = "(//android.widget.Button[@content-desc='Edit'])[6] | (//android.widget.Button[@content-desc='Edit'])[7]")
    private WebElement PlusIconButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc='Edit']")
    private List<WebElement> PlusIconButtons;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Select Company\"]")
    private WebElement selectCompanyText;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id, \"placeholder\")]")
    private WebElement selectCompanyPlaceholder;

    @AndroidFindBy(className = "android.widget.ListView")
    private List<WebElement> companyListAfterCLickingPlusIcon;

    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"react-select-2-input\"]")
    private WebElement searchCompanyInputInProposalPlusIcon;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Sales CheckList\"]")
    private WebElement salesCheckListText;

    @AndroidFindBy(xpath = "//android.view.View[contains(@resource-id, \"option-0\")]")
    private WebElement companySelectionForProposal;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View[1]/android.view.View[2]/android.view.View")
    private WebElement SelectedCompanyFromTheListOnProposalPage;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Create Proposal\"]")
    private WebElement createProposalButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"TrustSeal 1Y\"]")
    private WebElement trustSeal1YButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"TrustSeal 2Y\"]")
    private WebElement trustSeal2YButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"TrustSeal 3Y\"]")
    private WebElement trustSeal3YButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"MDC Annual\"]")
    private WebElement MDCAnnualButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Cancel\"]")
    private WebElement cancelButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Send for Approval\"]")
    private WebElement sendForApprovalButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Successfully sent.\"]")
    private WebElement successfullySentToastMessage;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"OK\"]")
    private WebElement okButtonOnSuccessToast;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"TrustSEAL 1 year\"]")
    private WebElement trustSeal1YearTextOnSendProposalScreen;

    @AndroidFindBy(xpath = "//android.view.View[@text=\"40000\"]")
    private WebElement MRPAmountOfTS1YOnSendProposalScreen;

    @AndroidFindBy(xpath = "(//android.view.View[@text=\"47200\"])[1]")
    private WebElement DealAmountOfTS1OnSendProposalScreen;

    @AndroidFindBy(xpath = "(//android.view.View[@text=\"47200\"])[2]")
    private WebElement NetAmountOfTS1OnSendProposalScreen;

    @AndroidFindBy(xpath = "(//android.view.View[@text=\"47200\"])[3]")
    private WebElement PayableAmountOfTS1OnSendProposalScreen;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"TrustSEAL 2 years\"]")
    private WebElement trustSeal2YearTextOnSendProposalScreen;

    @AndroidFindBy(xpath = "//android.view.View[@text=\"80000\"]")
    private WebElement MRPAmountOfTS2YOnSendProposalScreen;

    @AndroidFindBy(xpath = "(//android.view.View[@text=\"94400\"])[1]")
    private WebElement DealAmountOfTS2YOnSendProposalScreen;

    @AndroidFindBy(xpath = "(//android.view.View[@text=\"94400\"])[2]")
    private WebElement NetAmountOfTS2YOnSendProposalScreen;

    @AndroidFindBy(xpath = "(//android.view.View[@text=\"94400\"])[3]")
    private WebElement PayableAmountOfTS2YOnSendProposalScreen;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"TrustSEAL 3 years\"]")
    private WebElement trustSeal3YearTextOnSendProposalScreen;

    @AndroidFindBy(xpath = "//android.view.View[@text=\"100000\"]")
    private WebElement MRPAmountOfTS3YOnSendProposalScreen;

    @AndroidFindBy(xpath = "(//android.view.View[@text=\"118000\"])[1]")
    private WebElement DealAmountOfTS3YOnSendProposalScreen;

    @AndroidFindBy(xpath = "(//android.view.View[@text=\"118000\"])[2]")
    private WebElement NetAmountOfTS3YOnSendProposalScreen;

    @AndroidFindBy(xpath = "(//android.view.View[@text=\"118000\"])[3]")
    private WebElement PayableAmountOfTS3YOnSendProposalScreen;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Mini Dynamic Catalog.\"]")
    private WebElement MDCAnnualTextOnSendProposalScreen;

    @AndroidFindBy(xpath = "//android.view.View[@text=\"32000\"]")
    private WebElement MRPAmountOfMDCAnnualOnSendProposalScreen;

    @AndroidFindBy(xpath = "(//android.view.View[@text=\"37760\"])[1]")
    private WebElement DealAmountOfMDCAnnualOnSendProposalScreen;

    @AndroidFindBy(xpath = "(//android.view.View[@text=\"37760\"])[2]")
    private WebElement NetAmountOfMDCAnnualOnSendProposalScreen;

    @AndroidFindBy(xpath = "(//android.view.View[@text=\"37760\"])[3]")
    private WebElement PayableAmountOfMDCAnnualOnSendProposalScreen;


    public UpSell(AndroidDriver driver) {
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

    private boolean isElementVisible(List<WebElement> elements){
        if (elements != null && !elements.isEmpty()) {
            for (WebElement element : elements) {
                if (element.isDisplayed()) {
                    return true;
                }
            }
        }
        return false;
    }

    public void clickUpsellButton() {
        isElementClickable(upsellButton);
    }

    public void clickPlusIconButton() {
        PlusIconButtons.get(PlusIconButtons.size() -1).click();
    }

    public boolean isProposalsTextVisible() {
        return isElementVisible(proposalsText);
    }

    public boolean isSelectCompanyTextVisible() {
        return isElementVisible(selectCompanyText);
    }

    public void clickSelectCompanyPlaceholder() {
        isElementClickable(selectCompanyPlaceholder);
    }

    public void searchCompanyInProposalPlusIcon(String companyName) {
        isElementClickable(searchCompanyInputInProposalPlusIcon);
        searchCompanyInputInProposalPlusIcon.sendKeys(companyName);
    }

//    public List<WebElement> getCompanyListAfterClickingPlusIcon() {
//        return companyListAfterCLickingPlusIcon;
//    }

    public boolean GetCompanyListAfterClickingPlusIcon() {
        return isElementVisible(companyListAfterCLickingPlusIcon);
    }

    public void selectCompanyFromList() {
        isElementVisible(companyListAfterCLickingPlusIcon);
        if (!companyListAfterCLickingPlusIcon.isEmpty()) {
            for (WebElement company : companyListAfterCLickingPlusIcon) {
                if (company.isDisplayed()) {
                    isElementClickable(company);
                    break;
                }
            }
        }
    }

    public boolean isSalesCheckListTextVisible() {
        return isElementVisible(salesCheckListText);
    }

    public void clickCompanySelectionForProposal() {
        isElementClickable(companySelectionForProposal);
    }

    public boolean isSelectedCompanyFromTheListOnProposalPageVisible() {
        return isElementVisible(SelectedCompanyFromTheListOnProposalPage) && isElementVisible(createProposalButton) && isElementVisible(MDCAnnualButton) && isElementVisible(trustSeal3YButton) && isElementVisible(trustSeal2YButton) && isElementVisible(trustSeal1YButton);
    }

    public void clickCreateProposalButton() {
        isElementClickable(createProposalButton);
    }

    public void clickTrustSeal1YButton() {
        isElementClickable(trustSeal1YButton);
    }

    public void clickTrustSeal2YButton() {
        isElementClickable(trustSeal2YButton);
    }

    public void clickTrustSeal3YButton() {
        isElementClickable(trustSeal3YButton);
    }

    public void clickMDCAnnualButton() {
        isElementClickable(MDCAnnualButton);
    }

    public boolean isCancelAndSendForApprovalButtonVisible() {
        return isElementVisible(cancelButton) && isElementVisible(sendForApprovalButton);
    }

    public void clickCancelButton() {
        isElementClickable(cancelButton);
    }
    public void clickSendForApprovalButton() {
        isElementClickable(sendForApprovalButton);
    }

    public boolean isSuccessfullySentToastMessageVisible() {
        return isElementVisible(successfullySentToastMessage);
    }

    public void clickOkButtonOnSuccessToast() {
        isElementClickable(okButtonOnSuccessToast);
    }

    public String getMRPAmountOnSendProposalScreen() {
        return MRPAmountOfTS1YOnSendProposalScreen.getText();
    }
    public String getDealAmountOnSendProposalScreen() {
        return DealAmountOfTS1OnSendProposalScreen.getText();
    }
    public String getNetAmountOfTS1OnSendProposalScreen() {
        return NetAmountOfTS1OnSendProposalScreen.getText();
    }
    public String getPayableAmountOfTS1OnSendProposalScreen() {
        return PayableAmountOfTS1OnSendProposalScreen.getText();
    }

    public boolean isTrustSeal1YearTextAndPriceDetailsOnSendProposalScreenVisible() {
        return isElementVisible(trustSeal1YearTextOnSendProposalScreen) && isElementVisible(MRPAmountOfTS1YOnSendProposalScreen)
                && isElementVisible(DealAmountOfTS1OnSendProposalScreen)
                && isElementVisible(NetAmountOfTS1OnSendProposalScreen)
                && isElementVisible(PayableAmountOfTS1OnSendProposalScreen);
    }

    public boolean isTrustSeal2YearTextAndPriceDetailsOnSendProposalScreenVisible() {
        return isElementVisible(trustSeal2YearTextOnSendProposalScreen) && isElementVisible(MRPAmountOfTS2YOnSendProposalScreen)
                && isElementVisible(DealAmountOfTS2YOnSendProposalScreen)
                && isElementVisible(NetAmountOfTS2YOnSendProposalScreen)
                && isElementVisible(PayableAmountOfTS2YOnSendProposalScreen);
    }

    public boolean isTrustSeal3YearTextAndPriceDetailsOnSendProposalScreenVisible() {
        return isElementVisible(trustSeal3YearTextOnSendProposalScreen) && isElementVisible(MRPAmountOfTS3YOnSendProposalScreen)
                && isElementVisible(DealAmountOfTS3YOnSendProposalScreen)
                && isElementVisible(NetAmountOfTS3YOnSendProposalScreen)
                && isElementVisible(PayableAmountOfTS3YOnSendProposalScreen);
    }

    public boolean isMDCAnnualTextAndPriceDetailsOnSendProposalScreenVisible() {
        return isElementVisible(MDCAnnualTextOnSendProposalScreen) && isElementVisible(MRPAmountOfMDCAnnualOnSendProposalScreen)
                && isElementVisible(DealAmountOfMDCAnnualOnSendProposalScreen)
                && isElementVisible(NetAmountOfMDCAnnualOnSendProposalScreen)
                && isElementVisible(PayableAmountOfMDCAnnualOnSendProposalScreen);
    }

    public String getMRPAmountOfTS2YOnSendProposalScreen() {
        return MRPAmountOfTS2YOnSendProposalScreen.getText();
    }
    public String getDealAmountOfTS2YOnSendProposalScreen() {
        return DealAmountOfTS2YOnSendProposalScreen.getText();
    }
    public String getNetAmountOfTS2YOnSendProposalScreen() {
        return NetAmountOfTS2YOnSendProposalScreen.getText();
    }
    public String getPayableAmountOfTS2YOnSendProposalScreen() {
        return PayableAmountOfTS2YOnSendProposalScreen.getText();
    }
    public String getMRPAmountOfTS3YOnSendProposalScreen() {
        return MRPAmountOfTS3YOnSendProposalScreen.getText();
    }
    public String getDealAmountOfTS3YOnSendProposalScreen() {
        return DealAmountOfTS3YOnSendProposalScreen.getText();
    }
    public String getNetAmountOfTS3YOnSendProposalScreen() {
        return NetAmountOfTS3YOnSendProposalScreen.getText();
    }
    public String getPayableAmountOfTS3YOnSendProposalScreen() {
        return PayableAmountOfTS3YOnSendProposalScreen.getText();
    }
    public String getMRPAmountOfMDCAnnualOnSendProposalScreen() {
        return MRPAmountOfMDCAnnualOnSendProposalScreen.getText();
    }
    public String getDealAmountOfMDCAnnualOnSendProposalScreen() {
        return DealAmountOfMDCAnnualOnSendProposalScreen.getText();
    }
    public String getNetAmountOfMDCAnnualOnSendProposalScreen() {
        return NetAmountOfMDCAnnualOnSendProposalScreen.getText();
    }
    public String getPayableAmountOfMDCAnnualOnSendProposalScreen() {
        return PayableAmountOfMDCAnnualOnSendProposalScreen.getText();
    }

}
