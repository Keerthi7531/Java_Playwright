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
        Base_class.browser_Launch(Test_Data.browser_name);
    }

    @Test
    public void main_Test() {
        Home_Page.Verify_logo();
        Home_Page.verify_nav_bar();
        Home_Page.verify_search_field("Watch");


    }

    @AfterClass
    public void after_class() {
        browser_close();
    }

}
