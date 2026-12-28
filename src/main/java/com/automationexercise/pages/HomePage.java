package com.automationexercise.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class HomePage extends BasePage {

    @FindBy(id = "slider")
    private WebElement slider;

    /** One heading per carousel slide; only the active slide is displayed. */
    @FindBy(css = "#slider-carousel .item h2")
    private List<WebElement> sliderTitle;

    @FindBy(id = "scrollUp")
    private WebElement scrollUpArrow;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @Step("Open {url}")
    public HomePage open(String url) {
        driver.get(url);
        return this;
    }

    @Step("Check that the home page is visible")
    public boolean isVisible() {
        return actions.waitForVisible(slider).isDisplayed();
    }

    @Step("Scroll to the bottom of the page")
    public HomePage scrollToBottom() {
        actions.scrollToBottom();
        return this;
    }

    @Step("Click the scroll up arrow")
    public HomePage clickScrollUpArrow() {
        actions.click(scrollUpArrow);
        return this;
    }

    @Step("Wait until the page is scrolled to the top")
    public void waitUntilScrolledToTop() {
        actions.waitUntil("page is scrolled to the top", actions::isAtTop);
    }

    /** Waits for a slide heading to be on screen and returns its text. */
    @Step("Read the hero heading on screen")
    public String visibleHeroHeading() {
        return actions.waitUntil("a hero heading is on screen", () -> sliderTitle.stream()
                .filter(heading -> heading.isDisplayed() && actions.isInViewport(heading))
                .map(heading -> heading.getText().trim())
                .filter(text -> !text.isEmpty())
                .findFirst()
                .orElse(null));
    }
}
