package Drop_down;

import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.SelectOption;

import java.util.List;

public class Drop_down {

    public static void main(String[] args) {

        Page page = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)).newPage();
        page.navigate("https://www.lambdatest.com/selenium-playground/select-dropdown-demo");
        Locator singledrop = page.locator("select#select-demo");
        singledrop.selectOption(new SelectOption().setValue("Tuesday"));
        System.out.println(page.locator("p.selected-value").textContent());

        Locator multiselect = page.locator("select[name=\"States\"]");
        multiselect.selectOption(new String[] {"Texas","Washington"});
        Locator options = multiselect.locator("option");
        List<String> alltext = options.allInnerTexts();
        alltext.forEach(System.out::println);





//        page.close();

    }


}
