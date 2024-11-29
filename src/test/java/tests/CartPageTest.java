package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.Cart_Page;

public class CartPageTest extends BaseTest {
    protected Cart_Page cartPage;

    @Test(enabled = false)
    public void Add_Product_To_Cart() {
        cartPage = new Cart_Page(page);
        cartPage.addProductToCart();
        boolean isProductAdded = cartPage.isProductAddedToCart();
        Assert.assertTrue(isProductAdded, "Product was not added to the cart!");
    }

    @Test(enabled = true)
    public void CheckoutPage() {
        cartPage = new Cart_Page(page);
        String mailid = prop.getProperty("mailid");
        String fname = prop.getProperty("firstname");
        String lname = prop.getProperty("lastname");
        String companyname = prop.getProperty("company_name");
        String address = prop.getProperty("address");
        String apt_address = prop.getProperty("apartment_address");
        String phn_no = prop.getProperty("phone_number");
        cartPage.checkout_page(mailid, fname, lname, companyname, address, apt_address, phn_no);

    }

}