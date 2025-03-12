package Pages;

import com.microsoft.playwright.Page;

import static Locators.HomePageLocators.home_page_logo;
import static Locators.RegisterPageLocators.*;

public class Register_page {

    private Page page = null;

    public Register_page(Page page) {
        this.page = page;
    }

    public void create_Account_Form(String fname, String lname, String mailid, String pass) {
        page.locator(signin_btn).click();
        page.locator(create_acc_btn).click();
        page.locator(firstname).fill(fname);
        page.locator(lastname).fill(lname);
        page.locator(email_address).fill(mailid);
        page.locator(password).fill(pass);
        page.locator(createacc_submit_btn).click();
        page.locator(home_page_logo).click();
    }

    public void Login_Account(String mailid, String pass) {
        page.locator(signin_btn).click();
        page.locator(login_email_address).fill(mailid);
        page.locator(login_password).fill(pass);
        page.locator(login_btn).click();
        page.locator(home_page_logo).click();
        page.waitForTimeout(10);

    }
    public void login_invalid_account(String invalid_mailid, String invalid_pass) {
        page.locator(signin_btn).click();
        page.locator(login_email_address).fill(invalid_mailid);
        page.locator(login_password).fill(invalid_pass);
        page.locator(login_btn).click();
    }
}
