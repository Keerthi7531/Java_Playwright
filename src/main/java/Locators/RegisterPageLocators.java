package Locators;

public class RegisterPageLocators {
    //Create Account
    public static String create_acc_page_heading = "//h1[contains(.,\"Don't have an account yet?\")]";
    public static String create_acc_btn = "(//a[text()='Create account'])[1]";
    public static String firstname = "//input[@id=\"firstName\"]";
    public static String lastname = "//input[@id=\"lastName\"]";
    public static String email_address = "//input[@id=\"email_address\"]";
    public static String password = "//input[@id=\"password\"]";
    public static String createacc_submit_btn = "//button[contains(.,\"Create account\")]";
    public static String login_email_address = "//input[@id=\"login_email_address\"]";
    public static String login_password = "//input[@id=\"login_password\"]";
    public static String login_btn = "(//button[contains(.,'Sign in')])[1]";
    public static String signin_btn = "//a[@class=\"toggle mobile-hide\"]";
    //Manage addresses
    public static String manageaddresses = "//a[contains(.,'Manage addresses')]";
    public static String editaddress = "//a[contains(.,\"Edit\")]";
    public static String address_firstname = "(//input[contains(@id,\"first_name\")])[1]";
    public static String address_lastname = "(//input[contains(@id,\"last_name\")])[1]";
    public static String company = "(//input[@placeholder=\"Company\"])[1]";
    public static String countrydropdown = "(//span[@class=\"bv_mainselect\"])[1]";
    public static String country_india = "(//span[@class=\"bv_mainselect\"]/span/li[3])[1]";
    public static String address1 = "(//input[@placeholder=\"Address 1\"])[1]";
    public static String zipcode = "(//input[@placeholder=\"ZIP code\"])[1]";
    public static String city = "(//input[@placeholder=\"City\"])[1]";
    public static String phonenumber = "(//input[@placeholder=\"Phone number\"])[1]";
    public static String setdefaultaddress = "(//input[@name=\"address[default]\"])[1]";
    public static String saveaddress = "//button[contains(.,\"Save\")]";





}
