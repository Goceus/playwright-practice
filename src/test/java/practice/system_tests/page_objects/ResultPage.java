package practice.system_tests.page_objects;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import lombok.Getter;
import practice.system_tests.BasePage;

public class ResultPage extends BasePage {

    Page page;

    @Getter
    Locator headerResults;

    public ResultPage(Page page){
        super(page);
        this.page=page;

        this.headerResults =page.locator("//h2[text()='Results']");
    }
}
