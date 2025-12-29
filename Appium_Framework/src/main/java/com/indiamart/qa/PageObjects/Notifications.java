package com.indiamart.qa.PageObjects;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Notifications {

    AndroidDriver driver;
    WebDriverWait wait;

    //Notification Section

    @AndroidFindBy(id = "com.telemerp:id/img_bell_notify")
    private WebElement notificationButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"rectangle\" and @text=\"Hotlead\"]")
    private WebElement hotLeadButtonOnNotificationScreen;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Hotlead\")")
    private WebElement hotLeadButtonOnNotificationScreenUiAutomator;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"rectangle\" and @text=\"Incoming\"]")
    private WebElement incomingButtonOnNotificationScreen;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Today\"]")
    private WebElement todayNotifications;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Older\"]")
    private WebElement olderNotifications;

    @AndroidFindBy(id ="com.telemerp:id/img_back_button")
    private WebElement backButtonOnNotificationScreen;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Home\"]")
    private WebElement homeScreenRedirectionFromNotificationScreen;


    public Notifications(AndroidDriver driver) {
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

    public void clickNotificationButton() {
        if (!isElementVisible(notificationButton)) {
            throw new RuntimeException("Notification button is not visible");
        }
        isElementClickable(notificationButton);
    }

    public boolean visibilitiesOfButtonsOnNotificationScreen() {
        // Add logic to verify redirection to the notification screen if needed
        return isElementVisible(hotLeadButtonOnNotificationScreen) &&
                isElementVisible(incomingButtonOnNotificationScreen) &&
                isElementVisible(todayNotifications) &&
                isElementVisible(olderNotifications);
    }
    public void clickOnHotLeadButtonOnNotificationScreen() {
        if (!isElementVisible(hotLeadButtonOnNotificationScreenUiAutomator)) {
            throw new RuntimeException("Hot Lead Button on Notification Screen is not visible");
        }
        isElementClickable(hotLeadButtonOnNotificationScreenUiAutomator);
    }
    public void clickOnIncomingButtonOnNotificationScreen() {
        if (!isElementVisible(incomingButtonOnNotificationScreen)) {
            throw new RuntimeException("Incoming Button on Notification Screen is not visible");
        }
        isElementClickable(incomingButtonOnNotificationScreen);
    }
    public boolean HotLeadsButtonOnNotificationScreenIsSelected() {
        return isElementVisible(hotLeadButtonOnNotificationScreen);
    }
    public boolean IncomingButtonOnNotificationScreenIsSelected() {
        return isElementVisible(incomingButtonOnNotificationScreen);
    }
    public void clickOnBackButtonOnNotificationScreen() {
        if (!isElementVisible(backButtonOnNotificationScreen)) {
            throw new RuntimeException("Back Button on Notification Screen is not visible");
        }
        isElementClickable(backButtonOnNotificationScreen);
    }
    public boolean HomeScreenRedirectionFromNotificationScreen() {
        return isElementVisible(homeScreenRedirectionFromNotificationScreen);
    }
}
