## ⚙️ Test Execution Flow

- BaseTest.setUp() runs before each test
- Config loads environment and properties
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
        pages.homePage.navigate(Config.get("baseUrl"));
        pages.homePage.search("Playwright");
    }
}
```

---

## 🧹 Benefits

- Reduces duplicated setup/teardown code
- Supports multiple environments (dev, qa, staging, prod)
- Improves test readability and maintainability
- Ensures isolated browser sessions per test
- Encourages separation of test logic and page logic

---

## 🛠 Technologies

- Java
- Playwright
- JUnit 5

---

## 📁 Project Structure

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
                     ├── Config.java
                     └── page_objects
                          ├── HomePage.java
                          └── ResultPage.java
```

---

## 🧼 Notes

- Each test runs in a fresh browser context for isolation
- Page objects share a single Playwright Page per test
- Configuration is environment-driven and centralized via `Config`
- The framework is designed for easy extension (add new pages in `page_objects`)