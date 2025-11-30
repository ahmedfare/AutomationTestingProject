package steps;

import io.cucumber.java.en.Given;
import org.junit.Assert;
import pages.CommonPage;
import pages.SubscriptionPage;

public class CommonSteps {
    private CommonPage commonPage;
    private SubscriptionPage subscriptionPage;

    public CommonSteps() {
        this.commonPage = new CommonPage();
        this.subscriptionPage = new SubscriptionPage();
    }

    @Given("the user is on the Homepage")
    public void the_user_is_on_the_homepage() {
        commonPage.navigateToHomepage();
        Assert.assertTrue("Homepage logo not displayed", commonPage.isLogoDisplayed());
    }

    @Given("the user is on the Homepage for subscription")
    public void the_user_is_on_the_homepage_for_subscription() {
        subscriptionPage.navigateToHomepage();
        System.out.println("Navigated to homepage for subscription test");
    }
}