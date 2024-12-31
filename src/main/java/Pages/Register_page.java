package Pages;

import com.microsoft.playwright.Page;

public class Register_page {
    private Page page = null;

    public Register_page(Page page) {
        this.page = page;
    }


    public static String create_acc_page_heading = "//h1[contains(.,\"Don't have an account yet?\")]";
    public static String firstname = "//input[@id=\"firstName\"]";
    public static String lastname = "//input[@id=\"lastName\"]";
    public static String email_address = "//input[@id=\"email_address\"]";
    public static String password = "//input[@id=\"password\"]";
    public static String createacc_submit_btn = "//button[contains(.,\"Create account\")]";
    public static String login_email_address = "//input[@id=\"login_email_address\"]";
    public static String login_password = "//input[@id=\"login_password\"]";
    public static String login_btn = "(//p[@class=\"submit form-group\"])[1]";
    public static String signin_btn = "//a[@class=\"toggle mobile-hide\"]";


    public void create_Account_Form(String fname, String lname, String mailid, String pass) {
        page.locator(firstname).fill(fname);
        page.locator(lastname).fill(lname);
        page.locator(email_address).fill(mailid);
        page.locator(password).fill(pass);
        page.locator(createacc_submit_btn).click();
    }

    public void Login_Account(String mailid, String pass) {
        page.locator(signin_btn).click();
        page.locator(login_email_address).fill(mailid);
        page.locator(login_password).fill(pass);
        page.locator(login_btn).click();

    }
    public void login_invalid_account(String invalid_mailid, String invalid_pass) {
        page.locator(signin_btn).click();
        page.locator(login_email_address).fill(invalid_mailid);
        page.locator(login_password).fill(invalid_pass);
        page.locator(login_btn).click();

    }
}
