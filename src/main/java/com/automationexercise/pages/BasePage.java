package com.automationexercise.pages;

import com.automationexercise.config.ConfigReader;
import com.automationexercise.pages.components.Footer;
import com.automationexercise.pages.components.Header;
import com.automationexercise.utils.ElementActions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final ElementActions actions;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.actions = new ElementActions(driver, ConfigReader.timeout());
        PageFactory.initElements(driver, this);
    }

    public Header header() {
        return new Header(driver);
    }

    public Footer footer() {
        return new Footer(driver);
    }
}
