# Automation Exercise UI Tests

Selenium WebDriver framework in Java for <https://automationexercise.com>, using the
Page Object Model with Selenium `PageFactory`. It automates these
[test cases](https://automationexercise.com/test_cases):

| # | Test case | Test class |
|---|-----------|------------|
| 1 | Register User | `RegisterUserTest` |
| 9 | Search Product | `SearchProductTest` |
| 16 | Place Order: Login before Checkout | `PlaceOrderTest` |
| 25 | Scroll Up using 'Arrow' button and Scroll Down | `ScrollTest` |

## Stack

Java 17+, Selenium 4.55, TestNG 7.13, Allure 3.2, Maven (through the included wrapper).

## Prerequisites

- JDK 17 or newer, with `JAVA_HOME` set. Maven is downloaded by the wrapper on first run.
- Chrome and/or Firefox. Drivers are downloaded automatically by Selenium Manager.

## Run

On Windows (PowerShell) use `.\mvnw.cmd`; on macOS/Linux use `./mvnw`.

```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-21"

./mvnw test                                   # Chrome
./mvnw test "-Dbrowser=firefox"               # Firefox
./mvnw test "-Dheadless=true"                 # no browser window
./mvnw test "-DsuiteFile=src/test/resources/testng-crossbrowser.xml"   # Chrome and Firefox in parallel
./mvnw test "-Dparallel.mode=methods" "-Dthread.count=3"              # 3 tests at once (any number)
```

In IntelliJ IDEA: right-click `pom.xml` and choose **Add as Maven Project**, then run
any test class or either suite file.

## Structure

```
src/main/java/com/automationexercise
  api/      ApiClient (test data setup and cleanup through the site's API)
  config/   ConfigReader
  constants/  texts shown by the site, one class per screen
  driver/   BrowserType, DriverFactory, DriverManager (one driver per thread)
  model/    User, CartItem, PaymentCard
  pages/    BasePage (PageFactory) and one class per page
    components/  Header, Footer, CartTable (parts shared by several pages)
  utils/    ElementActions (all waits), AdBlocker, ScreenshotUtils, TestDataGenerator
src/test/java/com/automationexercise
  base/       BaseTest (browser lifecycle, account cleanup, shared steps)
  listeners/  TestListener (failure evidence and report environment)
  tests/      one class per feature
src/test/resources
  config.properties, allure.properties, testng.xml, testng-crossbrowser.xml
```

## Design

- **Pages** own locators and interactions; **tests** own assertions. Actions that navigate
  return the next page object.
- **Waits** are explicit and live in `ElementActions`. There are no `Thread.sleep` calls or
  implicit waits.
- **Independent tests**: each creates its own data and can run alone or in parallel. Test Case 16
  registers its user through the API, since registration through the UI is Test Case 1's job.
- **Test Case 9** compares the results with the site's search API, because the site also matches
  on category and a product name alone does not show whether it is related.
- **Test Case 16** records the "order placed" message while the form submits, because the site
  leaves the page immediately afterwards.

## Configuration

Edit `config.properties`, or override any key with `-Dkey=value`:
`baseUrl`, `browser`, `headless`, `timeoutSeconds`.
A `browser` parameter in a TestNG suite file takes precedence.

## Reports

### Allure

```bash
./mvnw clean test          # writes raw results to target/allure-results
./mvnw allure:report       # builds target/site/allure-maven-plugin/index.html
./mvnw allure:serve        # or: builds a temporary report and opens it in the browser
```

Run `allure:report` or `allure:serve` also after failing tests. The first run downloads the report
generator. `index.html` is a single self-contained file, so it can be opened or shared directly.

The report shows each test's steps, the browser used in a suite run, the run environment, and for
failures a screenshot and the page URL. Use `clean` to avoid mixing results from earlier runs.

### Other

- TestNG/Surefire reports: `target/surefire-reports`
- Failure screenshots: `target/screenshots`

## Adding a test

1. Create a page class extending `BasePage`, with `@FindBy` fields. `header()` and `footer()`
   are already available on every page.
2. Keep locators and interactions in the page, and assertions in the test. Put texts you assert
   on in the screen's class in `constants`. Annotate actions with
   `@Step`, and hide or mask sensitive arguments with `@Param`.
3. Create a test class in `tests` extending `BaseTest` and start with `openHomePage()`.
4. Pass any account the test creates to `deleteAfterTest(user)`.

## Notes

- The site shows Google ads that can cover elements (`#google_vignette`). Chrome and Firefox
  block the ad hosts, and `AdBlocker` also hides ads inside the page in every browser.
- Browser windows are 1440x900.
- Tests run against the live public site, so an outage or a catalogue change can affect them.
- Accounts are unique per test and deleted afterwards, also when the test fails.
