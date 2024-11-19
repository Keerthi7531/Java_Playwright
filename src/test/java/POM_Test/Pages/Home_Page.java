package POM_Test.Pages;

import POM.Utils.Base_class;
import POM.Locators.Homepage_Locators;
import com.microsoft.playwright.Locator;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Home_Page extends Base_class {

    public static void click_profile_menu() {
        page.locator(Homepage_Locators.Signin_menu).click();
    }

    public static void click_createaccount_link() {
        page.locator(Homepage_Locators.createacc_link).first().click();
    }

    @Test
    public static void Verify_logo() {
        page.locator(Homepage_Locators.logo_img).isVisible();
    }

    @Test
    public static void verify_nav_bar() {
        page.locator(Homepage_Locators.discover_nav).isVisible();
        page.locator(Homepage_Locators.designerstraps_nav).isVisible();
        page.locator(Homepage_Locators.apple_nav).isVisible();
        page.locator(Homepage_Locators.sports_nav).isVisible();
        page.locator(Homepage_Locators.news_nav).isVisible();
        page.locator(Homepage_Locators.reviews_nav).isVisible();
        page.locator(Homepage_Locators.guides_nav).isVisible();
    }

    @Test
    public static void verify_search_field(String searchInput) {
//        page.locator(Homepage_Locators.search_icon).click();
        page.locator(Homepage_Locators.search_field).click();
        page.locator(Homepage_Locators.search_field).fill(searchInput);
        page.locator(Homepage_Locators.searchfield_submit).click();
//        assertThat(page.locator(Homepage_Locators.search_result)).hasText("Search results for ");
        page.locator(Homepage_Locators.search_result).isVisible();
    }


}
