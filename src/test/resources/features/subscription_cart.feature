@Subscription @Cart
Feature: Cart Page Subscription Process
  As a user, I want to subscribe to newsletters from the cart page,
  So that I can receive updates while shopping.

  @SUBS_CART_TC_01
  Scenario: SUBS_CART_TC_01 - Verify subscription is processed with valid email on Cart Page
    Given the user is on the cart page for subscription
    When the user scrolls to the cart page subscription section
    And the user enters a valid email "carttest@example.com" in cart subscription
    And the user clicks the cart page submit button
    Then the subscription request should be processed

  @SUBS_CART_TC_02
  Scenario: SUBS_CART_TC_02 - Verify subscription is processed with invalid email on Cart Page
    Given the user is on the cart page for subscription
    When the user scrolls to the cart page subscription section
    And the user enters an invalid email "cartinvalid@xyz" in cart subscription
    And the user clicks the cart page submit button
    Then the subscription request should be processed

  @SUBS_CART_TC_03
  Scenario: SUBS_CART_TC_03 - Verify subscription is processed with empty email on Cart Page
    Given the user is on the cart page for subscription
    When the user scrolls to the cart page subscription section
    And the user leaves the cart page email field empty
    And the user clicks the cart page submit button
    Then the subscription request should be processed

  @SUBS_CART_TC_04
  Scenario: SUBS_CART_TC_04 - Verify subscription is processed with already registered email on Cart Page
    Given the user is on the cart page for subscription
    And the cart page email "carttest@example.com" is already registered
    When the user scrolls to the cart page subscription section
    And the user enters the already registered email in cart page
    And the user clicks the cart page submit button
    Then the subscription request should be processed