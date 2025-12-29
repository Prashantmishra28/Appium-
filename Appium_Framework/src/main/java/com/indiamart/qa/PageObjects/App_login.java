package com.indiamart.qa.PageObjects;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class App_login {

    AndroidDriver driver;
    WebDriverWait wait;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_button\"]")
    private WebElement call_logs_permission_buttons;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.telemerp:id/other_login\"]")
    private WebElement sign_in_with_email;

    @AndroidFindBy(id = "com.telemerp:id/edit_text_email_id")
    private WebElement email_input;

    @AndroidFindBy(id = "com.telemerp:id/button_login")
    private WebElement login_button;

    @AndroidFindBy(id = "com.telemerp:id/g_login_btn")
    private WebElement google_login_button;

    @AndroidFindBy(id = "com.google.android.gms:id/account_display_name")
    private WebElement google_account_display_name;

    @AndroidFindBy(xpath = "//android.widget.Toast[@text=\"Please enter valid email id and mobile number\"]")
    private WebElement invalid_email_toast;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"android:id/message\"]")
    private WebElement invalid_email_error_message;

    @AndroidFindBy(xpath= "//android.widget.Button[@resource-id=\"android:id/button1\"]")
    private WebElement invalid_email_error_message_ok_button;

    @AndroidFindBy(id="com.telemerp:id/dashboardRelativeId")
    private WebElement dashboard_view;

    @AndroidFindBy(xpath = "(//android.widget.LinearLayout[@resource-id=\"com.telemerp:id/ll_main\"])[11]/android.widget.LinearLayout")
    private WebElement logout_button;

    @AndroidFindBy(id = "com.telemerp:id/img_menu")
    private WebElement menu_button;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.telemerp:id/back\"]")
    private WebElement back_button;

    public App_login(AndroidDriver driver) {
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
    // Methods to interact with the elements
    public void allowCallLogsPermission() {
        isElementClickable(call_logs_permission_buttons);
    }

    public void clickSignInWithEmail() {
        isElementClickable(sign_in_with_email);
    }

    public boolean Visibility_Of_Google_Login_Button(){
        return isElementVisible(google_login_button);
    }

    public void enterEmail(String email) {
        email_input.sendKeys(email);
    }

    public void clickLoginButton() {
        isElementClickable(login_button);
    }

    public void clickGoogleLoginButton() {
        isElementClickable(google_login_button);
    }

    public void clickGoogleAccountDisplayName() {
        isElementClickable(google_account_display_name);
    }

    public void toasterisvisible() {
        try {
            boolean isVisible = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//android.widget.Toast[@text='Please enter valid email id and mobile number']")
            )) != null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getInvalidEmailToastText() {
        return invalid_email_toast.getText();
    }

    public String getInvalidEmailErrorMessage() {
        return invalid_email_error_message.getText();
    }

    public void Invalid_email_error_message_is_visible() {
        // Wait for the error message to be present
        // If the error message is not present, it will throw an exception
        // which we can catch to handle the case where the error message is not displayed
        try {
            boolean isErrorMsgVisible = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("android:id/message"))) != null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void clickInvalidEmailErrorMessageOkButton() {
        isElementClickable(invalid_email_error_message_ok_button);
    }

    public boolean isDashboardViewVisible() {
        try {
            return dashboard_view.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickOnLogoutButton() {

        if(isDashboardViewVisible()) {
            isElementClickable(logout_button);
        } else {
            throw new RuntimeException("Dashboard view is not visible, cannot click on logout button.");
        }
    }

    public void clickOnMenuButton() {

        if(isDashboardViewVisible()) {
            isElementClickable(menu_button);
        } else {
            throw new RuntimeException("Dashboard view is not visible, cannot click on menu button.");
        }
    }
    public void clickBackButton() {
        isElementClickable(back_button);
    }
}
