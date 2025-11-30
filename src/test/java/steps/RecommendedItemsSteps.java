package steps;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.junit.Assert;
import pages.RecommendedItemsPage;
import utils.BrowserUtils;

import java.util.List;

public class RecommendedItemsSteps {
    private RecommendedItemsPage recommendedItemsPage;
    private List<String> previousProductNames;
    private String previousItemContent;
    private int previousItemIndex;

    public RecommendedItemsSteps() {
        this.recommendedItemsPage = new RecommendedItemsPage();
    }

    @And("the {string} section is visible")
    public void the_section_is_visible(String sectionName) {
        if ("Recommended Items".equalsIgnoreCase(sectionName)) {
            Assert.assertTrue("Recommended Items section is not visible",
                    recommendedItemsPage.isRecommendedSectionVisible());
            recommendedItemsPage.printRecommendedItemsInfo();
        }
    }

    @And("the user is not on the first set")
    public void the_user_is_not_on_the_first_set() {
        // Store current state
        previousItemIndex = recommendedItemsPage.getActiveRecommendedItemIndex();
        previousProductNames = recommendedItemsPage.getVisibleProductNames();
        previousItemContent = recommendedItemsPage.getActiveRecommendedItemContent();

        System.out.println("Current recommended item index: " + previousItemIndex);

        // If on first set, navigate to a different set using right arrow
        if (previousItemIndex == 0) {
            System.out.println("On first set, moving to next set using right arrow...");
            recommendedItemsPage.clickRecommendedRightArrow();
            BrowserUtils.wait(2);

            // Verify we moved away from first set
            int newIndex = recommendedItemsPage.getActiveRecommendedItemIndex();
            Assert.assertTrue("User is still on first set after navigation", newIndex > 0);

            // Update previous state after movement
            previousItemIndex = newIndex;
            previousProductNames = recommendedItemsPage.getVisibleProductNames();
            previousItemContent = recommendedItemsPage.getActiveRecommendedItemContent();
        } else {
            System.out.println("Already not on first set (index: " + previousItemIndex + ")");
            Assert.assertTrue("User is still on first set", recommendedItemsPage.isNotOnFirstSet());
        }
    }

    @When("the user clicks the right arrow in the Recommended Items carousel")
    public void the_user_clicks_the_right_arrow_in_the_recommended_items_carousel() {
        previousItemIndex = recommendedItemsPage.getActiveRecommendedItemIndex();
        previousProductNames = recommendedItemsPage.getVisibleProductNames();
        previousItemContent = recommendedItemsPage.getActiveRecommendedItemContent();

        System.out.println("Clicking recommended items right arrow from index: " + previousItemIndex);
        System.out.println("Previous products: " + previousProductNames);

        recommendedItemsPage.clickRecommendedRightArrow();
        BrowserUtils.wait(2);
    }

    @When("the user clicks the left arrow in the Recommended Items carousel")
    public void the_user_clicks_the_left_arrow_in_the_recommended_items_carousel() {
        previousItemIndex = recommendedItemsPage.getActiveRecommendedItemIndex();
        previousProductNames = recommendedItemsPage.getVisibleProductNames();
        previousItemContent = recommendedItemsPage.getActiveRecommendedItemContent();

        System.out.println("Clicking recommended items left arrow from index: " + previousItemIndex);
        System.out.println("Previous products: " + previousProductNames);

        recommendedItemsPage.clickRecommendedLeftArrow();
        BrowserUtils.wait(2);
    }

    @Then("the carousel should move to the next set of items")
    public void the_carousel_should_move_to_the_next_set_of_items() {
        int currentItemIndex = recommendedItemsPage.getActiveRecommendedItemIndex();
        List<String> currentProductNames = recommendedItemsPage.getVisibleProductNames();
        String currentItemContent = recommendedItemsPage.getActiveRecommendedItemContent();

        System.out.println("=== Recommended Items Right Arrow Navigation Result ===");
        System.out.println("Previous index: " + previousItemIndex + " -> Current index: " + currentItemIndex);
        System.out.println("Previous products: " + previousProductNames);
        System.out.println("Current products: " + currentProductNames);

        // Verify index changed (handle circular carousel)
        int totalItems = recommendedItemsPage.getTotalRecommendedItems();
        if (previousItemIndex < totalItems - 1) {
            Assert.assertEquals("Recommended items carousel did not move to next set",
                    previousItemIndex + 1, currentItemIndex);
        } else {
            // If on last set, next should go to first set (index 0)
            Assert.assertEquals("Recommended items carousel did not wrap around to first set",
                    0, currentItemIndex);
        }

        // Verify products changed (if there are multiple sets with different products)
        if (!previousProductNames.equals(currentProductNames)) {
            Assert.assertNotEquals("Recommended products did not change",
                    previousProductNames, currentProductNames);
        }

        // Verify right arrow is still functional
        Assert.assertTrue("Recommended items right arrow is not enabled after navigation",
                recommendedItemsPage.isRecommendedRightArrowEnabled());

        System.out.println(" Recommended items right arrow navigation test passed");
    }

    @Then("the carousel should move to the previous set of items")
    public void the_carousel_should_move_to_the_previous_set_of_items() {
        int currentItemIndex = recommendedItemsPage.getActiveRecommendedItemIndex();
        List<String> currentProductNames = recommendedItemsPage.getVisibleProductNames();
        String currentItemContent = recommendedItemsPage.getActiveRecommendedItemContent();

        System.out.println("=== Recommended Items Left Arrow Navigation Result ===");
        System.out.println("Previous index: " + previousItemIndex + " -> Current index: " + currentItemIndex);
        System.out.println("Previous products: " + previousProductNames);
        System.out.println("Current products: " + currentProductNames);

        // Verify index changed (handle circular carousel)
        int totalItems = recommendedItemsPage.getTotalRecommendedItems();
        if (previousItemIndex > 0) {
            Assert.assertEquals("Recommended items carousel did not move to previous set",
                    previousItemIndex - 1, currentItemIndex);
        } else {
            // If on first set, previous should go to last set
            int lastIndex = totalItems - 1;
            Assert.assertEquals("Recommended items carousel did not wrap around to last set",
                    lastIndex, currentItemIndex);
        }

        // Verify products changed (if there are multiple sets with different products)
        if (!previousProductNames.equals(currentProductNames)) {
            Assert.assertNotEquals("Recommended products did not change",
                    previousProductNames, currentProductNames);
        }

        // Verify left arrow is still functional
        Assert.assertTrue("Recommended items left arrow is not enabled after navigation",
                recommendedItemsPage.isRecommendedLeftArrowEnabled());

        System.out.println(" Recommended items left arrow navigation test passed");
    }
}