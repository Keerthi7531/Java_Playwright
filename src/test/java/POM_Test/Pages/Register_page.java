package POM_Test.Pages;

import POM.Utils.Base_class;
import POM.Locators.CreateAccountPage_Locators;

public class Register_page extends Base_class {

    public static void create_Account_Form(String firstname, String lastname, String mailid, String password) {
        page.locator(CreateAccountPage_Locators.firstname).fill(firstname);
        page.locator(CreateAccountPage_Locators.lastname).fill(lastname);
        page.locator(CreateAccountPage_Locators.email_address).fill(mailid);
        page.locator(CreateAccountPage_Locators.password).fill(password);
        page.locator(CreateAccountPage_Locators.createacc_submit_btn).click();
    }


}
