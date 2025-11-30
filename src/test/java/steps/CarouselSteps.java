package steps;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.junit.Assert;
import pages.CarouselPage;
import utils.BrowserUtils;

public class CarouselSteps {
    private CarouselPage carouselPage;
    private String previousSlideText;
    private String previousSlideHeading;
    private int previousSlideIndex;

    public CarouselSteps() {
        this.carouselPage = new CarouselPage();
    }

    @And("the main carousel is visible")
    public void the_main_carousel_is_visible() {
        Assert.assertTrue("Carousel is not visible", carouselPage.isCarouselPresent());
        carouselPage.printCarouselInfo();
    }

    @And("the user is not on the first item")
    public void the_user_is_not_on_the_first_item() {
        // Store current state
        previousSlideIndex = carouselPage.getActiveSlideIndex();
        previousSlideText = carouselPage.getActiveSlideText();
        previousSlideHeading = carouselPage.getActiveSlideHeading();

        System.out.println("Current slide index: " + previousSlideIndex);

        // If on first item, navigate to a different slide using dot indicators
        if (previousSlideIndex == 0) {
            System.out.println("On first item, moving to second slide using dot indicator...");
            carouselPage.clickDotIndicator(1); // Click second dot
            BrowserUtils.wait(2);

            // Verify we moved away from first item
            int newIndex = carouselPage.getActiveSlideIndex();
            Assert.assertTrue("User is still on first item after navigation", newIndex > 0);

            // Update previous state after movement
            previousSlideIndex = newIndex;
            previousSlideText = carouselPage.getActiveSlideText();
            previousSlideHeading = carouselPage.getActiveSlideHeading();
        } else {
            System.out.println("Already not on first item (index: " + previousSlideIndex + ")");
            Assert.assertTrue("User is still on first item", carouselPage.isNotOnFirstItem());
        }
    }

    @When("the user clicks the right arrow")
    public void the_user_clicks_the_right_arrow() {
        previousSlideIndex = carouselPage.getActiveSlideIndex();
        previousSlideText = carouselPage.getActiveSlideText();
        previousSlideHeading = carouselPage.getActiveSlideHeading();

        System.out.println("Clicking right arrow from index: " + previousSlideIndex);
        carouselPage.clickRightArrow();
        carouselPage.waitForSlideTransition(previousSlideIndex);
        BrowserUtils.wait(1);
    }

    @When("the user clicks the left arrow")
    public void the_user_clicks_the_left_arrow() {
        previousSlideIndex = carouselPage.getActiveSlideIndex();
        previousSlideText = carouselPage.getActiveSlideText();
        previousSlideHeading = carouselPage.getActiveSlideHeading();

        System.out.println("Clicking left arrow from index: " + previousSlideIndex);
        carouselPage.clickLeftArrow();
        carouselPage.waitForSlideTransition(previousSlideIndex);
        BrowserUtils.wait(1);
    }

    @When("the user clicks on a dot indicator")
    public void the_user_clicks_on_a_dot_indicator() {
        previousSlideIndex = carouselPage.getActiveSlideIndex();
        previousSlideText = carouselPage.getActiveSlideText();
        previousSlideHeading = carouselPage.getActiveSlideHeading();

        // Click on a different dot (not the current active one)
        int totalIndicators = carouselPage.getTotalIndicators();
        if (totalIndicators > 1) {
            int targetIndex = (previousSlideIndex + 1) % totalIndicators;
            System.out.println("Clicking dot indicator from index " + previousSlideIndex + " to index " + targetIndex);
            carouselPage.clickDotIndicator(targetIndex);
            BrowserUtils.wait(1);
        } else {
            throw new RuntimeException("Not enough dot indicators available");
        }
    }

    @Then("the carousel should move to the next item")
    public void the_carousel_should_move_to_the_next_item() {
        int currentSlideIndex = carouselPage.getActiveSlideIndex();
        String currentSlideText = carouselPage.getActiveSlideText();
        String currentSlideHeading = carouselPage.getActiveSlideHeading();

        System.out.println("=== Right Arrow Navigation Result ===");
        System.out.println("Previous index: " + previousSlideIndex + " -> Current index: " + currentSlideIndex);
        System.out.println("Previous heading: " + previousSlideHeading);
        System.out.println("Current heading: " + currentSlideHeading);

        // Verify index changed (handle circular carousel)
        if (previousSlideIndex < carouselPage.getTotalSlides() - 1) {
            Assert.assertEquals("Carousel did not move to next item",
                    previousSlideIndex + 1, currentSlideIndex);
        } else {
            // If on last slide, next should go to first slide (index 0)
            Assert.assertEquals("Carousel did not wrap around to first item",
                    0, currentSlideIndex);
        }

        // Verify right arrow is still functional
        Assert.assertTrue("Right arrow is not enabled after navigation",
                carouselPage.isRightArrowEnabled());

        System.out.println(" Right arrow navigation test passed");
    }

    @Then("the carousel should move to the previous item")
    public void the_carousel_should_move_to_the_previous_item() {
        int currentSlideIndex = carouselPage.getActiveSlideIndex();
        String currentSlideText = carouselPage.getActiveSlideText();
        String currentSlideHeading = carouselPage.getActiveSlideHeading();

        System.out.println("=== Left Arrow Navigation Result ===");
        System.out.println("Previous index: " + previousSlideIndex + " -> Current index: " + currentSlideIndex);
        System.out.println("Previous heading: " + previousSlideHeading);
        System.out.println("Current heading: " + currentSlideHeading);

        // Verify index changed (handle circular carousel)
        if (previousSlideIndex > 0) {
            Assert.assertEquals("Carousel did not move to previous item",
                    previousSlideIndex - 1, currentSlideIndex);
        } else {
            // If on first slide, previous should go to last slide
            int lastIndex = carouselPage.getTotalSlides() - 1;
            Assert.assertEquals("Carousel did not wrap around to last item",
                    lastIndex, currentSlideIndex);
        }

        // Verify left arrow is still functional
        Assert.assertTrue("Left arrow is not enabled after navigation",
                carouselPage.isLeftArrowEnabled());

        System.out.println(" Left arrow navigation test passed");
    }

    @Then("the slide should change to the selected item")
    public void the_slide_should_change_to_the_selected_item() {
        int currentSlideIndex = carouselPage.getActiveSlideIndex();
        String currentSlideText = carouselPage.getActiveSlideText();
        String currentSlideHeading = carouselPage.getActiveSlideHeading();

        System.out.println("=== Dot Indicator Navigation Result ===");
        System.out.println("Previous index: " + previousSlideIndex + " -> Current index: " + currentSlideIndex);
        System.out.println("Previous heading: " + previousSlideHeading);
        System.out.println("Current heading: " + currentSlideHeading);

        // Verify index changed
        Assert.assertNotEquals("Carousel did not change slides - same index",
                previousSlideIndex, currentSlideIndex);

        System.out.println(" Dot indicator navigation test passed");
    }
}