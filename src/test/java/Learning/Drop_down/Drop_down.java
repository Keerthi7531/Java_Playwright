package Learning.Drop_down;

import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.SelectOption;

import java.util.List;

public class Drop_down {

    public static void main(String[] args) {

        Playwright playwright = Playwright.create();
        Page page = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)).newPage();
        page.navigate("https://www.lambdatest.com/selenium-playground/select-dropdown-demo");

        //Single drop down
        // Select by value
        Locator singledrop = page.locator("select#select-demo");
        singledrop.selectOption(new SelectOption().setValue("Tuesday"));
        System.out.println(page.locator("p.selected-value").textContent());

        //Mulitiple dropdown
        Locator multiselect = page.locator("select[name=\"States\"]");
        multiselect.selectOption(new String[]{"Texas", "Washington"});
        Locator options = multiselect.locator("option");
        List<String> alltext = options.allInnerTexts();
        alltext.forEach(System.out::println);

        //Handled JQuery with single drop down
        page.navigate("https://www.lambdatest.com/selenium-playground/jquery-dropdown-search-demo");
        Locator country = page.locator("//span[@aria-labelledby=\"select2-country-container\"]");
        country.click();
        page.locator("//span[@class=\"select2-results\"]/ul/li", new Page.LocatorOptions().setHasText("New Zealand")).click();

        //Handled JQuery with multi select drop down
        Locator list = page.locator("//span[@class=\"select2-selection select2-selection--multiple\"]");
        list.click();

        String[] optionss = {"Indiana", "Minnesota", "Wisconsin"};
        for (String option : optionss) {
            page.locator("//span[@class=\"select2-results\"]/ul/li[contains(.,'" + option + "')]").click();
            list.click();
        }

        page.close();
        playwright.close();

    }


}
