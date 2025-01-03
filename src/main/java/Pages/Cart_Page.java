
package Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

public class Cart_Page {
    private Page page = null;

    public Cart_Page(Page page) {
        this.page = page;
    }

    public String search_field = "//input[@id=\"search_main\"]";
    public String smartWatch = "//a[text()='Withings SCAN Smart Watch']";
    public String smartWatch1 = "//a[text()='More Pro FT10 Smart Watch']";
    public String smartWatch2 = "//a[text()='Mobvoi - TicWatch E2 OS Smart Watch - Black']";
    public String addToCartBtn = "//button[text()='Add to cart']";
    public String viewcard_btn = "//a[text()='View my cart']";
    public String checkout_btn = "(//span[text()='Checkout'])[2]";
    public String email_address = "//input[@id=\"email\"]";
    public String first_name = "//input[@placeholder=\"First name\"]";
    public String last_name = "//input[@placeholder=\"Last name\"]";
    public String company = "//input[@placeholder=\"Company (optional)\"]";
    public String personal_address = "//input[@placeholder=\"Address\"]";
    public String phone_number = "//input[@placeholder=\"Phone\"]";
    public String view_cart_button = "//a[text()='View my cart']";
    public String saveTextBox = "(//input[@type=\"checkbox\"])[2]";
    public String shippingRadioBtn = "//input[@id=\"billing_address_selector-shipping_address\"]";
    public String billing_payNowBtn = "//button[@id=\"checkout-pay-button\"]";
    public String close_button = "(//a[text()='Close'])[17]";
    public String home_page_logo = "//img[@class=\"logo-img\"]";
    public String checkout_page_logo = "//span[text()='Wearables']";
    public String delete_box = "(//span[text()='Remove'])[1]";
    public String emptycart_close_button = "(//a[text()='Close'])[18]";

    public void addProductToCart() {
        Locator search = page.locator(search_field);
        search.fill("Smart Watch");
        search.press("Enter");
        Locator product = page.locator(smartWatch);
        product.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        product.click();
        page.locator(addToCartBtn).waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        page.locator(addToCartBtn).click();
        Locator viewCartButton = page.locator(view_cart_button);
        viewCartButton.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        if (viewCartButton.isVisible()) {
            System.out.println("View cart button is visible.");
        } else {
            System.out.println("View cart button is not visible.");
        }

        page.locator(close_button).click();
        page.locator(home_page_logo).click();
        page.waitForTimeout(5000);

    }

    public void delete_product() {
        Locator search = page.locator(search_field);
        search.fill("Smart watches");
        search.press("Enter");
        page.locator(smartWatch1).click();
        page.locator(addToCartBtn).click();
        page.locator(delete_box).click();
        page.waitForTimeout(1000);
        page.locator(emptycart_close_button).click();
    }

    public void checkout_page(String mailid, String fname, String lname, String company_name, String address, String phn_no) {
        Locator search = page.locator(search_field);
        search.fill("Smart watches");
        search.press("Enter");
        page.locator(smartWatch2).click();
        page.locator(addToCartBtn).click();
        Locator viewCartButton = page.locator(viewcard_btn);
        viewCartButton.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        viewCartButton.click();
        Locator checkoutButton = page.locator(checkout_btn);
        checkoutButton.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        checkoutButton.click();
        page.locator(email_address).fill(mailid);
        page.locator(first_name).fill(fname);
        page.locator(last_name).fill(lname);
        page.locator(company).fill(company_name);
        page.locator(personal_address).fill(address);
        page.locator(phone_number).fill(phn_no);
        page.locator(saveTextBox).click();
        page.locator(shippingRadioBtn).click();
        page.locator(billing_payNowBtn).click();
        page.locator(checkout_page_logo).click();
    }
}


