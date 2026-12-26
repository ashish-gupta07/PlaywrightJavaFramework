package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginPage {
    Page page;
    String base_url;
    private static final String email_placeholder = "you@email.com";
    private static final String password_placeholder = "Password";


    public LoginPage(Page page, String baseUrl) {
        this.page = page;
        this.base_url = baseUrl;
    }

    public DashboardPage logintoApplication(){

        page.navigate(base_url);
        System.out.println(page.title());
        assertThat(page).hasTitle("EventHub — Discover & Book Events");
        //page.getByLabel("Email").fill("qatest1@mailinator.com");
        page.getByPlaceholder(email_placeholder).fill("coolashish1993@gmail.com");
        page.getByLabel(password_placeholder).fill("M2n1shlko@123");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("sign In")).click();

        DashboardPage dashboardPage = new DashboardPage(page);
        return dashboardPage;
    }


}
