package tests;

import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import pages.MyBookingsPage;

public class CancelBookingTest extends FWTestBase {

    @Test(groups = {"Smoke", "Regression"},
            description = "Cancel the first available booking and verify it disappears")
    public void cancelFirstAvailableBooking() {
        LoginPage loginPage = new LoginPage(page, base_url);
        DashboardPage dashboardPage = loginPage.logintoApplication();
        dashboardPage.waitForEventsToLoad();

        MyBookingsPage myBookingsPage = new MyBookingsPage(page);
        myBookingsPage.goTo();
        myBookingsPage.waitForBookingsToLoad();

        String bookingId = myBookingsPage.getFirstBookingId();
        myBookingsPage.viewFirstBookingDetails();
        myBookingsPage.verifyBookingDetailsPage(bookingId);

        myBookingsPage.cancelCurrentBooking();
        myBookingsPage.verifyCancelledAndRecordRemoved(bookingId);
    }
}

