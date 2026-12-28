package com.automationexercise.driver;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.List;
import java.util.stream.Collectors;

/** Builds a configured WebDriver. Selenium Manager downloads chromedriver/geckodriver automatically. */
public final class DriverFactory {

    /** Ad and consent hosts that cover the page (e.g. the #google_vignette overlay). */
    private static final List<String> AD_HOSTS = List.of(
            "pagead2.googlesyndication.com",
            "tpc.googlesyndication.com",
            "googleads.g.doubleclick.net",
            "securepubads.g.doubleclick.net",
            "fundingchoicesmessages.google.com",
            "adservice.google.com",
            "www.googleadservices.com",
            "ep1.adtrafficquality.google",
            "ep2.adtrafficquality.google");

    private static final Dimension HEADLESS_SIZE = new Dimension(1920, 1080);

    private DriverFactory() {
    }

    public static WebDriver create(BrowserType browser, boolean headless) {
        WebDriver driver = switch (browser) {
            case CHROME -> new ChromeDriver(chromeOptions(headless));
            case FIREFOX -> new FirefoxDriver(firefoxOptions(headless));
        };
        if (headless) {
            driver.manage().window().setSize(HEADLESS_SIZE);
        } else {
            driver.manage().window().maximize();
        }
        return driver;
    }

    private static ChromeOptions chromeOptions(boolean headless) {
        ChromeOptions options = new ChromeOptions();
        String rules = AD_HOSTS.stream()
                .map(host -> "MAP " + host + " 127.0.0.1")
                .collect(Collectors.joining(", "));
        options.addArguments("--host-resolver-rules=" + rules, "--disable-notifications");
        if (headless) {
            options.addArguments("--headless=new");
        }
        return options;
    }

    private static FirefoxOptions firefoxOptions(boolean headless) {
        FirefoxOptions options = new FirefoxOptions();
        options.addPreference("network.dns.localDomains", String.join(",", AD_HOSTS));
        options.addPreference("dom.webnotifications.enabled", false);
        if (headless) {
            options.addArguments("-headless");
        }
        return options;
    }
}
