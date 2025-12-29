package com.indiamart.qa.PageObjects;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Search_Functionality {

    AndroidDriver driver;
    WebDriverWait wait;

    @AndroidFindBy(id = "com.telemerp:id/search_bar")
    private WebElement searchBar;

    @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement searchBarTextField;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Select My Company Search\"]")
    private WebElement MyCompanySearchButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"No records found\"]")
    private WebElement ActualErrorMessageUsingMyCompanySearch;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Select Global Search\"]")
    private WebElement GlobalSearchButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Home\"]")
    private WebElement homeScreenRedirectionFromSearchScreen;

    @AndroidFindBy(xpath ="//android.widget.Button[@content-desc=\"Toggle Search Options\"]")
    private WebElement backButtonFromSearchScreen;

    public Search_Functionality(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        // Constructor for Home_Screen
    }

    private boolean isElementVisible(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
    }

    private void isElementClickable(WebElement element_click) {
        wait.until(ExpectedConditions.elementToBeClickable(element_click)).click();
    }

    public void click_on_search_bar() {
        isElementClickable(searchBar);
    }

    public void enter_text_in_search_bar(String text) {
        searchBarTextField.sendKeys(text);
    }

    public String get_text_from_search_bar_text_field() {
        return searchBarTextField.getText();
    }

    public String get_attribute_of_searched_text() {
        return searchBarTextField.getAttribute("text");
    }

    public boolean my_company_search_cta_is_visible() {

        return isElementVisible(MyCompanySearchButton);
    }

    public boolean Actual_Error_Message() {
        return isElementVisible(ActualErrorMessageUsingMyCompanySearch);
    }

    public void click_on_global_search_button() {
        isElementClickable(GlobalSearchButton);
    }

    public boolean global_search_button_is_visible() {
        return isElementVisible(GlobalSearchButton);
    }

    public void Verify_Home_Screen_Redirection_From_Search_Screen() {
        isElementClickable(homeScreenRedirectionFromSearchScreen);
    }

    public void click_on_back_button_from_search_screen() {
        isElementClickable(backButtonFromSearchScreen);
    }

}
