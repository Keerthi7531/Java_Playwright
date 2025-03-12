package Locators;

public class RegisterPageLocators {
    public static String create_acc_page_heading = "//h1[contains(.,\"Don't have an account yet?\")]";
    public static String create_acc_btn = "(//a[text()='Create account'])[1]";
    public static String firstname = "//input[@id=\"firstName\"]";
    public static String lastname = "//input[@id=\"lastName\"]";
    public static String email_address = "//input[@id=\"email_address\"]";
    public static String password = "//input[@id=\"password\"]";
    public static String createacc_submit_btn = "//button[contains(.,\"Create account\")]";
    public static String login_email_address = "//input[@id=\"login_email_address\"]";
    public static String login_password = "//input[@id=\"login_password\"]";
    public static String login_btn = "(//p[@class=\"submit form-group\"])[1]";
    public static String signin_btn = "//a[@class=\"toggle mobile-hide\"]";
}
