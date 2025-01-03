package tests;

import Locators.ProductPageLocators;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductPageTest extends BaseTest {
    public ProductPageLocators productPageLocators = new ProductPageLocators();

    @Test
    public void View_product_details() {

        String url = homePage.doSearch(prop.getProperty("searchdata"));
        Assert.assertEquals(url, "https://wearables.in/search?q=" + "watch");

        String prodname = productPage.click_the_product(productPageLocators.product_list);
        page.waitForLoadState();
        Assert.assertEquals(prodname, page.locator(productPageLocators.product_heading).textContent());

        String des = productPage.get_Product_Description();
        Assert.assertNotNull(des);

        String prodprice = productPage.get_Product_Price();
        Assert.assertNotNull(prodprice);

    }

}
