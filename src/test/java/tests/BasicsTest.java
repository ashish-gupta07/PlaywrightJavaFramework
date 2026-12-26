package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BasicsTest {

    Playwright playwright;
    Page page;// page is globally initialize
    Browser browser;

    @BeforeMethod
    public void setup(){
        playwright = Playwright.create();
        //Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));
        //Browser browser = playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false));
        // Browser browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
        page.navigate("https://eventhub.rahulshettyacademy.com/login");
    }

    @Test(description = "Create Event -Book thar event and verify if its booked")
    public void DemoTest()
    {
        System.out.println(page.title());
        assertThat(page).hasTitle("EventHub — Discover & Book Events");
        //page.getByLabel("Email").fill("qatest1@mailinator.com");
        page.getByPlaceholder("you@email.com").fill("coolashish1993@gmail.com");
        page.getByLabel("Password").fill("M2n1shlko@123");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("sign In")).click();
        assertThat(page.getByRole(AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();
        page.navigate("https://eventhub.rahulshettyacademy.com/admin/events");

        page.locator("#event-title-input").fill("QA Summit AKG"); //- generate CSS by using ID
        page.locator("#admin-event-form textarea").fill("AKG QA Meeting"); //- generate parent to child traverse CSS
        page.getByLabel("Category").selectOption("Concert");
        page.getByLabel("City").fill("LKO");
        page.getByLabel("Venue").fill("Jankipuram, LKO");
        page.getByLabel("Event Date & Time").fill("2026-12-29T11:30");
        page.getByLabel("Price ($)").fill("1000");
        page.getByLabel("Total Seats").fill("500");
        page.locator("#add-event-btn").click();
        //Event created!
        assertThat(page.getByText("Event created!")).isVisible();

        //Step 2 - Find the newly create event in the events page
        page.locator("#nav-events").click();
        Locator eventscard = page.getByTestId("event-card"); //{loc1,loc2, loc3, loc4}
        System.out.println(eventscard.count());
        //Visibility of the card which we have added
        Locator targetCard = eventscard.filter(new Locator.FilterOptions().setHasText("QA Summit AKG"));
        assertThat(targetCard).isVisible();
        String seatsText = targetCard.getByText("seats").innerText();
        System.out.println(seatsText);
        targetCard.getByTestId("book-now-btn").click();
    }

    @AfterMethod
    public void tearDown(){

    }

}
