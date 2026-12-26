package tests;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.BeforeMethod;

import utils.TestResources;
import java.io.IOException;
import java.util.Properties;


public class FWTestBase {

    Playwright playwright;
    Page page;// page is globally initialize
    Browser browser;
    String base_url;

    @BeforeMethod(alwaysRun = true)
    public void setup() throws IOException {

        Properties prop = TestResources.properties("Config.properties");
        String browserName = System.getProperty("browser", prop.getProperty("browser"));
        String envName = System.getProperty("env", prop.getProperty("env"));
        playwright = Playwright.create();

        if("firefox".equals(browserName)){
            browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
        } else if ("safari".equals(browserName)) {
            browser = playwright.webkit().launch();
        }else {
            browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        }

        page = browser.newPage();
        page.setDefaultTimeout(5000);
        base_url = prop.getProperty(envName+".baseURL");

    }
}
