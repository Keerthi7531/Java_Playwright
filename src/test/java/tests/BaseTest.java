package tests;

import Pages.Home_Page;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import playwrightFactory.ConfigReader;
import playwrightFactory.PlaywrightFactory;

import java.util.Properties;

import static playwrightFactory.PlaywrightFactory.browser_close;


public class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    public Page page;
    protected Home_Page homePage;
    ConfigReader cr;
    Properties prop;

    @BeforeClass
    public void before_class() {
        cr = new ConfigReader();
        prop = cr.configReader();
        page = PlaywrightFactory.browser_Launch(prop);
        homePage = new Home_Page(page);
    }


    @AfterClass
    public void after_class() {
        browser_close();
    }

}
