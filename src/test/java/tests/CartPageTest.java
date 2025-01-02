package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.Cart_Page;

public class CartPageTest extends BaseTest {
    protected  Cart_Page cartPage;

    @Test
    public void Add_Product_To_Cart() {
        cartPage.addProductToCart();
//        Check the page was navigated
    }

    @Test
    public void CheckoutPage() {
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