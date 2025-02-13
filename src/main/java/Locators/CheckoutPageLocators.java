package Locators;

public class CheckoutPageLocators {
    public static String email_address = "//input[@id=\"email\"]";
    public static String first_name = "//input[@placeholder=\"First name\"]";
    public static String last_name = "//input[@placeholder=\"Last name\"]";
    public static String company = "//input[@placeholder=\"Company (optional)\"]";
    public static String personal_address = "//input[@placeholder=\"Address\"]";
    public static String phone_number = "//input[@placeholder=\"Phone\"]";
    public static String view_cart_button = "//a[text()='View my cart']";
    public static String saveTextBox = "(//input[@type=\"checkbox\"])[2]";
    public static String shippingRadioBtn = "//input[@id=\"billing_address_selector-shipping_address\"]";
    public static String billing_payNowBtn = "//button[@id=\"checkout-pay-button\"]";
    public static String total_rate = "(//div[@role=\"cell\"])[7]";
}
