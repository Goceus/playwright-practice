package practice.system_tests.page_objects;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import lombok.Getter;
import practice.system_tests.BasePage;

public class HomePage extends BasePage {

    Page page;

    @Getter
    Locator header;

    @Getter
    Locator searchInput;

    public HomePage(Page page) {
        super(page);
        this.page=page;
        this.header = page.locator("//*[@id='navbar-main']");
        this.searchInput = page.locator("//*[@id='twotabsearchtextbox']");
    }
}
