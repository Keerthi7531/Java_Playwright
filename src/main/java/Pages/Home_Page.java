package Pages;

import static Locators.HomePageLocators.*;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import playwrightFactory.PlaywrightFactory;

public class Home_Page extends PlaywrightFactory {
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
        page.locator(smartstyle_nav).isVisible();
        page.locator(gearup_nav).isVisible();
        page.locator(techessentials_nav).isVisible();
        page.locator(lifeoptimized_nav).isVisible();
        page.locator(playzone_nav).isVisible();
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

    public boolean accept_Cookies() {
        page.locator(accept_cookies).click();
        return true;
    }

    public boolean decline_Cookies() {
        page.locator(decline_cookies).click();
        return true;
    }

    public String view_Cookies_Privacy_Policy(String policy) {
        Page newPage = page.context().waitForPage(() -> {
            page.locator(cookies_privacypolicy).click();
        });

        newPage.navigate(policy);
        return newPage.locator(privacy_policy_heading).textContent();
    }

    public String view_Cookies_TermsAndPolicies(String termsurl) {
        Page newPage = page.context().waitForPage(() -> {
            page.locator(cookies_termsofservice).click();
        });

        newPage.navigate(termsurl);
        return newPage.locator(termpolicyheading).textContent();
    }

}
