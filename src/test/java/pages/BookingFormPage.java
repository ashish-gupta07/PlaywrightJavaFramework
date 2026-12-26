package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BookingFormPage {
    Page page;

    public BookingFormPage(Page page)
    {
        this.page =page;
    }

    public void fillAndConfirm(String fullname, String email, String phone)
    {
        page.getByLabel("Full Name").fill(fullname);
        page.locator("#customer-email").fill(email);
        page.getByPlaceholder("+91 98765 43210").fill(phone);
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Confirm Booking")).click();
        page.waitForTimeout(5000);
        assertThat(page.getByText("Your tickets are reserved.")).isVisible();
    }
}
