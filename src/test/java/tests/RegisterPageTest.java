package tests;

import org.testng.annotations.Test;
import Pages.Register_page;

public class RegisterPageTest extends BaseTest {
    protected Register_page registerPage;

    @Test(enabled = false)
    public void Create_Account() {
        registerPage = new Register_page(page);
        String firstName = prop.getProperty("firstname");
        String lastName = prop.getProperty("lastname");
        String email = prop.getProperty("mailid");
        String password = prop.getProperty("password");
        registerPage.create_Account_Form(firstName, lastName, email, password);
        System.out.println("Accunt create successfully!!.....");
    }

    @Test
    public void Login_Account() {
        registerPage = new Register_page(page);
        String email = prop.getProperty("mailid");
        String pass = prop.getProperty("password");
        registerPage.Login_Account(email, pass);
    }
    @Test
    public void Login_Invalid_Account() {
        registerPage = new Register_page(page);
        String invalid_email = prop.getProperty("mailid");
        String invalid_pass = prop.getProperty("password");
        registerPage.login_invalid_account(invalid_email, invalid_pass);

    }
}