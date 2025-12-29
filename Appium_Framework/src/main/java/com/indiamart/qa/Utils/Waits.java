package com.indiamart.qa.Utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Waits {

    private final AndroidDriver driver;
    private static final int DEFAULT_TIMEOUT = 10;

    public Waits(AndroidDriver driver) {
        this.driver = driver;
    }

    private WebDriverWait getWait(int seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }

    private WebDriverWait getWait() {
        return new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
    }

    public WebElement waitForVisibility(By locator) {
        return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForVisibility(By locator, int timeout) {
        return getWait(timeout).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator) {
        return getWait().until(ExpectedConditions.elementToBeClickable(locator));
    }

    public WebElement waitForClickable(By locator, int timeout) {
        return getWait(timeout).until(ExpectedConditions.elementToBeClickable(locator));
    }

    public boolean waitForInvisibility(By locator) {
        return getWait().until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public boolean waitForInvisibility(By locator, int timeout) {
        return getWait(timeout).until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public WebElement waitForPresence(By locator) {
        return getWait().until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public List<WebElement> waitForPresenceOfAll(By locator) {
        return getWait().until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
    }

    public boolean waitForTextToBe(By locator, String text) {
        return getWait().until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    public boolean waitForAttributeContains(By locator, String attribute, String value) {
        return getWait().until(ExpectedConditions.attributeContains(locator, attribute, value));
    }

    public boolean waitUntilElementIsSelected(By locator) {
        return getWait().until(ExpectedConditions.elementToBeSelected(locator));
    }

    public void waitForPageToLoad() {
        getWait(20).until(driver ->
                ((JavascriptExecutor) driver).executeScript("return document.readyState")
                        .equals("complete")
        );
    }

    public boolean waitForElementCount(By locator, int expectedCount) {
        return getWait().until(driver -> driver.findElements(locator).size() == expectedCount);
    }

    public void waitForSeconds(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException ignored) {}
    }

    public WebElement retryFindElement(By locator, int attempts, int waitBetween) {
        WebElement element = null;

        for (int i = 1; i <= attempts; i++) {
            try {
                element = driver.findElement(locator);
                return element;
            } catch (Exception e) {
                waitForSeconds(waitBetween);
            }
        }
        throw new NoSuchElementException("Element not found after retries: " + locator);
    }
}
