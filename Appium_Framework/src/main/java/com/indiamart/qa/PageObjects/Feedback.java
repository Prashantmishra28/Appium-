package com.indiamart.qa.PageObjects;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Feedback {

    AndroidDriver driver;
    WebDriverWait wait;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id=\"com.telemerp:id/img_menu\"]")
    private WebElement hamburgerMenuButton;

    @AndroidFindBy(xpath = "(//android.widget.LinearLayout[@resource-id=\"com.telemerp:id/ll_main\"])[6]/android.widget.LinearLayout")
    private WebElement giveFeedbackButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Please share your valuable feedback. It would help us to improve our services.\"]")
    private WebElement giveFeedbackText;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\")")
    private WebElement feedbackInputField;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"SUBMIT\")")
    private WebElement submitButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Feedback successfully submitted\"]")
    private WebElement feedbackSuccessMessage;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Ok\"]")
    private WebElement okButtonAfterFeedbackSubmission;


    public Feedback(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    private boolean isElementVisible(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
    }

    private void isElementClickable(WebElement element_click) {
        wait.until(ExpectedConditions.elementToBeClickable(element_click)).click();
    }

    public void clickHamburgerMenuButtonForFeedback() {
        isElementClickable(hamburgerMenuButton);
    }

    public void clickGiveFeedbackButton() {
        isElementClickable(giveFeedbackButton);
    }

    public boolean isGiveFeedbackTextVisible() {
        try {
            return isElementVisible(giveFeedbackText);
        } catch (Exception e) {
            return false;
        }

    }

    public void enterFeedback(String feedback) {
        isElementClickable(feedbackInputField);
        feedbackInputField.sendKeys(feedback);
    }

    public void clickSubmitButton() {
        isElementClickable(submitButton);
    }

    public boolean isFeedbackSuccessMessageVisible() {
        return isElementVisible(feedbackSuccessMessage);
    }

    public void clickOkButtonAfterFeedbackSubmission() {
        isElementClickable(okButtonAfterFeedbackSubmission);
    }

    public boolean submitButtonIsEnabled(){
        return submitButton.isEnabled();
    }

}
