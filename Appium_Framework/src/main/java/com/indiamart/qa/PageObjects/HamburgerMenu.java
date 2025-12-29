package com.indiamart.qa.PageObjects;

import com.indiamart.qa.Utils.utilities;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HamburgerMenu {
    AndroidDriver driver;
    WebDriverWait wait;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id=\"com.telemerp:id/img_menu\"]")
    private WebElement hamburgerMenuButton;

    @AndroidFindBy(xpath = "(//android.widget.LinearLayout[@resource-id=\"com.telemerp:id/ll_main\"])[2]/android.widget.LinearLayout")
    private WebElement myCompaniesButton;

    @AndroidFindBy(xpath = "(//android.widget.LinearLayout[@resource-id=\"com.telemerp:id/ll_main\"])[3]/android.widget.LinearLayout")
    private WebElement activityTrackerButton;

    @AndroidFindBy(xpath = "(//android.widget.LinearLayout[@resource-id=\"com.telemerp:id/ll_main\"])[4]")
    private WebElement myVCButton;

    @AndroidFindBy(xpath = "(//android.widget.LinearLayout[@resource-id=\"com.telemerp:id/ll_main\"])[5]")
    private WebElement myPerformanceButton;

    @AndroidFindBy(xpath = "(//android.widget.LinearLayout[@resource-id=\"com.telemerp:id/ll_main\"])[6]")
    private WebElement giveFeedbackButton;

    @AndroidFindBy(xpath = "(//android.widget.LinearLayout[@resource-id=\"com.telemerp:id/ll_main\"])[8]")
    private WebElement knowledgeBaseButton;

    @AndroidFindBy(xpath = "(//android.widget.LinearLayout[@resource-id=\"com.telemerp:id/ll_main\"])[9]")
    private WebElement dailyDigestButton;

    @AndroidFindBy(xpath = "(//android.widget.LinearLayout[@resource-id=\"com.telemerp:id/ll_main\"])[10]")
    private WebElement checkForUpdateButton;

    @AndroidFindBy(xpath = "(//android.widget.LinearLayout[@resource-id=\"com.telemerp:id/ll_main\"])[11]")
    private WebElement logoutButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.telemerp:id/drawer_title_without_image\" and contains(@text, \"Version\")]")
    private WebElement versionText;

    @AndroidFindBy(xpath = "//android.widget.Spinner[@resource-id=\"com.telemerp:id/emp_tracker_timeline_name_ms\"]")
    private WebElement empTrackerTimelineNameText;

    @AndroidFindBy(xpath ="//android.widget.TextView[@text=\"Prashant Mishra (113883)\"]")
    private WebElement EmpVCNameText;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"My Activity\"]")
    private WebElement myActivityScreen;

    @AndroidFindBy(id ="com.android.permissioncontroller:id/permission_allow_foreground_only_button")
    private WebElement allowButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Please share your valuable feedback. It would help us to improve our services.\"]")
    private WebElement giveFeedbackText;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"CSD\"]")
    private WebElement csdButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"KCD\"]")
    private WebElement kcdButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Home\"]")
    private WebElement homeButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Please share your valuable feedback. It would help us to improve our services.\"]")
    private WebElement feedbackText;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Log in to support portal\"]")
    private WebElement logInToSupportPortalTextAfterClickingKnowledgeBaseButton;



    public HamburgerMenu(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, utilities.EXPLICIT_WAIT_TIME);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }
    private boolean isElementVisible(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
    }

    private void isElementClickable(WebElement element_click) {
        wait.until(ExpectedConditions.elementToBeClickable(element_click)).click();
    }

    public boolean visibilityOfHamBurgerMenuOptions() {
        return isElementVisible(myCompaniesButton) &&
                isElementVisible(activityTrackerButton) &&
                isElementVisible(myVCButton) &&
                isElementVisible(myPerformanceButton) &&
                isElementVisible(giveFeedbackButton) &&
                isElementVisible(knowledgeBaseButton) &&
                isElementVisible(dailyDigestButton) &&
                isElementVisible(checkForUpdateButton) &&
                isElementVisible(logoutButton) &&
                isElementVisible(versionText);
    }

    public void clickOnHamburgerMenuButton() {
        isElementClickable(hamburgerMenuButton);
    }
    public void clickOnMyCompaniesButton() {
        isElementClickable(myCompaniesButton);
    }
    public void clickOnActivityTrackerButton() {
        isElementClickable(activityTrackerButton);
    }
    public void clickOnMyVCButton() {
        isElementClickable(myVCButton);
    }
    public void clickOnMyPerformanceButton() {
        isElementClickable(myPerformanceButton);
    }
    public void clickOnGiveFeedbackButton() {
        isElementClickable(giveFeedbackButton);
    }
    public void clickOnKnowledgeBaseButton() {
        isElementClickable(knowledgeBaseButton);
    }
    public void clickOnDailyDigestButton() {
        isElementClickable(dailyDigestButton);
    }
    public void clickOnCheckForUpdateButton() {
        isElementClickable(checkForUpdateButton);
    }
    public String getVersionText() {
        return versionText.getText();
    }

    public boolean isEmpTrackerTimelineNameTextVisible() {
        return isElementVisible(empTrackerTimelineNameText);
    }

    public boolean isEmpVCNameTextVisible() {
        return isElementVisible(EmpVCNameText);
    }

    public boolean IsEmpTrackerTimelineNameText() {
        return myActivityScreen.isDisplayed();
    }
    public boolean isHomeButtonVisible() {
        return isElementVisible(homeButton);
    }
    public boolean IsFeedbackTextVisible() {
        return isElementVisible(feedbackText);
    }
    public boolean isLogInToSupportPortalTextVisibleAfterClickingKnowledgeButton() {
        return isElementVisible(logInToSupportPortalTextAfterClickingKnowledgeBaseButton);
    }
    public boolean IsCSDAndKCDButtonsVisibleAfterClickingDailyDigestButton() {
        return isElementVisible(csdButton) && isElementVisible(kcdButton);
    }



}
