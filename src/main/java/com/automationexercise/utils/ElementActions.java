package com.automationexercise.utils;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/** Waiting wrappers around the element interactions used by page objects. */
public class ElementActions {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public ElementActions(WebDriver driver, Duration timeout) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, timeout);
    }

    public WebElement waitForVisible(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        scrollIntoView(element);
        try {
            element.click();
        } catch (ElementClickInterceptedException e) {
            // A banner is covering the element.
            javascript().executeScript("arguments[0].click();", element);
        }
    }

    public void type(WebElement element, String text) {
        waitForVisible(element).clear();
        element.sendKeys(text);
    }

    public void selectByValue(WebElement element, String value) {
        new Select(waitForVisible(element)).selectByValue(value);
    }

    public void selectByText(WebElement element, String text) {
        new Select(waitForVisible(element)).selectByVisibleText(text);
    }

    public String text(WebElement element) {
        return waitForVisible(element).getText().trim();
    }

    public String value(WebElement element) {
        return waitForVisible(element).getDomProperty("value");
    }

    private void scrollIntoView(WebElement element) {
        javascript().executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }

    private JavascriptExecutor javascript() {
        return (JavascriptExecutor) driver;
    }
}
