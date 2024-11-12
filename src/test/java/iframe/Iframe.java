package iframe;

import com.microsoft.playwright.*;

public class Iframe {

    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        Page page = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)).newPage();
        page.navigate("https://the-internet.herokuapp.com/iframe");
        page.locator("div[aria-label=\"Close\"]").click();
        FrameLocator frame1 = page.frameLocator("#mce_0_ifr");
        Locator messagebox = frame1.locator("body#tinymce");
        messagebox.click();
        messagebox.fill("qqqqqqqqqqqqqqqqqqqqqqqqqqqqqqqqqquuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuueeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeennnnnnnnnnnnnnnnnnnnnnnnndddddddddddddddddddddm");







    }
}
