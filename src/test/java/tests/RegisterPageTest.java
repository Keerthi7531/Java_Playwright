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
}