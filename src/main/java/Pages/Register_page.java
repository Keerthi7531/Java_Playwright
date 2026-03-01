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
        page.waitForTimeout(1000);
        page.locator(login_btn).click();
        page.locator(home_page_logo).click();
        page.waitForTimeout(1000);

    }
    public void login_invalid_account(String invalid_mailid, String invalid_pass) {
        page.locator(signin_btn).click();
        page.locator(login_email_address).fill(invalid_mailid);
        page.locator(login_password).fill(invalid_pass);
        page.waitForTimeout(1000);
        page.locator(login_btn).click();

    }

    public void edit_My_Addresses(){
        page.waitForLoadState();
        page.locator(manageaddresses).click();
        page.click(editaddress);
        page.fill(address_firstname,"keerthikumar");
        page.fill(address_lastname,"mm");
        page.fill(company,"Wissend");
        page.click(countrydropdown);
        page.click(country_india);
        page.fill(address1,"sample address for address box");
        page.fill(zipcode,"600XXX");
        page.fill(city,"chennai");
        page.fill(phonenumber,"9876545378");
        page.click(setdefaultaddress);
        page.click(saveaddress);
    }
}
