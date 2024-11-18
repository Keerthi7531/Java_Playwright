package POM_Test.Pages;

import POM.Utils.Base_class;
import POM.Locators.Homepage_Locators;

public class Home_Page extends Base_class {

    public static void click_profile_menu() {
        page.locator(Homepage_Locators.Signin_menu).click();
    }

    public static void click_createaccount_link() {
        page.locator(Homepage_Locators.createacc_link).first().click();
    }


}
