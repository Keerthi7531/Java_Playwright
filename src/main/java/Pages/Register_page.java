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


    public void create_Account_Form(String fname, String lname, String mailid, String pass) {
        page.locator(firstname).fill(fname);
        page.locator(lastname).fill(lname);
        page.locator(email_address).fill(mailid);
        page.locator(password).fill(pass);
        page.locator(createacc_submit_btn).click();
    }


}
