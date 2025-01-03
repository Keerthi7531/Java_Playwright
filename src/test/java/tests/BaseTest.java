package tests;

import Pages.Cart_Page;
import Pages.Home_Page;
import Pages.Product_Page;
import Pages.Register_page;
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
    protected Product_Page productPage;
    protected Cart_Page CartPage;
    protected Register_page registerPage;
    ConfigReader cr;
    Properties prop;

    @BeforeClass
    public void before_class() {
        cr = new ConfigReader();
        prop = cr.configReader();
        page = PlaywrightFactory.browser_Launch(prop);
        homePage = new Home_Page(page);
        productPage = new Product_Page(page);
        CartPage = new Cart_Page(page);
        registerPage = new Register_page(page);
    }


    @AfterClass
    public void after_class() {
        browser_close();
    }

}
