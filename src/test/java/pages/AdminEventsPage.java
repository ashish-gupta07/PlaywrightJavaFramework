package pages;

import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class AdminEventsPage {
    Page page;
    private static final String event_Title = "#event-title-input";
    private static final String event_Description = "#admin-event-form textarea";
    private static final String event_Category = "Category";
    private static final String event_City = "City";
    private static final String event_Venue = "Venue";
    private static final String event_Date_Time = "Event Date & Time";
    private static final String event_Price = "Price ($)";
    private static final String event_Total_Sheet = "Total Seats";
    private static final String addEvent_Button = "#add-event-btn";
    private static final String createEvent_Confirmation = "Event created!";

    public AdminEventsPage(Page page) {
        this.page = page;
    }

    public void goTo(){
        page.navigate("https://eventhub.rahulshettyacademy.com/admin/events");
    }

    public void createEvent(String title, String description, String category, String city, String venue, String datetime, String price,
                            String totalsheet){
        page.locator(event_Title).fill(title); //- generate CSS by using ID
        page.locator(event_Description).fill(description); //- generate parent to child traverse CSS
        page.getByLabel(event_Category).selectOption(category);
        page.getByLabel(event_City).fill(city);
        page.getByLabel(event_Venue).fill(venue);
        page.getByLabel(event_Date_Time).fill(datetime);
        page.getByLabel(event_Price).fill(price);
        page.getByLabel(event_Total_Sheet).fill(totalsheet);
        page.locator(addEvent_Button).click();
        //Event created!
        assertThat(page.getByText(createEvent_Confirmation)).isVisible();
    }
}
