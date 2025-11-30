@Recommended
Feature: Recommended Items Carousel
  As a user, I want to browse recommended products,
  So that I can discover more items to purchase.

  @REC_SC_TC_01
  Scenario: REC_SC_TC_01 - Verify that the "Recommended Items" carousel moves to the next set When the user clicks the right arrow
    Given the user is on the Homepage
    And the "Recommended Items" section is visible
    When the user clicks the right arrow in the Recommended Items carousel
    Then the carousel should move to the next set of items

  @REC_SC_TC_02
  Scenario: REC_SC_TC_02 - Verify that the "Recommended Items" carousel moves to the previous set When the user clicks the left arrow
    Given the user is on the Homepage
    And the "Recommended Items" section is visible
    And the user is not on the first set
    When the user clicks the left arrow in the Recommended Items carousel
    Then the carousel should move to the previous set of items