package Pages;

import static Locators.ProductPageLocators.*;

import com.microsoft.playwright.Page;

public class Product_Page {
    private Page page = null;

    public Product_Page(Page page) {
        this.page = page;
    }

    public String click_the_product(String selector) {
        page.locator(selector).first().isVisible();
        String prodname = page.locator(selector).first().textContent();
        System.out.println("Product name is - " + prodname);
        page.locator(selector).first().click();
        return prodname;
    }


    public String get_Product_Description() {
        page.locator(description_heading).first().isVisible();
        String description = page.locator(description_heading).first().textContent();
        System.out.println("Description is - " + description);
        return description;
    }


    public String get_Product_Price() {
        page.locator(productprice).isVisible();
        String price = page.locator(productprice).textContent();
        System.out.println("Product price is - " + price);
        return price;
    }

    public void sort_by_product() {
        page.waitForTimeout(1000);
        page.locator(discover_nav_bar).click();
        page.locator(gps_tracker_categories).click();
        page.locator(sort_filter).click();
        page.locator(sort_option).click();
        boolean isTextVisible = page.locator(sort_list).isVisible();
        System.out.println("Sort list visibility: " + isTextVisible);
    }

    public boolean sortBy_Particular_Price(Double min_number, Double max_number) {
        String minimum = String.valueOf(min_number);
        String maximum = String.valueOf(max_number);
        page.locator(minimum_price).fill(minimum);
        page.locator(maximum_price).fill(maximum);
        String MinimumProductPrice = page.locator(product_price_list).first().textContent().replaceAll("[₹,]", "").trim();
        System.out.println(MinimumProductPrice);
        String MaximumProductPrice = page.locator(product_price_list).last().textContent().replaceAll("[₹,]", "").trim();
        System.out.println(MaximumProductPrice);
        Double minnumber = Double.valueOf(MinimumProductPrice);
        Double maxnumber = Double.valueOf(MaximumProductPrice);

        if (minnumber >= min_number || maxnumber <= max_number) {
            System.out.println("Product price is filter under the given price");
            return true;
        } else {
            System.out.println("Product price is not filtered correctly");
            return false;
        }

    }
}
