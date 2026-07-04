package practice.system_tests.amazon_tests;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import practice.system_tests.BaseTest;
import practice.system_tests.Config;

public class AmazonSearchTests extends BaseTest {

    private static final String AMAZON_HOME_PAGE_URL = Config.get("amazonUrl");

    @BeforeEach
    void amazonTestsSetUp(){
        pages.homePage.navigate(AMAZON_HOME_PAGE_URL);
    }

    @Test
    void successfulLandingOnAmazon(){
        assertThat(pages.homePage.getHeader()).isVisible();
    }

    @Test
    void successfulAmazonSearch(){
        pages.homePage.getSearchInput().fill("Bags");
        pages.homePage.getSearchInput().press("Enter");

        assertThat(pages.resultPage.getHeaderResults()).isVisible();

    }
}
