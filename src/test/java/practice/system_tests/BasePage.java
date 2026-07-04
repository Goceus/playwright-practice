package practice.system_tests;

import com.microsoft.playwright.Page;

/***
 * BasePage is an abstract foundation class for all Page Object Model (POM) classes in the Playwright test framework. It provides shared functionality and ensures consistent access to the underlying Playwright Page instance.
 *
 * Key responsibilities:
 *
 * Stores a protected Page instance shared by all derived page objects.
 * Provides a common constructor to enforce Page injection across all page objects.
 * Implements shared browser actions, such as navigate(String url), to reduce duplication.
 * Serves as a parent class for all specific page objects (e.g., HomePage, ResultPage).
 *
 * Purpose:
 *
 * This class establishes a consistent structure for page objects and centralizes reusable browser interactions. It helps keep page-specific classes focused on locators and behaviors while inheriting navigation and setup capabilities.
 */

public abstract class BasePage {

    protected final Page page;

    protected BasePage(Page page) {
        this.page = page;
    }

    public void navigate(String url) {
        page.navigate(url);
    }
}