package POM.Utils;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Base_class {
    public static Page page;
    private static Playwright playwright;
    private static Browser browser;

    public static Page browser_Launch(String url) {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newContext().newPage();
        page.navigate(url);
        return page;
    }

    public static void browser_close(){
        page.close();
        browser.close();
        playwright.close();
    }

}
