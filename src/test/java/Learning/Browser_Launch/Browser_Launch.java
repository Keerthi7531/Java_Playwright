package Learning.Browser_Launch;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Browser_Launch {

    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.navigate("https://ecommerce-playground.lambdatest.io/");
        System.out.println(page.title());

        page.locator("//a[contains(.,\"My account\")][@role='button']").hover();
        page.click("//span[contains(.,\"Login\")]");
        assertThat(page).hasTitle("Account Login");
        page.click("//a[contains(.,\"Newsletter\")]");

        page.close();
        browser.close();
        playwright.close();


    }
}
