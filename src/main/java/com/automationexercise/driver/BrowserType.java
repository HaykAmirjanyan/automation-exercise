package com.automationexercise.driver;

import java.util.Locale;

public enum BrowserType {
    CHROME,
    FIREFOX,
    SAFARI;

    public static BrowserType from(String name) {
        try {
            return valueOf(name.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Unsupported browser '" + name + "'. Use chrome, firefox or safari.", e);
        }
    }

    /** Safari's driver ships only with macOS. */
    public boolean isSupportedOnThisOs() {
        return this != SAFARI || System.getProperty("os.name").toLowerCase(Locale.ROOT).contains("mac");
    }
}
