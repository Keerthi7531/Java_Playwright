package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.Cart_Page;

public class CartPageTest extends BaseTest {

    @Test
    public void Add_Product_To_Cart() {
        homePage.product_search();
        CartPage.addProductToCart();
    }

    @Test
    public void CheckoutPage() {
        String mailid = prop.getProperty("mailid");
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

}