package Learning.Alert;

import com.microsoft.playwright.*;

public class Handling_Alert {
    public static void main(String[] args) {

        Playwright playwright = Playwright.create();
        Page page = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)).newContext(new Browser.NewContextOptions().setHttpCredentials("admin", "admin")).newPage();
        page.navigate("https://www.lambdatest.com/selenium-playground/javascript-alert-box-demo");
        Locator buttons = page.locator("//button[.=\"Click Me\"]");

        // JavaScript Single Alert

        page.onceDialog(jsalert -> {
            System.out.println(jsalert.message());
            jsalert.accept();
        });
        buttons.first().click();

        //JavaScript Confirmation Alert

        page.onceDialog(conalert -> {
            System.out.println("Confirmation alert message - " + conalert.message());
            conalert.dismiss();
        });
        buttons.nth(1).click();
        System.out.println(page.locator("#confirm-demo").textContent());

        //JavaScript Prompt Alert

        page.onceDialog(pralert -> {
            System.out.println(pralert.message());
            System.out.println(pralert.defaultValue());
            pralert.accept("Hey i entered the value");
        });
        buttons.last().click();
        System.out.println(page.locator("#prompt-demo").textContent());

        //HTTP authentication alert  - Basic auth

        page.navigate("https://the-internet.herokuapp.com/basic_auth");
        System.out.println(page.locator("h3").textContent());

        page.close();
        playwright.close();

    }
}
