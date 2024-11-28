package tests;

import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {


    @Test
    public void verify_HeaderSection() {
        homePage.Verify_logo();
        String title = page.title();
        System.out.println("Homepage title is = " + title);

        homePage.verify_nav_bar();
    }

    @Test
    public void verilfy_HeaderSection() {
        homePage.Verify_logo();
        String title = page.title();
        System.out.println("Homepage title is = " + title);

        homePage.verify_nav_bar();
    }


}
