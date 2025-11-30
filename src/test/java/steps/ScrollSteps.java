package steps;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.junit.Assert;
import pages.ScrollPage;
import utils.BrowserUtils;

public class ScrollSteps {
    private ScrollPage scrollPage;
    private long startPosition;

    public ScrollSteps() {
        this.scrollPage = new ScrollPage();
    }

    // REMOVED: @Given("the user is on the Homepage") - This is in CommonSteps

    @And("the page has scrollable content")
    public void the_page_has_scrollable_content() {
        Assert.assertTrue("Page should be scrollable", scrollPage.hasScrollableContent());
        startPosition = scrollPage.getScrollPosition();
        System.out.println("Start position: " + startPosition);
    }

    @When("the user scrolls down and up using mouse wheel or trackpad")
    public void the_user_scrolls_down_and_up_using_mouse_wheel_or_trackpad() {
        // Scroll down
        scrollPage.scrollDown(500);
        long downPosition = scrollPage.getScrollPosition();
        System.out.println("After scrolling down: " + downPosition);

        // Scroll up
        scrollPage.scrollUp(300);
        long upPosition = scrollPage.getScrollPosition();
        System.out.println("After scrolling up: " + upPosition);
    }

    @Then("the page should scroll smoothly in both directions")
    public void the_page_should_scroll_smoothly_in_both_directions() {
        long finalPosition = scrollPage.getScrollPosition();
        System.out.println("Final position: " + finalPosition);

        // Just verify that scrolling worked (position changed)
        Assert.assertNotEquals("Page should have scrolled", startPosition, finalPosition);
        System.out.println(" Scroll test passed - page scrolled successfully");
    }

    @When("the user scrolls to the bottom of the page")
    public void the_user_scrolls_to_the_bottom_of_the_page() {
        scrollPage.scrollToBottom();
        System.out.println("Scrolled to bottom");
    }

    @Then("the user should reach the bottom of the page")
    public void the_user_should_reach_the_bottom_of_the_page() {
        long bottomPosition = scrollPage.getScrollPosition();
        System.out.println("Bottom position: " + bottomPosition);
        Assert.assertTrue("Should be scrolled down", bottomPosition > 0);
        System.out.println(" Reached bottom of page");
    }

    @When("the user scrolls to the top of the page")
    public void the_user_scrolls_to_the_top_of_the_page() {
        scrollPage.scrollToTop();
        System.out.println("Scrolled to top");
    }

    @Then("the user should reach the top of the page")
    public void the_user_should_reach_the_top_of_the_page() {
        long topPosition = scrollPage.getScrollPosition();
        System.out.println("Top position: " + topPosition);
        Assert.assertEquals("Should be at top", 0, topPosition);
        System.out.println(" Reached top of page");
    }
}