
package Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

import static Locators.CartPageLocators.*;

public class Cart_Page {
    private Page page = null;

    public Cart_Page(Page page) {
        this.page = page;
    }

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


