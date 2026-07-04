package practice.system_tests;

import com.microsoft.playwright.Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;


/***
 *BaseTest is an abstract test foundation class that standardizes setup and cleanup for Playwright-based system tests using JUnit 5.
 *
 * Key responsibilities:
 *
 * Initializes the PlaywrightManager before each test to start the browser session.
 * Creates and exposes a shared Playwright Page instance for test execution.
 * Instantiates the PageFactory, giving tests access to all page objects in a single entry point.
 * Ensures proper cleanup of browser resources after each test using tearDown().
 *
 * Lifecycle behavior:
 *
 * @BeforeEach setUp():
 * Starts Playwright and launches the browser.
 * Creates a fresh browser context and page.
 * Initializes page objects via PageFactory.
 * @AfterEach tearDown():
 * Closes the browser context, browser, and Playwright instance to prevent resource leaks.
 *
 * Purpose:
 *
 * This class removes repetitive boilerplate from individual test classes by centralizing browser setup and teardown logic. It ensures each test runs in a clean, isolated browser session with consistent access to page objects.
 */
public class BaseTest {

    protected PlaywrightManager playwrightManager;
    protected Page page;
    protected PageFactory pages;

    @BeforeEach
    void setUp() {
        playwrightManager = new PlaywrightManager();
        playwrightManager.start();

        page = playwrightManager.getPage();
        pages = new PageFactory(page);
    }

    @AfterEach
    void tearDown() {
        playwrightManager.stop();
    }
}