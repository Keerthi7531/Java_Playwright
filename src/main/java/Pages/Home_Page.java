package Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class Home_Page {
    private Page page = null;

    public Home_Page(Page page) {
        this.page = page;
    }

    public String Signin_menu = "//li[@class=\"sub user-login menu-hide has-form\"]";
    public String createacc_link = "//a[contains(.,'Create account')]";
    public String logo_img = "//img[@class=\"logo-img\"]";
    public String discover_nav = "//ul[@data-type=\"horizontal-nav\"]/li/a[contains(.,'Discover')]";
    public String designerstraps_nav = "//ul[@data-type=\"horizontal-nav\"]/li/a[contains(.,'Designer Straps')]";
    public String apple_nav = "//ul[@data-type=\"horizontal-nav\"]/li/a[contains(.,'Apple')]";
    public String sports_nav = "//ul[@data-type=\"horizontal-nav\"]/li/a[contains(.,'Sports')]";
    public String news_nav = "//ul[@data-type=\"horizontal-nav\"]/li/a[contains(.,'News')]";
    public String reviews_nav = "//ul[@data-type=\"horizontal-nav\"]/li/a[contains(.,'Reviews')]";
    public String guides_nav = "//ul[@data-type=\"horizontal-nav\"]/li/a[contains(.,'Guides')]";
    public String search_icon = "//span[@class=\"search-icon\"]";
    public String search_field = "//input[@id=\"search_main\"]";
    public String cart_icon = "(//li[@class=\"cart\"])[2]";
    public String login_mail = "//input[@id=\"login_email_address\"]";
    public String login_password = "//input[@id=\"login_password\"]";
    public String forgot_password = "(//a[contains(.,'Forgot your password?')])[1]";
    public String searchfield_submit = "(//button[@type=\"submit\"])[1]";
    public String search_result = "//h1[contains(.,'Search results for')]";
    public String adverticewithus = "//li[contains(.,\"Advertise with us\")]";  //----1
    public String home_page_title = "//a[contains(.,'Aipower Wearbuds W20 Lite')]";
    public String smart_watch = "//a[text()='Withings SCAN Smart Watch']";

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
