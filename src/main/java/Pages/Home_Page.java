package Pages;

import static Locators.HomePageLocators.*;

import Locators.HomePageLocators;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import playwrightFactory.PlaywrightFactory;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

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

    public Set<String> accept_Cookies() {
        page.locator(accept_cookies).click();
        page.waitForTimeout(2000);
        List cookies = page.context().cookies();
        Gson gson = new Gson();
        JsonArray jsonCookies = gson.toJsonTree(cookies).getAsJsonArray();
        Set<String> actualCookieNames = new HashSet<>();
        for (int i = 0; i < jsonCookies.size(); i++) {
            JsonObject cookieObj = jsonCookies.get(i).getAsJsonObject();
            actualCookieNames.add(cookieObj.get("name").getAsString());
        }
        return actualCookieNames;
    }

    public Set<String> decline_Cookies() {
        page.locator(decline_cookies).click();
        page.waitForTimeout(2000);
        List cookies = page.context().cookies();
        Gson gson = new Gson();
        JsonArray jsonCookies = gson.toJsonTree(cookies).getAsJsonArray();
        Set<String> actualCookieNames = new HashSet<>();
        for (int i = 0; i < jsonCookies.size(); i++) {
            JsonObject cookieObj = jsonCookies.get(i).getAsJsonObject();
            actualCookieNames.add(cookieObj.get("name").getAsString());
        }
        return actualCookieNames;
    }

    public String view_Cookies_Privacy_Policy() {
        Page newPage = page.context().waitForPage(() -> {
            page.locator(cookies_privacypolicy).click();
        });
        String policytext = newPage.locator(privacy_policy_heading).textContent();
        page.keyboard().press("Control+Tab");
        return policytext;
    }

    public String view_Cookies_TermsAndPolicies() {
        Page newPage = page.context().waitForPage(() -> {
            page.locator(cookies_termsofservice).click();
        });
        String termstext = newPage.locator(termpolicyheading).textContent();
        page.keyboard().press("Control+Tab");
        page.locator(home_page_logo).click();
        return termstext;
    }

}
