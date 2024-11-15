package Learning.iframe;

import com.microsoft.playwright.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Iframe {

    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        Page page = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)).newPage();
        page.navigate("https://letcode.in/frame");
//        page.locator("div[aria-label=\"Close\"]").click();
        FrameLocator frame1 = page.frameLocator("#firstFr");
        Locator messagebox = frame1.getByPlaceholder("Enter name");
        messagebox.clear();
        messagebox.fill("Rajeshkumar");
        frame1.getByPlaceholder("Enter email").fill("Muruganantham");

        assertThat(frame1.locator("p.title")).hasText("You have entered Rajeshkumar Muruganantham");

        System.out.println(frame1.locator("p.title").textContent());

        FrameLocator nestedfram1 = frame1.frameLocator("//iframe[@class=\"has-background-white\"]");
        nestedfram1.getByPlaceholder("Enter email").fill("hey value entered");

        page.close();
        playwright.close();




    }
}
