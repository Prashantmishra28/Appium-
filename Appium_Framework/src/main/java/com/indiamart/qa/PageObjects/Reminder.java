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

public class Reminder {
    AndroidDriver driver;
    WebDriverWait wait;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Reminder\"]")
    private WebElement reminderButton;

    @AndroidFindBy(xpath = "//android.widget.Image/following-sibling::android.widget.TextView")
    private WebElement MonthAndYearText;

    @AndroidFindBy(xpath = "//android.widget.Image/following-sibling::android.widget.TextView[1]")
    private WebElement reminderText;

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with(@text, \"Tue\")]")
    private WebElement TuesdayButton;

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with(@text, \"Wed\")]")
    private WebElement WednesdayButton;

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with(@text, \"Thu\")]")
    private WebElement ThursdayButton;

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with(@text, \"Fri\")]")
    private WebElement FridayButton;

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with(@text, \"Sat\")]")
    private WebElement SaturdayButton;

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with(@text, \"Sun\")]")
    private WebElement SundayButton;

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with(@text, \"Mon\")]")
    private WebElement MondayButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"No Reminders Found\"]")
    private WebElement noRemindersFoundText;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text, ':')]")
    private List<WebElement> companiesList;


    public Reminder(AndroidDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }


    private boolean isElementVisible(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
    }

    private void isElementClickable(WebElement element_click) {
        wait.until(ExpectedConditions.elementToBeClickable(element_click)).click();
    }

    public void clickOnReminderButton() {
        if (!isElementVisible(reminderButton)) {
            throw new RuntimeException("Reminder button is not visible");
        }
        isElementClickable(reminderButton);
    }

    public boolean isMonthAndYearTextVisible() {
        return isElementVisible(MonthAndYearText);
    }

    public boolean isAllDaysVisible() {
        return isElementVisible(TuesdayButton) &&
               isElementVisible(WednesdayButton) &&
               isElementVisible(ThursdayButton) &&
               isElementVisible(FridayButton) &&
               isElementVisible(SaturdayButton) &&
               isElementVisible(SundayButton) &&
               isElementVisible(MondayButton);
    }

    public void clickOnTuesdayButton() {
        if (!isElementVisible(TuesdayButton)) {
            throw new RuntimeException("Tuesday button is not visible");
        }
        isElementClickable(TuesdayButton);
    }
    public void clickOnWednesdayButton() {
        if (!isElementVisible(WednesdayButton)) {
            throw new RuntimeException("Wednesday button is not visible");
        }
        isElementClickable(WednesdayButton);
    }
    public void clickOnThursdayButton() {
        if (!isElementVisible(ThursdayButton)) {
            throw new RuntimeException("Thursday button is not visible");
        }
        isElementClickable(ThursdayButton);
    }
    public void clickOnFridayButton() {
        if (!isElementVisible(FridayButton)) {
            throw new RuntimeException("Friday button is not visible");
        }
        isElementClickable(FridayButton);
    }
    public void clickOnSaturdayButton() {
        if (!isElementVisible(SaturdayButton)) {
            throw new RuntimeException("Saturday button is not visible");
        }
        isElementClickable(SaturdayButton);
    }
    public void clickOnSundayButton() {
        if (!isElementVisible(SundayButton)) {
            throw new RuntimeException("Sunday button is not visible");
        }
        isElementClickable(SundayButton);
    }
    public void clickOnMondayButton() {
        if (!isElementVisible(MondayButton)) {
            throw new RuntimeException("Monday button is not visible");
        }
        isElementClickable(MondayButton);
    }

    public boolean isReminderTextVisible() {
        return isElementVisible(reminderText);
    }

    public void GetCompaniesList() {
        if (companiesList.isEmpty()) {
            throw new RuntimeException("No companies found");
        }
        for (WebElement company : companiesList) {
            System.out.println(company.getText());
        }
    }

    public int GetCompaniesListCount() {
        return companiesList.size();
    }
}
