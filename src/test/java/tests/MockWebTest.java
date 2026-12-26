package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import utils.TestResources;

import java.io.IOException;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class MockWebTest {
    Playwright playwright;
    Page page;// page is globally initialize
    Browser browser;

    @BeforeMethod
    public void setup() {
        playwright = Playwright.create();
        //Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));
        //Browser browser = playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false));
        // Browser browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
        page.navigate("https://eventhub.rahulshettyacademy.com/login");
    }

    @Test(description = "Create Event -Book thar event and verify if its booked")
    public void DemoTest() throws IOException {
        System.out.println(page.title());
        assertThat(page).hasTitle("EventHub — Discover & Book Events");
        //page.getByLabel("Email").fill("qatest1@mailinator.com");
        page.getByPlaceholder("you@email.com").fill("coolashish1993@gmail.com");
        page.getByLabel("Password").fill("M2n1shlko@123");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("sign In")).click();
        assertThat(page.getByRole(AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();

        String sixEvents = TestResources.readJson("events_6.json");
        page.route("**/api/events**", route -> route.fulfill(
                new Route.FulfillOptions().setContentType("application/json").setBody(sixEvents)
        ));

        page.navigate("https://eventhub.rahulshettyacademy.com/events");

        Locator eventscard = page.getByTestId("event-card");
        assertThat(eventscard.first()).isVisible();

        Assert.assertEquals(eventscard.count(), 6);
        assertThat(page.locator(".mx-1").first()).isVisible(); // Check the banner is visible or not
        page.waitForTimeout(10000);

        String fourEvents = TestResources.readJson("events_4.json");
        page.route("**/api/events**", route -> route.fulfill(
                new Route.FulfillOptions().setContentType("application/json").setBody(fourEvents)
        ));

        page.navigate("https://eventhub.rahulshettyacademy.com/events");

        Locator eventscard2 = page.getByTestId("event-card");
        assertThat(eventscard2.first()).isVisible();

        Assert.assertEquals(eventscard2.count(), 4);
        assertThat(page.locator(".mx-1").first()).isHidden();
        page.waitForTimeout(10000);
    }

    @Test
    public void routeResumeFunctionality(){

        System.out.println(page.title());
        assertThat(page).hasTitle("EventHub — Discover & Book Events");
        //page.getByLabel("Email").fill("qatest1@mailinator.com");
        page.getByPlaceholder("you@email.com").fill("coolashish1993@gmail.com");
        page.getByLabel("Password").fill("M2n1shlko@123");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("sign In")).click();
        assertThat(page.getByRole(AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();

        // routeresume
        page.getByTestId("nav-bookings").click();

        page.route("**/api/bookings**", route -> route.resume(
                new Route.ResumeOptions().setUrl("https://api.eventhub.rahulshettyacademy.com/api/bookings/110014"))
        );

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("View Details")).first().click();
        assertThat(page.getByText("Booking not found")).isVisible();


    }

}
