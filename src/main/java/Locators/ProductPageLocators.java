package Locators;

public class ProductPageLocators {
    public static String product_list = "//ul[@id=\"collection\"]/li/following::h3/a";
    public static String description_heading = "//div[@class=\"tabs-inner\"]/h2";
    public static String productprice = "//p[@class=\"s1pr price\"]";
    public static String product_heading = "//h1[@class=\"m5\"]";
    public static String discover_nav_bar = "(//a[contains(.,'Discover')])[1]";
    public static String gps_tracker_categories = "(//i[@class=\"icon-chevron-right mobile-hide\"])[14]";
    public static String sort_filter = "//a[text()='Best selling']";
    public static String sort_option = "//a[contains(.,' Alphabetically, A-Z')]";
    public static String sort_list = "//a[contains(.,'AngelSense GPS Tracker for Kids')]";
    public static String home_page_logo = "//img[@class=\"logo-img\"]";
    public static String minimum_price = "//input[@id=\"min\"]";
    public static String maximum_price = "//input[@id=\"max\"]";
    public static String product_price_list = "//div[@class=\"static\"]/p[@class=\"price\"]";

}
