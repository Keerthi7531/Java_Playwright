package playwrightFactory;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import java.util.Properties;

public class PlaywrightFactory {
    public static Page page;
    private static Playwright playwright;
    private static Browser browser;

    public static Page browser_Launch(Properties prop) {

        String browserName = prop.getProperty("browser_name");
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
        page.navigate(prop.getProperty("url"));
        page.setViewportSize(1320, 1750);
        return page;
    }


    public static void browser_close() {
        page.close();
        browser.close();
        playwright.close();
    }

}
