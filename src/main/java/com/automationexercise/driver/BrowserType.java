package com.automationexercise.driver;

import java.util.Locale;

public enum BrowserType {
    CHROME,
    FIREFOX;

    public static BrowserType from(String name) {
        try {
            return valueOf(name.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Unsupported browser '" + name + "'. Use chrome or firefox.", e);
        }
    }
}
