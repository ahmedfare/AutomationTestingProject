@Scroll
Feature: Page Scrolling Behavior
  As a user, I want to scroll the page
  So that I can view all content

  @VSCR_TC_01
  Scenario: Verify basic scrolling functionality
    Given the user is on the Homepage
    And the page has scrollable content
    When the user scrolls down and up using mouse wheel or trackpad
    Then the page should scroll smoothly in both directions

  @VSCR_TC_02
  Scenario: Verify scrolling to bottom
    Given the user is on the Homepage
    And the page has scrollable content
    When the user scrolls to the bottom of the page
    Then the user should reach the bottom of the page

  @VSCR_TC_03
  Scenario: Verify scrolling to top
    Given the user is on the Homepage
    And the page has scrollable content
    When the user scrolls to the top of the page
    Then the user should reach the top of the page