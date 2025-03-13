package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import static Locators.CheckoutPageLocators.*;
import static Locators.PDPageLocators.*;

public class CartPageTest extends BaseTest {

    @Test
    public void Add_Product_To_Cart() {
        homePage.product_search();
        CartPage.addProductToCart();
    }

    @Test
    public void CheckoutPage() {
        String mailid = prop.getProperty("validmailid");
        String fname = prop.getProperty("firstname");
        String lname = prop.getProperty("lastname");
        String companyname = prop.getProperty("company_name");
        String address = prop.getProperty("address");
        String phn_no = prop.getProperty("phone_number");
        homePage.product_search();
        CartPage.checkout_page(mailid, fname, lname, companyname, address, phn_no);
    }

    @Test
    public void delete_addTo_Cart_product() {
        homePage.product_search();
        CartPage.delete_product();
    }

    @Test
    public void verify_Initial_And_FinalRate_Difference() {
        int time = 5;
        CartPage.by_now_product();
        String initialratecount = page.locator(current_rate).textContent().trim();
        double initialrate = CartPage.cleanAndParsePrice(initialratecount);
        System.out.println(initialrate);
        for (int i = 0; i < time; i++) {
            page.locator(increase_product_count).click();
        }
        page.locator(buy_now_btn).click();
        String finalratecount = page.locator(total_rate).textContent().trim();
        double finalrate = CartPage.cleanAndParsePrice(finalratecount);
        System.out.println(finalrate);
        Assert.assertNotEquals(initialrate, finalrate, "product rate count should be different after increasing the count");
    }

    @Test
    public void verify_decline_Cookies() {
        String[] cookiearray = prop.getProperty("imp_cookies").split(",");
        Set<String> expectedCookies = new HashSet<>(Arrays.asList(cookiearray));
        Set<String> actualCookieNames = homePage.decline_Cookies();
        for (String expectedCookie : expectedCookies) {
            Assert.assertTrue(actualCookieNames.contains(expectedCookie), "Missing cookie: " + expectedCookie);
        }
    }
}