package com.indiamart.qa.PageObjects;

import com.indiamart.qa.Utils.utilities;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class HomePage {

    //Driver and Wait Instances

    AndroidDriver driver;
    WebDriverWait wait;

    //Page Elements

    //Hot Leads Section

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with (@text, \"Hotleads\")]")
    private WebElement hotLeadsButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Untouched\"]/following-sibling::android.widget.Button[1]")
    private WebElement untouchedFilter;

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with(@text, \"Untouched\")]")
    private WebElement untouchedFilterText;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View[1]/android.view.View[1]")
    private WebElement HotLeadFilterResetSelection;

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with(@text, \"Not-Talked\")]")
    private WebElement notTalkedFilterText;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Not-Talked\"]/following-sibling::android.widget.Button[1]")
    private WebElement notTalkedFilter;

    //NACH Section

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with (@text, \"NACH\")]")
    private WebElement nachButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"05th\"]/following-sibling::android.widget.Button[1]")
    private WebElement nachFilter05;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View[1]/android.view.View[2]")
    private WebElement FilterSectionTitle;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"10th\"]/following-sibling::android.widget.Button[1]")
    private WebElement nachFilter10;


    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"15th\"]/following-sibling::android.widget.Button[1]")
    private WebElement nachFilter15;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"20th\"]/following-sibling::android.widget.Button[1]")
    private WebElement nachFilter20;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"25th\"]/following-sibling::android.widget.Button[1]")
    private WebElement nachFilter25;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"30th\"]/following-sibling::android.widget.Button[1]")
    private WebElement nachFilter30;

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with(@text, \"05th\")]")
    private WebElement zero5TextAfterSelectionInNACH;

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with(@text, \"10th\")]")
    private WebElement TenthTextAfterSelectionInNACH;

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with(@text, \"15th\")]")
    private WebElement FifteenTextAfterSelectionInNACH;

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with(@text, \"20th\")]")
    private WebElement TwentyTextAfterSelectionInNACH;

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with(@text, \"25th\")]")
    private WebElement TwentyFiveTextAfterSelectionInNACH;

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with(@text, \"30th\")]")
    private WebElement ThirtyTextAfterSelectionInNACH;

    //Connect Section

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text, \"Connect\")]")
    private WebElement connectButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Untouched\"]/following-sibling::android.widget.Button[1]")
    private WebElement connectUntouchedFilter;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View[1]/android.view.View[3]")
    private WebElement ConnectFilterResetSelection;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"15 D\"]/following-sibling::android.widget.Button[1]")
    private WebElement connectFilter15D;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"60 D\"]/following-sibling::android.widget.Button[1]")
    private WebElement connectFilter60D;

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with (@text, \"Untouched\")]")
    private WebElement connectUntouchedFilterText;

    @AndroidFindBy(xpath ="//android.widget.Button[starts-with (@text, \"15 D\")]")
    private WebElement connect15DFilterText;

    @AndroidFindBy(xpath ="//android.widget.Button[starts-with (@text, \"60 D\")]")
    private WebElement connect60DFilterText;

    //BL Active Section

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text, \"BL Active\")]")
    private WebElement blActiveButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Low\"]/following-sibling::android.widget.Button[1]")
    private WebElement lowFilter;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Medium\"]/following-sibling::android.widget.Button[1]")
    private WebElement mediumFilter;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"High\"]/following-sibling::android.widget.Button[1]")
    private WebElement highFilter;

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with(@text, \"Low\")]")
    private WebElement LowFilterIsSelected;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View[1]/android.view.View[4]")
    private WebElement BLActiveFilterResetSelection;

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with(@text, \"Medium\")]")
    private WebElement MediumFilterIsSelected;

    @AndroidFindBy(xpath = "//android.widget.Button[starts-with(@text, \"High\")]")
    private WebElement HighFilterIsSelected;

    //Notification Section

    @AndroidFindBy(id = "com.telemerp:id/img_bell_notify")
    private WebElement notificationButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"rectangle\" and @text=\"Hotlead\"]")
    private WebElement hotLeadButtonOnNotificationScreen;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"rectangle\" and @text=\"Incoming\"]")
    private WebElement incomingButtonOnNotificationScreen;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Today\"]")
    private WebElement todayNotifications;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Older\"]")
    private WebElement olderNotifications;

    //Menu Section

    @AndroidFindBy(id = "com.telemerp:id/img_menu")
    private WebElement menuButton;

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

    //Employee Dropdown

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"react-select-2-placeholder\"]")
    private WebElement dropdownMenuEmployee;

    @AndroidFindBy(xpath = "//android.widget.ListView[@resource-id='react-select-2-listbox']/android.view.View")
    private List<WebElement> employeeList;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"react-select-2-placeholder\"]")
    private WebElement selectedEmployee;

    //DropDown Company List Selection on Home Page

    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View[2]/android.view.View[2]")
    private WebElement ClickOnEmployeeDropdownButton;

    @AndroidFindBy(xpath = "//android.widget.ListView[@resource-id=\"react-select-2-listbox\"]")
    private List<WebElement> EmployeeListOnHomePage;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"react-select-2-option-2\"]")
    private WebElement SelectEmployeeFromDropDownList;


    // Constructor to initialize the page elements
    public HomePage(AndroidDriver driver) {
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

    private boolean MultipleElementsVisible(List<WebElement> elements) {
        for (WebElement element : elements) {
            if (!isElementVisible(element)) {
                throw new RuntimeException("One or more elements are not visible");
            }
        }
        return true;
    }

    // Methods to interact with Hot Leads section

    public boolean VisibilityOfHotLeadsButton() {
        if (hotLeadsButton == null) {
            throw new RuntimeException("Hot Leads Button is not initialized");
        }
        return isElementVisible(hotLeadsButton);
    }

    public void ClickOnHotLeadsButton() {
        if (!VisibilityOfHotLeadsButton()) {
            throw new RuntimeException("Hot Leads Button is not visible");
        }
        isElementClickable(hotLeadsButton);
    }
    public boolean VisibilityOfHotLeadsFilters() {
        return isElementVisible(untouchedFilter) && isElementVisible(notTalkedFilter);
    }
    public void clickOnUntouchedFilter() {
        if (!isElementVisible(untouchedFilter)) {
            throw new RuntimeException("Untouched Filter is not visible");
        }
        isElementClickable(untouchedFilter);
    }
    public void clickOnNotTalkedFilter() {
        if (!isElementVisible(notTalkedFilter)) {
            throw new RuntimeException("Not Talked Filter is not visible");
        }
        isElementClickable(notTalkedFilter);
    }
    public boolean isUntouchedFilterTextVisible() {
        if (untouchedFilterText == null) {
            throw new RuntimeException("Untouched Filter Text is not initialized");
        }
        return isElementVisible(untouchedFilterText);
    }
    public boolean isNotTalkedFilterTextVisible() {
        if (notTalkedFilterText == null) {
            throw new RuntimeException("Not Talked Filter Text is not initialized");
        }
        return isElementVisible(notTalkedFilterText);
    }

    // Methods to interact with NACH section

    public boolean VisibilityOfNachButton() {
        if (nachButton == null) {
            throw new RuntimeException("NACH Button is not initialized");
        }
        return isElementVisible(nachButton);
    }
    public void ClickOnNachButton() {
        if (!VisibilityOfNachButton()) {
            throw new RuntimeException("NACH Button is not visible");
        }
        isElementClickable(nachButton);
    }
    public boolean VisibilityOfNachFilters() {
        return isElementVisible(nachFilter05) && isElementVisible(nachFilter10) &&
                isElementVisible(nachFilter15) && isElementVisible(nachFilter20) &&
                isElementVisible(nachFilter25) && isElementVisible(nachFilter30);
    }
    public void clickOnNACH05Button() {
        if (!isElementVisible(nachFilter05)) {
            throw new RuntimeException("NACH Button is not visible");
        }
        isElementClickable(nachFilter05);
    }

    public void ClickOnNACH10Button() {
        if (!isElementVisible(nachFilter10)) {
            throw new RuntimeException("NACH 10 Button is not visible");
        }
        isElementClickable(nachFilter10);
    }
    public void ClickOnNACH15Button() {
        if (!isElementVisible(nachFilter15)) {
            throw new RuntimeException("NACH 15 Button is not visible");
        }
        isElementClickable(nachFilter15);
    }
    public void ClickOnNACH20Button() {
        if (!isElementVisible(nachFilter20)) {
            throw new RuntimeException("NACH 20 Button is not visible");
        }
        isElementClickable(nachFilter20);
    }
    public void ClickOnNACH25Button() {
        if (!isElementVisible(nachFilter25)) {
            throw new RuntimeException("NACH 25 Button is not visible");
        }
        isElementClickable(nachFilter25);
    }
    public void ClickOnNACH30Button() {
        if (!isElementVisible(nachFilter30)) {
            throw new RuntimeException("NACH 30 Button is not visible");
        }
        isElementClickable(nachFilter30);
    }
    public boolean isZero5TextAfterSelectionInNACHVisible() {
        if (zero5TextAfterSelectionInNACH == null) {
            throw new RuntimeException("Zero 5 Text After Selection in NACH is not initialized");
        }
        return isElementVisible(zero5TextAfterSelectionInNACH);
    }
    public boolean isTenthTextAfterSelectionInNACHVisible() {
        if (TenthTextAfterSelectionInNACH == null) {
            throw new RuntimeException("Tenth Text After Selection in NACH is not initialized");
        }
        return isElementVisible(TenthTextAfterSelectionInNACH);
    }
    public boolean isFifteenTextAfterSelectionInNACHVisible() {
        if (FifteenTextAfterSelectionInNACH == null) {
            throw new RuntimeException("Fifteen Text After Selection in NACH is not initialized");
        }
        return isElementVisible(FifteenTextAfterSelectionInNACH);
    }
    public boolean isTwentyTextAfterSelectionInNACHVisible() {
        if (TwentyTextAfterSelectionInNACH == null) {
            throw new RuntimeException("Twenty Text After Selection in NACH is not initialized");
        }
        return isElementVisible(TwentyTextAfterSelectionInNACH);
    }
    public boolean isTwentyFiveTextAfterSelectionInNACHVisible() {
        if (TwentyFiveTextAfterSelectionInNACH == null) {
            throw new RuntimeException("Twenty Five Text After Selection in NACH is not initialized");
        }
        return isElementVisible(TwentyFiveTextAfterSelectionInNACH);
    }
    public boolean isThirtyTextAfterSelectionInNACHVisible() {
        if (ThirtyTextAfterSelectionInNACH == null) {
            throw new RuntimeException("Thirty Text After Selection in NACH is not initialized");
        }
        return isElementVisible(ThirtyTextAfterSelectionInNACH);
    }

    // Methods to interact with Connect section

    public boolean VisibilityOfConnectButton() {
        if (connectButton == null) {
            throw new RuntimeException("Connect Button is not initialized");
        }
        return isElementVisible(connectButton);
    }
    public void ClickOnConnectButton() {
        if (!VisibilityOfConnectButton()) {
            throw new RuntimeException("Connect Button is not visible");
        }
        isElementClickable(connectButton);
    }
    public boolean VisibilityOfConnectFilters() {
        return isElementVisible(untouchedFilter) && isElementVisible(connectFilter15D) && isElementVisible(connectFilter60D);
    }
    public void clickOnConnectUntouchedFilter() {
        if (!isElementVisible(connectUntouchedFilter)) {
            throw new RuntimeException("Connect Untouched Filter is not visible");
        }
        isElementClickable(connectUntouchedFilter);
    }
    public void clickOnConnect15DFilter() {
        if (!isElementVisible(connectFilter15D)) {
            throw new RuntimeException("Connect 15D Filter is not visible");
        }
        isElementClickable(connectFilter15D);
    }
    public void clickOnConnect60DFilter() {
        if (!isElementVisible(connectFilter60D)) {
            throw new RuntimeException("Connect 60D Filter is not visible");
        }
        isElementClickable(connectFilter60D);
    }
    public boolean isConnectUntouchedFilterTextVisible() {
        if (connectUntouchedFilterText == null) {
            throw new RuntimeException("Connect Untouched Filter Text is not initialized");
        }
        return isElementVisible(connectUntouchedFilterText);
    }
    public boolean isConnect15DFilterTextVisible() {
        if (connect15DFilterText == null) {
            throw new RuntimeException("Connect 15D Filter Text is not initialized");
        }
        return isElementVisible(connect15DFilterText);
    }
    public boolean isConnect60DFilterTextVisible() {
        if (connect60DFilterText == null) {
            throw new RuntimeException("Connect 60D Filter Text is not initialized");
        }
        return isElementVisible(connect60DFilterText);
    }

    // Methods to interact with BL Active section

    public boolean VisibilityOfBLActiveButton() {
        if (blActiveButton == null) {
            throw new RuntimeException("BL Active Button is not initialized");
        }
        return isElementVisible(blActiveButton);
    }
    public void ClickOnBLActiveButton() {
        if (!VisibilityOfBLActiveButton()) {
            throw new RuntimeException("BL Active Button is not visible");
        }
        isElementClickable(blActiveButton);
    }
    public boolean VisibilityOfBLActiveFilters() {
        return isElementVisible(lowFilter) && isElementVisible(mediumFilter) && isElementVisible(highFilter);
    }
    public void ClickOnBLActiveLowFilter() {
        if (!isElementVisible(lowFilter)) {
            throw new RuntimeException("Low Filter is not visible");
        }
        isElementClickable(lowFilter);
    }
    public void ClickOnBLActiveMediumFilter() {
        if (!isElementVisible(mediumFilter)) {
            throw new RuntimeException("Medium Filter is not visible");
        }
        isElementClickable(mediumFilter);
    }
    public void ClickOnBLActiveHighFilter() {
        if (!isElementVisible(highFilter)) {
            throw new RuntimeException("High Filter is not visible");
        }
        isElementClickable(highFilter);
    }
    public boolean isBLActiveLowFilterVisible() {
        if (lowFilter == null) {
            throw new RuntimeException("Low Filter is not initialized");
        }
        return isElementVisible(LowFilterIsSelected);
    }
    public boolean isBLActiveMediumFilterVisible() {
        if (mediumFilter == null) {
            throw new RuntimeException("Medium Filter is not initialized");
        }
        return isElementVisible(MediumFilterIsSelected);
    }
    public boolean isBLActiveHighFilterVisible() {
        if (highFilter == null) {
            throw new RuntimeException("High Filter is not initialized");
        }
        return isElementVisible(HighFilterIsSelected);
    }

    // Methods to interact with Notification section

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

    // Methods to interact with Menu section

    public void clickOnMenuButton() {
        if (!isElementVisible(menuButton)) {
            throw new RuntimeException("Menu button is not visible");
        }
        isElementClickable(menuButton);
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

    // Methods to interact with Employee Dropdown

    public void printlist(){
        for (WebElement employee : employeeList) {
            String name = employee.getText().trim();
            if (!name.isEmpty()) {
                System.out.println(name);
            }
        }
    }

    public int count_of_companies_assigned_to_me(){
        return get_companies_name_assigned_to_me().size();
    }

    public void clickOnEmployeeDropDownAndSelectEmployee(String employeeName) {
        try {
            dropdownMenuEmployee.click();
            if (employeeList.isEmpty()) {
                throw new RuntimeException("Dropdown is empty. No employees available.");
            }
            boolean found = false;
            for (WebElement employee : employeeList) {
                if (employee.getText().equalsIgnoreCase(employeeName)) {
                    employee.click();
                    found = true;
                    break;
                }
            }
            if (!found) {
                throw new RuntimeException("Employee " + employeeName + " not found in dropdown");
            }
        } catch (TimeoutException e) {
            throw new RuntimeException("Employee dropdown not found or not clickable: " + e.getMessage());
        }
    }

    public boolean employeeSelectedFromTheDropdown(String employeeName) {
        try {
            for (WebElement employee : EmployeeListOnHomePage) {
                if (employee.getText().equalsIgnoreCase(employeeName)) {
                    return true; // Employee is selected
                }
            }
            return false; // Employee not found in the list
        } catch (Exception e) {
            throw new RuntimeException("Error while checking selected employee: " + e.getMessage());
        }
    }

    private List<String> lastVisibleCompanies;


    public List<String> get_companies_name_assigned_to_me() {
        Set<String> allCompanies = new LinkedHashSet<>();
        int noChangeRounds = 0;

        try {
            while (true) {
                List<WebElement> visibleElements = driver.findElements(
                        By.xpath("//android.view.View[@resource-id='root']/android.view.View/android.widget.Button")
                );
                List<String> currentVisibleCompanies = new ArrayList<>();
                boolean newDataAdded = false;
                for (WebElement company : visibleElements) {
                    try {
                        String name = company.getText().trim();
                        if (!name.isEmpty()) {
                            currentVisibleCompanies.add(name);
                            if (allCompanies.add(name)) {
                                newDataAdded = true;
                                System.out.println(" New company: " + name);
                            } else {
                                System.out.println(" Duplicate company: " + name);
                            }
                        } else {
                            System.out.println(" Empty company name encountered.");
                        }
                    } catch (StaleElementReferenceException e) {
                        visibleElements = driver.findElements(
                                By.xpath("//android.view.View[@resource-id='root']/android.view.View/android.widget.Button")
                        );
                        System.out.println(" Stale element encountered. Refetched elements.");
                    }
                }
                System.out.println(" Total unique companies: " + allCompanies.size());
                if (!currentVisibleCompanies.equals(lastVisibleCompanies)) {
                    noChangeRounds = 0;
                } else {
                    noChangeRounds++;
                    System.out.println(" Visible list unchanged. Round: " + noChangeRounds);
                }
                if (noChangeRounds >= 1) {
                    System.out.println(" Scrolling ended. Final company count: " + allCompanies.size());
                    break;
                }
                lastVisibleCompanies = currentVisibleCompanies;
                utilities.scrollDownToBottom(driver, 0.3);
                java.util.concurrent.TimeUnit.SECONDS.sleep(3);
            }
        } catch (Exception e) {
            System.out.println(" Error while scrolling: " + e.getMessage());
        }
        System.out.println("Final list of companies:");
        for (String company : allCompanies) {
            System.out.println(company);
        }
        return new ArrayList<>(allCompanies);
    }


    public void clickOnDropDownMenu(){
        isElementClickable(dropdownMenuEmployee);
    }

    public boolean visibilityOfEmployeeList(){
        return MultipleElementsVisible(employeeList);
    }

    public void clickCompanyTile(){
        if (employeeList.isEmpty()) {
            throw new RuntimeException("No companies available to click");
        }
        try {
            for (WebElement company : employeeList) {
                if (isElementVisible(company)) {
                    isElementClickable(company);
                    System.out.println("Clicked on company: " + company.getText());
                    break; // Click the first visible company
                }
            }
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }

    }
    public void clickOnCompanyName(String targetText) {
        boolean isFound = false;
        int maxScroll = 10;

        for (int i = 0; i < maxScroll; i++) {
            List<WebElement> visibleElements = driver.findElements(
                    By.xpath("//android.view.View[@resource-id='root']/android.view.View/android.widget.Button")
            );
            for (WebElement el : visibleElements) {
                if (el.getText().contains(targetText)) {
                    el.click();
                    isFound = true;
                    return;
                }
            }
            utilities.scrollDownToBottom(driver, 0.3);
        }
        System.out.println("Element with text '" + targetText + "' not found after scrolling.");
    }

    public boolean IsCompanyNameAfterClickingOnCompanyNameVisible(String companyName) {
		try {
			WebElement companyElement = driver.findElement(
					By.xpath("//android.widget.TextView[contains(@text, '" + companyName + "')]")
			);
			return isElementVisible(companyElement);
		} catch (NoSuchElementException e) {
			System.out.println("Company name '" + companyName + "' not found.");
			return false;
		}
	}

    public void resetFilterSectionOfNACH(){
        FilterSectionTitle.click();
    }

    public void resetFilterSectionOfHotLead(){
        HotLeadFilterResetSelection.click();
    }

    public void resetFilterSectionOfConnect(){
        ConnectFilterResetSelection.click();
    }

    public void resetFilterSectionOfBLActive(){
        BLActiveFilterResetSelection.click();
    }

    public void clickOnEmployeeDropdownButton() {
        isElementClickable(ClickOnEmployeeDropdownButton);
    }
    public void selectEmployeeFromDropDownList() {
        isElementClickable(SelectEmployeeFromDropDownList);
    }
}
