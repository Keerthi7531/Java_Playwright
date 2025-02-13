package Locators;

public class PLPageLocators {
    public static String product_list = "//ul[@id=\"collection\"]/li/following::h3/a";
    public static String description_heading = "//div[@class=\"tabs-inner\"]/h2";
    public static String sort_by_filter = "//span[@class=\"bv_mainselect\"]";
    public static String sort_AtoZ = "//a[contains(.,' Alphabetically, A-Z')]";
    public static String sorted_running_product_list = "//a[contains(.,'Nurvv Runn Smart Insoles')]";
    public static String brand_arion_checkbox = "(//ul[@class=\"check\"]/li)[1]";
    public static String brand_list_arion = "//a[contains(.,'ARION Smart Insoles')]";
    public static String minimum_price = "//input[@id=\"min\"]";
    public static String maximum_price = "//input[@id=\"max\"]";
    public static String smartWatch = "//a[text()='Withings SCAN Smart Watch']";
    public static String product_price_list = "//div[@class=\"static\"]/p[@class=\"price\"]";
    public static String prof10_product = "//a[text()='More Pro FT10 Smart Watch']";
    public static String ticwatche2_product = "//a[text()='Mobvoi - TicWatch E2 OS Smart Watch - Black']";
    public static String grid_view_btn = "//i[@class=\"icon-view-grid\"]";
    public static String collection_grid = "//ul[@class=\"l4cl\"]";
    public static String list_view_btn = "//i[@class=\"icon-view-list\"]";
    public static String collection_list = "//ul[@class=\"l4cl list\"]";
    public static String current_filter_text = "//span[contains(.,'Your current filters')]";
    public static String remove_all_filters = "//a[@class=\"remove-all\"]";
    public static String instock_checkbox = "//ul[@class=\"check\"]/li/label[@class=\"strong\"]";
    public static String last_stock_product = "(//span[text()='Last stock!'])[1]";
    public static String total_product_count = "//main[@id=\"content\"]/div/div/div/ul/li";
}
