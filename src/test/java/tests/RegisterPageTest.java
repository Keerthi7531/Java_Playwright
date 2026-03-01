package tests;

import org.testng.Assert;
import org.testng.annotations.Test;


public class RegisterPageTest extends BaseTest {

    @Test(enabled = false)
    public void Create_Account() {
        String firstName = prop.getProperty("firstname");
        String lastName = prop.getProperty("lastname");
        String email = prop.getProperty("validmailid");
        String password = prop.getProperty("validpassword");
        registerPage.create_Account_Form(firstName, lastName, email, password);
        System.out.println("Accunt create successfully!!.....");
    }

    @Test(priority = 1)
    public void Login_Account() {
        String email = prop.getProperty("validmailid");
        String pass = prop.getProperty("validpassword");
        registerPage.Login_Account(email, pass);
    }

    @Test(priority = 2)
    public void Login_Invalid_Account() {
        String invalid_email = prop.getProperty("invalidmailid");
        String invalid_pass = prop.getProperty("invalidpassword");
        registerPage.login_invalid_account(invalid_email, invalid_pass);

    }

    @Test(enabled = false)
    public void Update_address_information() {
        String email = prop.getProperty("validmailid");
        String password = prop.getProperty("validpassword");
        registerPage.Login_Account(email, password);
        registerPage.edit_My_Addresses();
    }



    @Test(enabled = false)
    public void verify_TermsAndPolicies() {
        String text = homePage.view_Cookies_TermsAndPolicies();
        Assert.assertEquals(text, "Terms of service");
    }
}