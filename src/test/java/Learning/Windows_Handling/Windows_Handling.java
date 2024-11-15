package Learning.Windows_Handling;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class Windows_Handling {
    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        Page page = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)).newPage();
        page.navigate("https://www.lambdatest.com/selenium-playground/window-popup-modal-demo");
        System.out.println(page.title());

        //Handled Single window
        Page twitter = page.context().waitForPage(() -> {
            page.getByText("  Follow On Twitter ").click();

        });
        twitter.waitForLoadState();
        assertThat(twitter).hasTitle("LambdaTest (@lambdatesting) / X");
        System.out.println(twitter.title());

        twitter.close();

        // Multiple window handling

        Page multipage = page.context().waitForPage(new BrowserContext.WaitForPageOptions().setPredicate(p -> p.context().pages().size() == 3), () -> {
            page.getByText("Follow All").click();

        });

        List<Page> listpage = page.context().pages();

        multipage.waitForLoadState();
        System.out.println(listpage.size());

        listpage.forEach(tab -> {
            tab.waitForLoadState();
            System.out.println(tab.title());
        });

        multipage.close();
        page.close();
        playwright.close();


    }

}
