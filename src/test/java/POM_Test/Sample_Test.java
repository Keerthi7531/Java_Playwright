package POM_Test;

import POM.Utils.Base_class;
import POM_Test.Pages.Home_Page;
import POM_Test.Pages.Register_page;
import POM.Utils.Test_Data;

public class Sample_Test extends Base_class {

    public static void main(String[] args) {
        Base_class.browser_Launch(Test_Data.browser_name);
        Home_Page.click_profile_menu();
        Home_Page.click_createaccount_link();
        Register_page.create_Account_Form(Test_Data.firstname, Test_Data.lastname, Test_Data.mailid, Test_Data.password);

        browser_close();
    }
}
