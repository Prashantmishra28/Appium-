package com.indiamart_app.qa.Testcases;

import com.indiamart.qa.PageObjects.Company;
import com.indiamart.qa.PageObjects.HamburgerMenu;
import com.indiamart.qa.PageObjects.Search_Functionality;
import com.indiamart_app.qa.Base.base;
import io.appium.java_client.android.AndroidDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SearchFunctionalityTest extends base {

    AndroidDriver driver;
    Search_Functionality searchFunctionality;
    Company company;
    HamburgerMenu hamburgerMenu;

    public SearchFunctionalityTest() {
        super();
    }

    @BeforeMethod
    public void setUp() {
        driver = setting_up_launching_app(driver);
        searchFunctionality = new Search_Functionality(driver);
        hamburgerMenu = new HamburgerMenu(driver);
        company = new Company(driver);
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
    public void verify_clicking_on_search_bar_and_redirection_to_search_screen() {
        searchFunctionality.click_on_search_bar();
        Assert.assertTrue(searchFunctionality.my_company_search_cta_is_visible(), "My Company Search CTA is not visible.");
        searchFunctionality.click_on_back_button_from_search_screen();
        searchFunctionality.Verify_Home_Screen_Redirection_From_Search_Screen();
    }
    @Test(priority = 2)
    public void verify_my_companies_search_functionality_with_valid_company_assigned_to_current_user(){
        searchFunctionality.click_on_search_bar();
        searchFunctionality.enter_text_in_search_bar("64288412");
        Assert.assertTrue(searchFunctionality.get_text_from_search_bar_text_field().contains(searchFunctionality.get_attribute_of_searched_text()), "Text entered in search bar is not correct.");
        searchFunctionality.click_on_back_button_from_search_screen();
        searchFunctionality.Verify_Home_Screen_Redirection_From_Search_Screen();
    }
    @Test(priority = 3)
    public void verify_my_companies_search_functionality_with_invalid_company_assigned_to_current_user() {
        searchFunctionality.click_on_search_bar();
        searchFunctionality.enter_text_in_search_bar("236");
        Assert.assertTrue(searchFunctionality.Actual_Error_Message(), "Invalid company searched under My Company Search.");
        searchFunctionality.click_on_back_button_from_search_screen();
        searchFunctionality.Verify_Home_Screen_Redirection_From_Search_Screen();
    }
    @Test(priority = 4)
    public void verify_clicking_on_global_search_button(){
        searchFunctionality.click_on_search_bar();
        searchFunctionality.click_on_global_search_button();
        Assert.assertTrue(searchFunctionality.global_search_button_is_visible(), "Global Search Button is not displayed.");
        searchFunctionality.click_on_back_button_from_search_screen();
        searchFunctionality.Verify_Home_Screen_Redirection_From_Search_Screen();
    }
    @Test(priority = 5)
    public void verify_global_search_functionality_with_valid_companies() {
        searchFunctionality.click_on_search_bar();
        searchFunctionality.click_on_global_search_button();
        searchFunctionality.enter_text_in_search_bar("236");
        Assert.assertTrue(searchFunctionality.get_text_from_search_bar_text_field().contains(searchFunctionality.get_attribute_of_searched_text()), "Text entered in search bar is correct.");
        searchFunctionality.click_on_back_button_from_search_screen();
        searchFunctionality.Verify_Home_Screen_Redirection_From_Search_Screen();
    }
    @Test(priority = 6)
    public void verify_global_search_functionality_with_invalid_companies() {
        searchFunctionality.click_on_search_bar();
        searchFunctionality.click_on_global_search_button();
        searchFunctionality.enter_text_in_search_bar("@#*@^$");
        Assert.assertTrue(searchFunctionality.Actual_Error_Message(), "Actual error message using Global Search is not displayed.");
        searchFunctionality.click_on_back_button_from_search_screen();
        searchFunctionality.Verify_Home_Screen_Redirection_From_Search_Screen();
    }
    @Test(priority = 7)
    public void VerifyClickingOnCompanyCardFromSearchResults() {
        searchFunctionality.click_on_search_bar();
        searchFunctionality.click_on_global_search_button();
        searchFunctionality.enter_text_in_search_bar("160542664");
        company.clickOnCompanyName("Staionary & Books");
        Assert.assertTrue(company.DetailsOfCompanySelectedAreVisible(),"Company page is not displayed after clicking on the company card");
        Assert.assertTrue(company.IsCompanyNameAfterClickingOnCompanyNameVisible("Staionary & Books"), "Company name is not visible after clicking on the company card");
        hamburgerMenu.clickOnHamburgerMenuButton();
        hamburgerMenu.clickOnMyCompaniesButton();
        Assert.assertTrue(hamburgerMenu.isHomeButtonVisible(),"My Companies Screen is not Visible");
    }
}
