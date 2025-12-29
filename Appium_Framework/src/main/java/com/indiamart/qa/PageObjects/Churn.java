package com.indiamart.qa.PageObjects;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Churn {
    AndroidDriver driver;
    WebDriverWait wait;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Churn\"]")
    private WebElement churnButton;

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with(@text, \"DT Req\")]")
    private WebElement dtRequestButton;

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with(@text, \"1 Bounce\")]")
    private WebElement oneBounceButton;

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with(@text, \"2 Bounce\")]")
    private WebElement twoBounceButton;

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with(@text, \"3 Bounce\")]")
    private WebElement threeBounceButton;

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with(@text, \"Deactivated\")]")
    private WebElement deactivationButton;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text, \"DT Req\")]")
    private WebElement dtRequestButtonIsSelected;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text, \"1 Bounce\")]")
    private WebElement oneBounceButtonIsSelected;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text, \"2 Bounce\")]")
    private WebElement twoBounceButtonIsSelected;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text, \"3 Bounce\")]")
    private WebElement threeBounceButtonIsSelected;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text, \"Deactivated\")]")
    private WebElement deactivationButtonIsSelected;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"No data available\"]")
    private WebElement noDataAvailableMessage;


    public Churn(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void clickChurnButton() {
        churnButton.click();
    }
    public void clickDtRequestButton() {
        dtRequestButton.click();
    }
    public void clickOneBounceButton() {
        oneBounceButton.click();
    }
    public void clickTwoBounceButton() {
        twoBounceButton.click();
    }
    public void clickThreeBounceButton() {
        threeBounceButton.click();
    }
    public void clickDeactivationButton() {
        deactivationButton.click();
    }
    public boolean isDtRequestButtonSelected() {
        return dtRequestButtonIsSelected.isDisplayed();
    }
    public boolean isOneBounceButtonSelected() {
        return oneBounceButtonIsSelected.isDisplayed();
    }
    public boolean isTwoBounceButtonSelected() {
        return twoBounceButtonIsSelected.isDisplayed();
    }
    public boolean isThreeBounceButtonSelected() {
        return threeBounceButtonIsSelected.isDisplayed();
    }
    public boolean isDeactivationButtonSelected() {
        return deactivationButtonIsSelected.isDisplayed();
    }
    public boolean isNoDataAvailableMessageDisplayed() {
        return noDataAvailableMessage.isDisplayed();
    }
    public boolean isChurnButtonClickable() {
        return churnButton.isEnabled();
    }
}
