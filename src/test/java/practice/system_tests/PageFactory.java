package practice.system_tests;

import com.microsoft.playwright.Page;
import practice.system_tests.page_objects.HomePage;
import practice.system_tests.page_objects.ResultPage;


/***
 * PageFactory is a simple helper class that initializes and provides access to all Page Object Model (POM) classes used in the Playwright test framework.
 *
 * Key responsibilities:
 *
 * Accepts a single Playwright Page instance as the shared browser page.
 * Instantiates all page objects used in the test suite (e.g., HomePage, ResultPage).
 * Ensures all page objects are tied to the same browser session for consistent test execution.
 * Acts as a centralized entry point for accessing page-level abstractions.
 *
 * Purpose:
 *
 * This class reduces duplication and simplifies test setup by grouping page object initialization in one place. It helps maintain a clean separation between test logic and page interaction logic while keeping all page objects synchronized to the same Playwright Page instance.
 */
public class PageFactory {

    public final HomePage homePage;
    public final ResultPage resultPage;

    PageFactory(Page page){
        homePage = new HomePage(page);
        resultPage = new ResultPage(page);
    }
}
