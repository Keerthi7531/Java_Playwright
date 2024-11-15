package Learning.Input_Actions;

import com.microsoft.playwright.*;

public class Input_Actions {

    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        Page page = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)).newPage();
        page.navigate("https://ecommerce-playground.lambdatest.io/index.php?route=account/login");
        page.getByPlaceholder("E-Mail Address").fill("Rajesh@123");
        page.getByPlaceholder("Password").fill("Rajeshkumar098765");
        page.locator("//input[@value=\"Login\"]").click();

        page.close();
        playwright.close();




    }



}
