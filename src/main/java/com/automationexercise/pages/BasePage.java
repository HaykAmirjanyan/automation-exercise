package com.automationexercise.pages;

import com.automationexercise.config.ConfigReader;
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
}
