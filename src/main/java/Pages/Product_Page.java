package Pages;

import com.microsoft.playwright.Page;

public class Product_Page {
    Page page;

    public Product_Page(Page page) {
        this.page = page;
    }

    public String product_list = "//ul[@id=\"collection\"]/li/following::h3/a";
    public String description_heading = "//div[@class=\"tabs-inner\"]/h2";
    public String productprice = "//p[@class=\"s1pr price\"]";
    public String product_heading = "//h1[@class=\"m5\"]";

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


}
