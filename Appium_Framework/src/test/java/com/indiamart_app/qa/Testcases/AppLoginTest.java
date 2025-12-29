package com.indiamart_app.qa.Testcases;

import com.indiamart.qa.PageObjects.App_login;
import com.indiamart.qa.Utils.utilities;
import com.indiamart_app.qa.Base.base;
import io.appium.java_client.android.AndroidDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.asserts.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AppLoginTest extends base {

    AndroidDriver driver;
    App_login appLogin;

    public AppLoginTest() {
        super();
    }

    @BeforeMethod
    public void setUp() {
        driver = setting_up_launching_app(driver);
        appLogin = new App_login(driver);
    }
    @AfterMethod
    public void tearDown(ITestResult result) {
        try {
            if (result.getStatus() == ITestResult.FAILURE || result.getStatus() == ITestResult.SKIP) {
                try {
                    driver.terminateApp("com.telemerp");
                    driver.activateApp("com.telemerp");
                } catch (Exception e) {
                    try { driver.quit(); } catch (Exception ignored) {}
                    driver = setting_up_launching_app(driver);
                    return;
                }
            }
            driver.quit();
        } catch (Exception ignored) {}
    }

    @Test(priority = 1)
    public void login_with_valid_credentials_using_email_option() {
//        appLogin.allowCallLogsPermission();
//        appLogin.allowCallLogsPermission();
//        appLogin.allowCallLogsPermission();
        appLogin.clickSignInWithEmail();
        appLogin.enterEmail(prop.getProperty("email"));
        appLogin.clickLoginButton();
//        appLogin.allowCallLogsPermission();
        Assert.assertTrue(appLogin.isDashboardViewVisible());
    }
    @Test(priority = 2, dependsOnMethods = "verify_logout_functionality")
    public void login_with_invalid_credentials_using_email_option() {
//        appLogin.allowCallLogsPermission();
//        appLogin.allowCallLogsPermission();
//        appLogin.allowCallLogsPermission();
        appLogin.clickSignInWithEmail();
        appLogin.enterEmail(utilities.getRandomEmail());
        appLogin.clickLoginButton();
        appLogin.Invalid_email_error_message_is_visible();
        Assert.assertEquals(appLogin.getInvalidEmailErrorMessage(), "Email auth failed");
        appLogin.clickInvalidEmailErrorMessageOkButton();
        appLogin.clickBackButton();
    }

    @Test(priority = 3, dependsOnMethods = "verify_logout_functionality")
    public void login_with_blank_credentials_using_email_option() {

//        appLogin.allowCallLogsPermission();
//        appLogin.allowCallLogsPermission();
//        appLogin.allowCallLogsPermission();
        appLogin.clickSignInWithEmail();
        appLogin.enterEmail("");
        appLogin.clickLoginButton();
        appLogin.toasterisvisible();
        Assert.assertEquals(appLogin.getInvalidEmailToastText(),"Please enter valid email id and mobile number");
        appLogin.clickBackButton();
    }
    @Test(priority = 4, dependsOnMethods = "verify_logout_functionality")
    public void login_with_sign_in_as_google_option() {

//        appLogin.allowCallLogsPermission();
//        appLogin.allowCallLogsPermission();
//        appLogin.allowCallLogsPermission();
        appLogin.clickGoogleLoginButton();
//        appLogin.allowCallLogsPermission();
        appLogin.clickGoogleAccountDisplayName();
        Assert.assertTrue(appLogin.isDashboardViewVisible());
    }

    @Test(priority = 5, dependsOnMethods = "login_with_valid_credentials_using_email_option")
    public void verify_logout_functionality() {
        appLogin.clickOnMenuButton();
        appLogin.clickOnLogoutButton();
        Assert.assertTrue(appLogin.Visibility_Of_Google_Login_Button(),"Google login button is not visible after logout");
    }

}
