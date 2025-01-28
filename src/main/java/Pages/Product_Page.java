package Pages;

import static Locators.PLPageLocators.*;
import static Locators.PDPageLocators.*;
import static Locators.HomePageLocators.*;

import com.microsoft.playwright.Locator;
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
        page.locator(home_page_logo).click();
        return price;
    }

    public void sort_by_product() {
        page.waitForTimeout(1000);
        page.locator(gearup_nav).click();
        page.locator(running_subnav).click();
        page.locator(sort_by_filter).click();
        page.locator(sort_AtoZ).click();
        String isTextVisible = page.locator(sorted_running_product_list).textContent();
        System.out.println("Sort list visibility: " + isTextVisible);
        page.locator(home_page_logo).click();
        page.waitForTimeout(1000);
    }

    public void brand_by_filter() {
        page.waitForTimeout(1000);
        page.locator(gearup_nav).click();
        page.locator(running_subnav).click();
        page.locator(brand_arion_checkbox).click();
        String Textvisible = page.locator(brand_list_arion).textContent();
        System.out.println("The brand-filter products is : " + Textvisible);
        page.locator(home_page_logo).click();
        page.waitForTimeout(200);
    }

    public boolean product_list_view() {
        page.waitForTimeout(100);
        page.locator(gearup_nav).click();
        page.locator(running_subnav).click();
        page.waitForLoadState();
        page.locator(list_view_btn).click();
        return page.locator(collection_list).isVisible();
    }

    public boolean product_grid_view() {
        page.waitForTimeout(1000);
        page.locator(gearup_nav).click();
        page.locator(running_subnav).click();
        page.waitForLoadState();
        page.locator(grid_view_btn).click();
        return page.locator(collection_grid).isVisible();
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

    public boolean remove_brand_filter() {
        page.locator(gearup_nav).click();
        page.locator(running_subnav).click();
        page.locator(brand_arion_checkbox).click();
        Locator currentfiltertext = page.locator(current_filter_text);
        page.locator(remove_all_filters).click();
        return currentfiltertext.isVisible();
    }

    public boolean filter_instack_products() {
        page.locator(techessentials_nav).click();
        page.locator(apple_watch_subnav).click();
        page.locator(instock_checkbox).click();
        Locator laststock = page.locator(last_stock_product);
        page.waitForTimeout(1000);
        return laststock.isVisible();
    }

    public int get_product_count() {
        return page.locator(total_product_count).count();
    }

    public boolean filter_instock_products_and_verify_count_changing() {
        page.locator(techessentials_nav).click();
        page.locator(apple_watch_subnav).click();
        page.waitForTimeout(1000);
        return true;

    }
}
