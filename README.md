# Manage Selenium Driver For Multi Threads

Java Selenium automation project that demonstrates how to manage multiple WebDriver instances for parallel or multi-threaded test execution.

The project stores each browser driver in a shared map using a unique key, usually the current thread ID. Each test thread can then create, use, and close its own browser session without relying on one global driver instance.

## What This Project Covers

- Create Chrome, Chrome headless, or Firefox WebDriver sessions.
- Store WebDriver instances in a map by unique thread key.
- Reuse the correct driver instance inside page objects and Selenium actions.
- Close and remove drivers after each test.
- Use TestNG for test execution.
- Use WebDriverManager to download and configure browser drivers automatically.
- Use Allure TestNG dependency for test reporting support.

## Tech Stack

- Java
- Maven
- Selenium WebDriver
- TestNG
- WebDriverManager
- AssertJ
- Allure TestNG

## Project Structure

```text
src
├── main
│   └── java
│       ├── Actions
│       │   ├── BrowserActions.java
│       │   ├── ElementDto.java
│       │   └── SeleniumActions.java
│       └── pages
│           └── LevelestPage.java
└── test
    └── java
        └── tests
            └── TestingUsingMapsForThreads.java
```

## Main Classes

### `BrowserActions`

Handles browser creation and driver lifecycle.

It keeps WebDriver instances inside:

```java
public static Map<String, RemoteWebDriver> driverMap = new HashMap<>();
```

Each driver is linked to a unique key. In the test class, this key is created from the current thread ID:

```java
key = String.valueOf(Thread.currentThread().getId());
```

Supported browsers:

- `chrome`
- `chromeHeadless`
- `firefox`

### `SeleniumActions`

Provides reusable Selenium helper methods, including:

- navigating to a page
- clicking elements
- waiting for elements
- converting `ElementDto` objects into Selenium `By` locators
- waiting for page load completion after clicks and navigation

### `ElementDto`

Small data object used to describe an element selector and locator type.

If no locator type is passed, XPath is used by default.

### `LevelestPage`

Example page object that opens:

```text
https://www.levelset.com/
```

It initializes a browser driver using the provided thread key and performs a simple click action on the lien waiver management link.

### `TestingUsingMapsForThreads`

TestNG test class that shows the driver-per-thread flow:

1. Generate a unique key from the current thread ID.
2. Create the page object using that key.
3. Run the test action.
4. Close and remove the driver after the test.

## Prerequisites

Make sure these are installed:

- Java 25 or compatible JDK
- Maven
- Chrome browser
- Firefox browser, if running Firefox tests

WebDriverManager handles the browser driver binaries automatically, so you do not need to download ChromeDriver or GeckoDriver manually.

## How To Run

From the project root, install dependencies and run the tests:

```bash
mvn test
```

To run from IntelliJ IDEA:

1. Open the project as a Maven project.
2. Make sure the configured JDK matches the Maven compiler version.
3. Open `TestingUsingMapsForThreads.java`.
4. Run the TestNG test.

## Driver Management Flow

The driver lifecycle works like this:

```text
Test thread starts
        |
        v
Create unique key from Thread ID
        |
        v
BrowserActions creates WebDriver
        |
        v
Driver is stored in driverMap
        |
        v
Page object uses SeleniumActions with the same key
        |
        v
Test actions run on the correct driver
        |
        v
Driver is closed and removed from the map
```

## Example

```java
@BeforeTest
public void setUp() {
    key = String.valueOf(Thread.currentThread().getId());
    levelestPage = new LevelestPage(key);
}

@Test
public void valid_login() {
    levelestPage.clickbutton();
}

@AfterMethod
public void tearDown() {
    BrowserActions.closeDriverAndRemoveFromMap(key);
}
```

## Notes

- The current implementation uses a regular `HashMap` for driver storage. If tests are executed in true parallel mode, replacing it with `ConcurrentHashMap` would be safer.
- The sample page object currently opens a public external website, so test stability depends on that website being available and keeping the same page structure.
- Generated test output such as `target/` should not be committed.

## Repository

```text
https://github.com/YoustinaNagy/ManageSelenuimDriverForMultiThreads
```
