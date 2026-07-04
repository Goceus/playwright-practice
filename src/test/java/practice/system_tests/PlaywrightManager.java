package practice.system_tests;

import com.microsoft.playwright.*;

/***
 * PlaywrightManager is a simple lifecycle manager for Playwright-based UI automation tests. It centralizes the setup and teardown of Playwright resources to ensure consistent browser initialization and proper cleanup after test execution.
 *
 * Key responsibilities:
 *
 * Initializes the Playwright engine and launches a Chromium browser instance (non-headless mode by default).
 * Creates and manages a single BrowserContext and Page used for test execution.
 * Provides access to the active Page and BrowserContext for test classes.
 * Handles clean shutdown of all Playwright resources in the correct order (context → browser → Playwright).
 *
 * Purpose:
 *
 * This class acts as a lightweight test harness, ensuring that browser sessions are consistently created and safely disposed of, preventing resource leaks and reducing boilerplate in system/UI tests.
 */
public class PlaywrightManager {

    private Page page;
    private Browser browser;
    private Playwright playwright;
    private BrowserContext browserContext;

    public void start() {
        playwright = Playwright.create();

        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
        );

        browserContext = browser.newContext();
        page = browserContext.newPage();
    }

    public Page getPage() {
        return page;
    }

    public BrowserContext getBrowserContext() {
        return browserContext;
    }

    public void stop() {
        if (browserContext != null)
            browserContext.close();

        if (browser != null)
            browser.close();

        if (playwright != null)
            playwright.close();
    }
}