package tests;

import com.microsoft.playwright.Locator;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.*;
import utils.DataProviderUtils;

import java.io.IOException;
import java.util.HashMap;

public class FWBuildDataDrivenTest extends FWTestBase {


    @DataProvider(name = "eventBookingData")
    public Object[][] evenBookingData() throws IOException{
       return DataProviderUtils.getJsonDataToMap("eventBookingData.json");
    }

    @Test(dataProvider = "eventBookingData",groups ={"Smoke","Regression"}, description = "Create Event -Book the event and verify if its booked")
        public void DemoTest(HashMap<String,String> data)
        {

            LoginPage loginPage = new LoginPage(page, base_url);
            DashboardPage dashboardPage = loginPage.logintoApplication();// login page already navigate to the dashbaord page
            dashboardPage.waitForEventsToLoad();
            AdminEventsPage adminEventsPage = new AdminEventsPage(page);
            adminEventsPage.goTo();
            adminEventsPage.createEvent(
                    data.get("titlePrefix"),
                    data.get("description"),
                    data.get("category"),
                    data.get("city"),
                    data.get("venue"),
                    data.get("dataTime"),
                    data.get("price"),
                    data.get("totalSeats")
            );

            EventsPage eventsPage = new EventsPage(page);
            eventsPage.goTo();
            eventsPage.waitForEventsToLoad();

            Locator targetCard = eventsPage.findEventCard(data.get("titlePrefix"));
            eventsPage.getSeatsCount(targetCard);
            BookingFormPage bookingFormPage = eventsPage.proceedToBookingEvent(targetCard);
            bookingFormPage.fillAndConfirm(
                    data.get("fullName"),
                    data.get("email"),
                    data.get("phone")
                    );




        }

        @AfterMethod
        public void tearDown(){

        }

    }

