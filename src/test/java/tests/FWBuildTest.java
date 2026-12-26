package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import pages.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FWBuildTest extends FWTestBase {

    @Test(description = "Create Event -Book thar event and verify if its booked")
        public void DemoTest()
        {
            String eventsTitle = "Playwright Framework Test";

            LoginPage loginPage = new LoginPage(page, base_url);
            DashboardPage dashboardPage = loginPage.logintoApplication();// login page already navigate to the dashbaord page
            dashboardPage.waitForEventsToLoad();
            AdminEventsPage adminEventsPage = new AdminEventsPage(page);
            adminEventsPage.goTo();
            adminEventsPage.createEvent(
                    eventsTitle,
                    "AKG QA Meeting",
                    "Concert",
                    "LKO",
                    "Jankipuram, LKO",
                    "2026-12-29T11:30",
                    "1000",
                    "500"
            );

            EventsPage eventsPage = new EventsPage(page);
            eventsPage.goTo();
            eventsPage.waitForEventsToLoad();

            Locator targetCard = eventsPage.findEventCard(eventsTitle);
            eventsPage.getSeatsCount(targetCard);
            BookingFormPage bookingFormPage = eventsPage.proceedToBookingEvent(targetCard);
            bookingFormPage.fillAndConfirm(
                    "Ashish QA",
                    "Test@mailinator.com",
                    "9966854785"
                    );



            //Step 2 - Find the newly create event in the events page


            //Visibility of the card which we have added



        }

        @AfterMethod
        public void tearDown(){

        }

    }

