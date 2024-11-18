package POM_Test.Runner_Class;

import POM_Test.Pages.Home_Page;
import POM_Test.Pages.Register_page;
import POM.Utils.Base_class;
import POM.Utils.Test_Data;
import org.testng.annotations.*;

import static POM.Utils.Base_class.browser_close;

public class Runner_class {

    @BeforeClass
    public void before_class() {
        Base_class.browser_Launch(Test_Data.Base_Url);
    }

    @Test
    public void main_Test() {
        Home_Page.click_profile_menu();
        Home_Page.click_createaccount_link();
        Register_page.create_Account_Form(Test_Data.firstname, Test_Data.lastname, Test_Data.mailid, Test_Data.password);
    }

    @AfterClass
    public void after_class() {
        browser_close();
    }

}
