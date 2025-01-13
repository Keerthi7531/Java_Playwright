package tests;

import static Locators.PDPageLocators.*;

import Locators.PLPageLocators;
import org.testng.Assert;
import org.testng.annotations.Test;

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
        Assert.assertTrue(stockproducts,"The stock products are visible");
    }
}
