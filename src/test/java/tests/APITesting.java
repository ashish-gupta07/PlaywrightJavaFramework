package tests;

import com.jayway.jsonpath.JsonPath;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.List;


public class APITesting {

    @Test
    public void e2eAPITesting(){

        HashMap<Object,Object> loginPayLoad  = new HashMap<>();
        loginPayLoad.put("email", "coolashish1993@gmail.com");
        loginPayLoad.put("password", "M2n1shlko@123");

        Playwright playwright = Playwright.create();
        APIRequestContext apiRequest = playwright.request().newContext();
        APIResponse LoginResponse = apiRequest.post("https://api.eventhub.rahulshettyacademy.com/api/auth/login",
                RequestOptions.create().setData(loginPayLoad));
        Assert.assertTrue(LoginResponse.ok());
        System.out.println(LoginResponse.text());

        String token = JsonPath.read(LoginResponse.text(), "$.token");
        System.out.println("Login success "+token);

        //create Event
        String eventTitle = "Playwright API Testing";
        HashMap<Object,Object> createEventPayLoad  = new HashMap<>();
        createEventPayLoad.put("title", eventTitle);
        createEventPayLoad.put("description", "Test event chrishmas");
        createEventPayLoad.put("category", "Festival");
        createEventPayLoad.put("venue", "Lucknow");
        createEventPayLoad.put("city", "Lucknow");
        createEventPayLoad.put("eventDate", "2026-12-25T13:00:00.000Z");
        createEventPayLoad.put("price", 10);
        createEventPayLoad.put("totalSeats", 100);

        APIResponse eventResponse = apiRequest.post("https://api.eventhub.rahulshettyacademy.com/api/events",
                RequestOptions.create().setHeader("Authorization", "Bearer "+token)
                        .setData(createEventPayLoad));
        Assert.assertTrue(eventResponse.ok(), "Create Event API should succeed");

        Integer eventid = JsonPath.read(eventResponse.text(), "$.data.id");
        System.out.println("Event created and the Id is:  "+eventid);

        //Get Event
        APIResponse retrieveEvents = apiRequest.get("https://api.eventhub.rahulshettyacademy.com/api/events",
                RequestOptions.create().setHeader("Authorization", "Bearer "+token )
                .setQueryParam("page","1").setQueryParam("limit", "12"));
        Assert.assertTrue(retrieveEvents.ok(), "Events Retrieval API should succeed");

        //Now we check the generated Event ID is present in the getevents list.
        List<Integer> allEventsID =  JsonPath.read(retrieveEvents.text(), "$.data[*].id");
        System.out.println("All Events ID: "+ allEventsID);
        Assert.assertTrue(allEventsID.contains(eventid));

        //Delete Events
        APIResponse deleteEventID = apiRequest.delete("https://api.eventhub.rahulshettyacademy.com/api/events/" +eventid,
                RequestOptions.create().setHeader("Authorization", "Bearer "+token));
        Assert.assertTrue(deleteEventID.ok());

        // Call again GET Events to check deleted Event ID is not present in the list
        APIResponse listafterDeleteEventID = apiRequest.get("https://api.eventhub.rahulshettyacademy.com/api/events", RequestOptions.create().setHeader("Authorization", "Bearer "+token)
                .setQueryParam("page","1").setQueryParam("limit", "12"));
        List<Integer> allEventsIDList2 = JsonPath.read(listafterDeleteEventID.text(), "$.data[*].id");
        System.out.println("All Events ID After Delete an Event ID: "+allEventsIDList2);
        Assert.assertFalse(allEventsIDList2.contains(deleteEventID));
    }
}
