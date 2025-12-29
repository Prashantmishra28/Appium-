package com.indiamart.qa.PageObjects;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Ticket {
    AndroidDriver driver;
    WebDriverWait wait;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Ticket\"]")
    private WebElement ticketButton;

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with(@text, \"Internal\")]")
    private WebElement internalTicketButton;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text, \"External\")]")
    private WebElement externalTicketButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Services\"]/following-sibling::android.widget.Button[1]")
    private WebElement servicesButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Deactivation\"]/following-sibling::android.widget.Button[1]")
    private WebElement deactivationButton;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text, \"%\")]")
    private List<WebElement> CompanyListAfterClickingTicketButton;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text, \"Services\")]")
    private WebElement servicesButtonIsClicked;

    @AndroidFindBy(xpath ="//android.widget.Button[contains(@text, \"Services\")]")
    private WebElement ServiceButtonIsEnabled;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text, \"Deactivation\")]")
    private WebElement deactivationButtonIsClicked;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text, \"Deactivation\")]")
    private WebElement DeactivationButtonIsEnabled;

    public Ticket(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void clickTicketButton() {
        ticketButton.click();
    }

    public boolean IsInternalTicketAndExternalTicketButtonVisible() {
        return internalTicketButton.isDisplayed() && externalTicketButton.isDisplayed();
    }

    public void clickOnInternalTicketButton() {
        internalTicketButton.click();
    }

    public boolean  IsInternalTicketButtonVisible() {
        return internalTicketButton.isDisplayed();
    }

    public void clickOnExternalTicketButton() {
        externalTicketButton.click();
    }

    public boolean IsServiceAndDeactivationButtonVisible() {
        return servicesButton.isDisplayed() && deactivationButton.isDisplayed();
    }

    public void GetCompanyListAfterClickingTicketButton() {
        if (CompanyListAfterClickingTicketButton != null && !CompanyListAfterClickingTicketButton.isEmpty()) {
            for (WebElement element : CompanyListAfterClickingTicketButton) {
                if (element.isDisplayed()) {
                    System.out.println("Company: " + element.getText());
                }
            }
        } else {
            System.out.println("No companies found in the list.");
        }
    }

    public int getCompanyListSize() {
        return CompanyListAfterClickingTicketButton.size();
    }

    public void clickOnServicesButton() {
        servicesButton.click();
    }

    public void clickOnDeactivationButton() {
        deactivationButton.click();
    }

    public boolean isServicesButtonClicked() {
        return servicesButtonIsClicked.isDisplayed();
    }

    public boolean isDeactivationButtonClicked() {
        return deactivationButtonIsClicked.isDisplayed();
    }

    public void IsServiceButtonEnabledAndClickable() {
        ServiceButtonIsEnabled.isEnabled();
    }
    public void IsDeactivationButtonEnabledAndClickable() {
        DeactivationButtonIsEnabled.isEnabled();
    }
    public void clickOnServiceButtonIsEnabled() {
        ServiceButtonIsEnabled.click();
    }
    public void clickOnDeactivationButtonIsEnabled() {
        DeactivationButtonIsEnabled.click();
    }
}
