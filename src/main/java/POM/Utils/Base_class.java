package POM.Utils;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;


public class Base_class {
    public static Page page;
    private static Playwright playwright;
    private static Browser browser;

    public static Page browser_Launch(String browserName) {
        playwright = Playwright.create();

        switch (browserName.toLowerCase()) {
            case "chromium":
                browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
                break;
            case "firefox":
                browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
                break;
            case "safari":
                browser = playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false));
                break;
            default:
                System.out.println("Please enter the valid browser name!!!");
        }

        page = browser.newContext().newPage();
        page.navigate("https://wearables.in/");
        return page;
    }


    public static void browser_close() {
        page.close();
        browser.close();
        playwright.close();
    }

}
