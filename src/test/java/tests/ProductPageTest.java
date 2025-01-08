package tests;

import Locators.ProductPageLocators;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductPageTest extends BaseTest {

    @Test
    public void View_product_details() {

        String url = homePage.doSearch(prop.getProperty("searchdata"));
        Assert.assertEquals(url, "https://wearables.in/search?q=" + "watch");

        String prodname = productPage.click_the_product(ProductPageLocators.product_list);
        page.waitForLoadState();
//        Assert.assertEquals(prodname, page.locator(ProductPageLocators.product_heading).textContent());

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
    public void verify_brand_product(){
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
        productPage.product_list_view();
    }
    @Test
    public void verify_Grid_view() {
        productPage.product_grid_view();
    }

}
