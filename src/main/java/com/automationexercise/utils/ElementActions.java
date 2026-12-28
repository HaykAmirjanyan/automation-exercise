package com.automationexercise.utils;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.function.Supplier;

public class ElementActions {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public ElementActions(WebDriver driver, Duration timeout) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, timeout);
        this.wait.ignoring(StaleElementReferenceException.class);
    }

    public WebElement waitForVisible(WebElement element) {
        AdBlocker.apply(driver);
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public List<WebElement> waitForAllVisible(List<WebElement> elements) {
        return waitUntil("all elements are visible",
                () -> !elements.isEmpty() && elements.stream().allMatch(WebElement::isDisplayed) ? elements : null);
    }

    public void waitForInvisible(WebElement element) {
        wait.until(ExpectedConditions.invisibilityOf(element));
    }

    /** Waits until the condition returns something other than null or false. */
    public <T> T waitUntil(String description, Supplier<T> condition) {
        return wait.withMessage(description).until(ignored -> condition.get());
    }

    public void scrollToBottom() {
        javascript().executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    public boolean isAtTop() {
        return (Boolean) javascript().executeScript("return window.scrollY === 0;");
    }

    public boolean isInViewport(WebElement element) {
        return (Boolean) javascript().executeScript("""
                const box = arguments[0].getBoundingClientRect();
                return box.height > 0 && box.top >= 0 && box.bottom <= window.innerHeight;
                """, element);
    }

    public void click(WebElement element) {
        AdBlocker.apply(driver);
        wait.until(ExpectedConditions.elementToBeClickable(element));
        scrollIntoView(element);
        try {
            element.click();
        } catch (ElementClickInterceptedException e) {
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
