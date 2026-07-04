# Playwright System Test Framework (Java)

This project is a lightweight **UI system testing framework** built using **Java, Playwright, and JUnit 5**, following the **Page Object Model (POM)** design pattern. It provides a structured and reusable approach for browser-based automated testing.

---

## 🚀 Overview

The framework simplifies UI automation by centralizing:

- Browser lifecycle management
- Page object initialization
- Test setup and teardown
- Shared navigation and page utilities

It ensures tests are **clean, isolated, and maintainable**.

---

## 🧱 Core Components

### 🧭 PlaywrightManager
Manages the full Playwright lifecycle.

- Starts Playwright and launches Chromium browser (non-headless by default)
- Creates a `BrowserContext` and `Page`
- Provides access to active `Page` and `BrowserContext`
- Ensures proper cleanup of all resources

---

### 🏗 PageFactory
Central hub for all Page Objects.

- Initializes all page objects using a shared Playwright `Page`
- Ensures consistent browser session across all pages
- Simplifies page object access inside tests

---

### 📄 BasePage
Abstract parent class for all page objects.

- Holds shared Playwright `Page`
- Provides common actions like `navigate(String url)`
- Enforces consistent structure for all page objects

---

### 🧪 BaseTest
JUnit 5 test foundation class.

- Sets up Playwright before each test
- Initializes `PageFactory` and shared `Page`
- Tears down browser resources after each test
- Removes boilerplate from test classes

---

## 📐 Architecture Pattern

This framework follows the **Page Object Model (POM)**:

```text
BaseTest
   └── PlaywrightManager
           └── PageFactory
                   ├── HomePage
                   └── ResultPage
                           ↑
                      BasePage
```

---

## ⚙️ Test Execution Flow

- BaseTest.setUp() runs before each test
- PlaywrightManager starts browser, context, and page
- PageFactory initializes page objects
- Test executes using page objects
- BaseTest.tearDown() closes all resources

---

## 📦 Example Usage

```java
public class HomePageTest extends BaseTest {

    @Test
    void searchTest() {
        pages.homePage.navigate("https://example.com");
        pages.homePage.search("Playwright");
    }
}
```

---

## 🧹 Benefits

- Reduces duplicated setup/teardown code
- Improves test readability and maintainability
- Ensures isolated browser sessions per test
- Encourages separation of test logic and page logic

---

## 🛠 Technologies

- Java
- Playwright
- JUnit 5

---

## 📁 Project Structure (Recommended)

```text
src
 └── test
      └── java
           └── practice
                └── system_tests
                     ├── BaseTest.java
                     ├── BasePage.java
                     ├── PlaywrightManager.java
                     ├── PageFactory.java
                     └── page_objects
                          ├── HomePage.java
                          └── ResultPage.java
```

---

## 🧼 Notes

- Each test runs in a fresh browser context for isolation
- Page objects share a single Playwright Page per test
- The framework is designed for easy extension (add new pages in page_objects)  