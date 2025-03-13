package tests;

import static Locators.HomePageLocators.home_page_logo;
import static Locators.PDPageLocators.*;
import static Locators.PLPageLocators.*;

import Locators.PLPageLocators;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.Properties;

public class PDPageTest extends BaseTest {

    @Test
    public void View_product_details() {

        String url = homePage.doSearch(prop.getProperty("searchdata"));
        Assert.assertEquals(url, "https://wearables.in/search?q=" + "watch");

        String prodname = productPage.click_the_product(PLPageLocators.product_list);
        page.waitForLoadState();
        Assert.assertEquals(prodname, page.locator(product_heading).textContent());

        String des = productPage.get_Product_Description();
        Assert.assertNotNull(des);

        String prodprice = productPage.get_Product_Price();
        Assert.assertNotNull(prodprice);
    }

    @Test
    public void verify_sort_product() {
        productPage.sort_by_product();
    }

    @Test
    public void verify_brand_product() {
        productPage.brand_by_filter();
        String brandName = page.locator(brand_checkbox).textContent().replaceAll("[0-9.()]", "").trim();
        page.locator(brand_checkbox).click();
        page.waitForTimeout(1000);
        String filterBrandName = page.locator(brand_list_text).textContent().trim();
        Assert.assertEquals(brandName, filterBrandName, "Brand filter is incorrect!");
        System.out.println("Selected Brand: " + brandName);
        System.out.println("Filtered Brand: " + filterBrandName);
        page.locator(home_page_logo).click();
    }

    @Test
    public void verify_Filtering_Particular_Price_Product() {
        homePage.doSearch("SmartWatch");
        boolean price = productPage.sortBy_Particular_Price(20000.00, 80000.00);
        Assert.assertTrue(price);

    }

    @Test
    public void verify_list_view() {
        boolean isCollectionVisible = productPage.product_list_view();
        Assert.assertTrue(isCollectionVisible, "The product collection has not changed to the list view format.");
    }

    @Test
    public void verify_Grid_view() {
        boolean isCollectionVisible = productPage.product_grid_view();
        Assert.assertTrue(isCollectionVisible, "The product collection has not changed to the grid view format.");
    }

    @Test
    public void remove_all_brand_filter() {
        boolean current_filter_text = productPage.remove_brand_filter();
        Assert.assertTrue(current_filter_text, "The current filter product are removed");
    }

    @Test
    public void filter_stock_products() {
        boolean stockproducts = productPage.filter_instack_products();
        Assert.assertTrue(stockproducts, "The stock products are visible");
    }

    @Test
    public void filter_stock_and_remove_products() {
        boolean result = productPage.filter_instock_products_and_verify_count_changing();
        page.waitForTimeout(1000);
        int initial_count = productPage.get_product_count();
        page.locator(instock_checkbox).click();
        page.waitForTimeout(10000);
        int filter_count = productPage.get_product_count();
        page.locator(remove_all_filters).click();
        page.waitForTimeout(10000);
        int final_count = productPage.get_product_count();
        System.out.println("Initial count: " + initial_count);
        System.out.println("Filtered count: " + filter_count);
        System.out.println("Final count: " + final_count);
        Assert.assertTrue(filter_count < initial_count, "Filtered product count is not less than the initial count!!.......");
        Assert.assertEquals(final_count, initial_count, "final product count does not match the initial count product!!.....");
        Assert.assertTrue(result, "The filtering and removing process worked as expected");
    }

    @Test
    public void verify_Privacy_Policy() {
        String text = homePage.view_Cookies_Privacy_Policy();
        Assert.assertEquals(text, "Privacy policy");
    }

}
