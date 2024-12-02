
package Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class Cart_Page {
    private Page page = null;

    public Cart_Page(Page page) {
        this.page = page;
    }

    public String search_field = "//input[@id=\"search_main\"]";
    public String smartWatch = "//a[text()='Withings SCAN Smart Watch']";
    public String addToCartBtn = "//button[text()='Add to cart']";
    public String viewcard_btn = "//a[text()='View my cart']";
    public String checkout_btn = "(//span[text()='Checkout'])[2]";
    public String email_address = "//input[@id=\"email\"]";
    public String country_dropdown = "//select[@name=\"countryCode\"]";
    public String country_select = "//option[text()='India']";
    public String first_name = "//input[@placeholder=\"First name\"]";
    public String last_name = "//input[@placeholder=\"Last name\"]";
    public String company = "//input[@placeholder=\"Company (optional)\"]";
    public String personal_address = "//input[@placeholder=\"Address\"]";
    public String apartment_address = "//input[@id=\"TextField3\"]";
    public String phone_number = "//input[@placeholder=\"Phone\"]";
    public String confirmationMessage = "#cart-confirmation";
    public String saveTextBox = "(//input[@type=\"checkbox\"])[2]";
    public String payment_upiBtn = "//img[@alt=\"upi\"]";
    public String payment_visaBtn = "//img[@alt=\"visa\"]";
    public String payment_masterBtn = "alt=\"master\"";
    public String shippingRadioBtn = "//input[@id=\"billing_address_selector-shipping_address\"]";
    public String diffrentShippingAddress = "//input[@id=\"billing_address_selector-custom_billing_address\"]";
    public String billing_country_dropdown = "(//select[@name=\"countryCode\"])[2]";
    public String billing_Country_select = "(//option[text()='India'])[2]";
    public String billing_fname = "(//input[@name=\"firstName\"])[3]";
    public String billing_lname = "(//input[@name=\"lastName\"])[3]";
    public String billing_companyname = "//input[@id=\"TextField30\"]";
    public String billing_address = "//input[@id=\"TextField36\"]";
    public String billing_apartmentAddress = "//input[@id=\"TextField31\"]";
    public String billing_postalCode = "//input[@id=\"TextField37\"]";
    public String billing_city = "//input[@id=\"TextField38\"]";
    public String billing_phNo = "//input[@id=\"TextField34\"]";
    public String billing_payNowBtn = "//button[@id=\"checkout-pay-button\"]";
    public String billing_postalCode1222 = "//input[@id=\"TextField37\"]";
    public String billing_city2212 = "//input[@id=\"TextField38\"]";
    public String billing_phNo2112 = "//input[@id=\"TextField34\"]";
    public String billing_payNowBtn212 = "//button[@id=\"checkout-pay-button\"]";

    public void addProductToCart() {
        Locator search = page.locator(search_field);
        search.fill("Smart Watch");
        search.press("Enter");
        page.locator(smartWatch).click();
        page.locator(addToCartBtn).click();
    }
    public void addProductToCart4684() {
        Locator search = page.locator(search_field);
        search.fill("Smart Watch");
        search.press("Enter");
        page.locator(smartWatch).click();
        page.locator(addToCartBtn).click();
    }

    public boolean isProductAddedToCart() {
        return page.locator(confirmationMessage).isVisible();
    }

    public void checkout_page(String mailid, String fname, String lname, String company_name, String address,
                              String apt_address, String phn_no) {
        Locator search = page.locator(search_field);
        search.fill("Smart watches");
        search.press("Enter");
        page.locator(smartWatch).click();
        page.locator(addToCartBtn).click();
        page.locator(viewcard_btn).click();
        page.locator(checkout_btn).click();
        page.locator(email_address).fill(mailid);
//		page.locator(country_dropdown).click();
//		page.locator(country_select).click();
        page.locator(first_name).fill(fname);
        page.locator(last_name).fill(lname);
        page.locator(company).fill(company_name);
        page.locator(personal_address).fill(address);
        page.locator(apartment_address).fill(apt_address);
        page.locator(phone_number).fill(phn_no);
        page.locator(saveTextBox).click();
        page.locator(shippingRadioBtn).click();
        page.locator(billing_payNowBtn).click();
    }
}


