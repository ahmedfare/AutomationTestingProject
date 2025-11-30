@Subscription @Home
Feature: Home Page Subscription Process
  As a user, I want to subscribe to newsletters from the home page,
  So that I can receive updates and promotions.

  @SUBS_HP_TC_01
  Scenario: SUBS_HP_TC_01 - Verify successful subscription with valid email on Home Page
    Given the user is on the Homepage for subscription
    When the user scrolls to the home page subscription section
    And the user enters a valid email "test@example.com" in home subscription
    And the user clicks the home page submit button
    Then the home page success message "You have been successfully subscribed!" should be visible

  @SUBS_HP_TC_02
  Scenario: SUBS_HP_TC_02 - Verify invalid email format error on Home Page
    Given the user is on the Homepage for subscription
    When the user scrolls to the home page subscription section
    And the user enters an invalid email "abc@xyz" in home subscription
    And the user clicks the home page submit button
    Then a home page error message indicating invalid email format should be visible

  @SUBS_HP_TC_03
  Scenario: SUBS_HP_TC_03 - Verify empty email field validation on Home Page
    Given the user is on the Homepage for subscription
    When the user scrolls to the home page subscription section
    And the user leaves the home page email field empty
    And the user clicks the home page submit button
    Then home page submission should be blocked or an error message should be shown

  @SUBS_HP_TC_04
  Scenario: SUBS_HP_TC_04 - Verify already registered email error on Home Page
    Given the user is on the Homepage for subscription
    And the home page email "test@example.com" is already registered
    When the user scrolls to the home page subscription section
    And the user enters the already registered email in home page
    And the user clicks the home page submit button
    Then the home page error message "Email Address already exist!" should be visible