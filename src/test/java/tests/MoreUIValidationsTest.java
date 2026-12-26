package tests;

import com.microsoft.playwright.*;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MoreUIValidationsTest {
    Playwright playwright;
    Browser browser;
    BrowserContext context;
    Page page;

@BeforeMethod
    public void setup(){
    playwright = Playwright.create();
    browser = playwright.chromium().launch();
    context = browser.newContext();
    page = context.newPage();
    page.navigate("https://rahulshettyacademy.com/loginpagePractise/");
}

@Test
    public void ChildWindowHandle(){

    Locator blinkingTexts = page.locator(".blinkingText");
    Page newpage = context.waitForPage(() ->blinkingTexts.first().click());
    newpage.waitForLoadState();
}

}


