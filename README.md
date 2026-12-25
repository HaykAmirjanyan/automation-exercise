# Automation Exercise UI Tests

Selenium WebDriver framework in Java for <https://automationexercise.com>, using the
Page Object Model with Selenium `PageFactory`. It automates
[Test Case 1: Register User](https://automationexercise.com/test_cases).

## Stack

Java 17+, Selenium 4.55, TestNG 7.13, Maven (through the included wrapper).

## Prerequisites

- JDK 17 or newer, with `JAVA_HOME` set
- Chrome and/or Firefox. Drivers are downloaded automatically by Selenium Manager.
- Safari: macOS only. Run `safaridriver --enable` once.

## Run

On Windows (PowerShell) use `.\mvnw.cmd`; on macOS/Linux use `./mvnw`.

```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-21"

.\mvnw.cmd test                                   # Chrome
.\mvnw.cmd test "-Dbrowser=firefox"               # Firefox
.\mvnw.cmd test "-Dbrowser=safari"                # Safari (macOS)
.\mvnw.cmd test "-Dheadless=true"                 # no browser window (not Safari)
.\mvnw.cmd test "-DsuiteFile=src/test/resources/testng-crossbrowser.xml"   # all, in parallel
```

Safari tests are reported as **skipped** on Windows and Linux.

In IntelliJ IDEA: right-click `pom.xml` and choose **Add as Maven Project**, then run
`RegisterUserTest` or either suite file.

## Structure

```
src/main/java/com/automationexercise
  config/   ConfigReader
  driver/   BrowserType, DriverFactory, DriverManager (one driver per thread)
  model/    User
  pages/    BasePage (PageFactory) and one class per page
  utils/    ElementActions, ScreenshotUtils, TestDataGenerator
src/test/java/com/automationexercise
  base/       BaseTest (browser setup and teardown)
  listeners/  TestListener (screenshot on failure)
  tests/      RegisterUserTest
src/test/resources
  config.properties, testng.xml, testng-crossbrowser.xml
```

## Configuration

Edit `config.properties`, or override any key with `-Dkey=value`:
`baseUrl`, `browser`, `headless`, `timeoutSeconds`.
A `browser` parameter in a TestNG suite file takes precedence.

## Reports

- TestNG/Surefire reports: `target/surefire-reports`
- Failure screenshots: `target/screenshots`

## Adding a test

1. Create a page class extending `BasePage`, with `@FindBy` fields.
2. Keep locators and interactions in the page, and assertions in the test.
3. Create a test class in `tests` extending `BaseTest`.

## Notes

- The site shows Google ads that can cover elements (`#google_vignette`). Chrome and Firefox
  block the ad hosts; Safari cannot, so it may be less stable.
- Each run registers a unique user and deletes it at the end. A failed run can leave that
  test account behind.
