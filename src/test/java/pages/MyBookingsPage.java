package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.util.regex.Pattern;

public class MyBookingsPage {
    private final Page page;

    public MyBookingsPage(Page page) {
        this.page = page;
    }

    public void goTo() {
        page.getByTestId("nav-bookings").click();
    }

    public void waitForBookingsToLoad() {
        assertThat(page).hasURL(Pattern.compile(".*/bookings$"));
        assertThat(page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setName("My Bookings")).first()).isVisible();
    }

    public String getFirstBookingId() {
        return page.getByText(Pattern.compile("^#\\d+$")).first().innerText();
    }

    public void viewFirstBookingDetails() {
        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("View Details")).first().click();
    }

    public void verifyBookingDetailsPage(String bookingId) {
        assertThat(page).hasURL(Pattern.compile(".*/bookings/[^/]+$"));
        assertThat(page.getByText(bookingId)).isVisible();
    }

    public void cancelCurrentBooking() {
        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Cancel Booking")).click();
        assertThat(page.getByText("Cancel this booking?")).isVisible();
        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Yes, cancel it")).click();
    }

    public void verifyCancelledAndRecordRemoved(String bookingId) {
        assertThat(page).hasURL(Pattern.compile(".*/bookings$"));
        assertThat(page.getByText("Booking cancelled successfully")).isVisible();

        Locator removedBooking = page.getByText(bookingId);
        removedBooking.waitFor(new Locator.WaitForOptions()
                .setState(com.microsoft.playwright.options.WaitForSelectorState.DETACHED));
        assertThat(removedBooking).hasCount(0);
    }
}

