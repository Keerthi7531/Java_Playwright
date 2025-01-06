package Pages;

import static Locators.HomePageLocators.*;
import static Locators.ProductPageLocators.home_page_logo;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class Home_Page {
    private Page page = null;

    public Home_Page(Page page) {
        this.page = page;
    }

    public void click_profile_menu() {
        page.locator(Signin_menu).click();
    }

    public void click_createaccount_link() {
        page.locator(createacc_link).first().click();
    }

    public void Verify_logo() {
        page.locator(logo_img).isVisible();
    }

    public void verify_nav_bar() {
        page.locator(discover_nav).isVisible();
        page.locator(designerstraps_nav).isVisible();
        page.locator(apple_nav).isVisible();
        page.locator(sports_nav).isVisible();
        page.locator(news_nav).isVisible();
        page.locator(reviews_nav).isVisible();
        page.locator(guides_nav).isVisible();
    }

    public String doSearch(String searchInput) {
        page.locator(search_field).click();
        page.locator(search_field).fill(searchInput);
        page.locator(searchfield_submit).click();
        String searchurl = page.url();
        return searchurl;
    }

    public Boolean click_AdverticeWithUs() {
        Boolean adv = page.locator(adverticewithus).isVisible();
        return adv;
    }

    public boolean title_verify() {
        boolean product = page.locator(home_page_title).isVisible();
        return product;
    }

    public void product_search() {
        Locator search = page.locator(search_field);
        search.fill("Smart watches");
        search.press("Enter");
    }

}
