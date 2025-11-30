@Carousel
Feature: Carousel Functionality Tests
  Test the main carousel functionality including arrows and dot indicators

  @SCR_TC_01
  Scenario: SCR_TC_01 - Verify that the main carousel moves to the next item When the user clicks the right arrow
    Given the user is on the Homepage
    And the main carousel is visible
    When the user clicks the right arrow
    Then the carousel should move to the next item

  @SCR_TC_02
  Scenario: SCR_TC_02 - Verify that the main carousel moves to the previous item When the user clicks the left arrow
    Given the user is on the Homepage
    And the main carousel is visible
    And the user is not on the first item
    When the user clicks the left arrow
    Then the carousel should move to the previous item

  @SCR_TC_03
  Scenario: SCR_TC_03 - Verify that the slide changes to the correct, selected item When a user clicks on one of the dot indicators
    Given the user is on the Homepage
    And the main carousel is visible
    When the user clicks on a dot indicator
    Then the slide should change to the selected item