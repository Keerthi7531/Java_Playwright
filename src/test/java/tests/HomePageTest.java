package tests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {


    @Test
    public void verify_HeaderSection() {
        homePage.Verify_logo();
        String title = page.title();
        System.out.println("Homepage title is = " + title);

        homePage.verify_nav_bar();
    }
    @Test(enabled = true)
    public void title_verify_test() {
        String pageTitle = page.title();
        System.out.println("Page Title: " + pageTitle);
        Assert.assertTrue(pageTitle.contains("Transform Your Life with Smart Wearables - Wearables"),
                "Page title does not match expected. Actual: " + pageTitle);
        boolean productVisible = homePage.title_verify();
        Assert.assertTrue(productVisible, "Product link 'Aipower Wearbuds W20 Lite' is not visible on the homepage!");
    }

    @Test(enabled = false)
    public void Product_Search() {
        try {
            homePage.product_search();

            Locator smartwatch = page.locator("text=Withings SCAN Smart Watch");
            smartwatch.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

            System.out.println("Product found: Withings SCAN Smart Watch");
            Assert.assertTrue(smartwatch.isVisible(), "Smartwatch is not visible on the page.");

        } catch (PlaywrightException e) {
            System.out.println("Product not found in the search result page");
            Assert.fail("Product search failed", e);
        }
    }


}
