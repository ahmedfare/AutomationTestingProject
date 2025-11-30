Feature: Products page tests for automationexercise.com

  Background:
    Given the user opens the home page

  @TC_PROD_001
  Scenario: Verify that the Products page displays core UI components
    When the user navigates to the products page
    Then the products page should be visible
  @RunMe
  @TC_PROD_002
  Scenario: Verify search returns relevant product results
    Given the user is on the products page
    When the user searches for "T-Shirt"
    Then each returned product title should contain "T-Shirt" or "Top"

  @TC_PROD_003
  Scenario: Verify that invalid search returns no products
    Given the user is on the products page
    When the user searches for "@#$%^&*"
    Then no products should be returned

  @TC_PROD_004
  Scenario: Verify empty search preserves product list
    Given the user is on the products page
    When the user searches for ""
    Then the products grid should remain visible

  @TC_PROD_005
  Scenario: Verify that applying a brand filter displays only that brand
    Given the user is on the products page
    When the user filters by brand "POLO"
    Then the URL should indicate brand_products

  @TC_PROD_006
  Scenario: Verify displayed count after filtering by brand
    Given the user is on the products page
    When the user filters by brand "H&M"
    Then filtered products count should be greater than 0

  @TC_PROD_007
  Scenario: Verify Product Details page opens correctly
    Given the user is on the products page
    When the user opens product details by index 2
    Then the product details page should be visible

  @TC_PROD_008
  Scenario: Verify Add to cart shows confirmation modal
    Given the user is on the products page
    When the user adds product index 10 to cart from grid
    Then the add-to-cart modal should be displayed and user can continue shopping

  @TC_PROD_009
  Scenario: Verify View Cart shows added product
    Given the user is on the products page
    When the user adds product index 10 to cart and navigates to cart
    Then the cart should contain at least one item

  @TC_PROD_010
  Scenario: Verify incrementing quantity from product details
    Given the user is on the products page
    When the user opens product details by index 10
    And sets quantity to "1" and increments quantity
    Then quantity value should be greater than 1

  @TC_PROD_011
  Scenario: Verify decrementing quantity from product details
    Given the user is on the products page
    When the user opens product details by index 10
    And sets quantity to "2" and decrements quantity
    Then quantity value should equal "1"

  @TC_PROD_012
  Scenario: Verify manually entering quantity and add to cart
    Given the user is on the products page
    When the user opens product details by index 10
    And sets quantity to "3" and adds to cart from details
    Then (optional) cart should reflect that quantity

  @TC_PROD_013
  Scenario: Verify entering zero quantity behavior
    Given the user is on the products page
    When the user opens product details by index 10
    And sets quantity to "0" and attempts to add to cart
    Then quantity validation should be present or value handled by system

  @TC_PROD_014
  Scenario: Verify decimal quantity input validation
    Given the user is on the products page
    When the user opens product details by index 10
    And sets quantity to "2.3" and attempts to add to cart
    Then quantity validation message should be shown

  @TC_PROD_015
  Scenario: Verify negative quantity input validation
    Given the user is on the products page
    When the user opens product details by index 0
    And sets quantity to "-3" and attempts to add to cart
    Then quantity validation message should be shown

  @TC_PROD_016
  Scenario: Verify valid review submission
    Given the user is on the products page
    When the user opens product details by index 10
    And submits a review with name "Mohamed", email "mohamed@test.com", comment "Great Product!"
    Then (optional) a success message or moderation notice should appear

  @TC_PROD_017
  Scenario: Verify invalid characters in review name are validated
    Given the user is on the products page
    When the user opens product details by index 1
    And attempts to submit a review with name "$%#12"
    Then name field validation message should be present

  @TC_PROD_018
  Scenario: Verify invalid email format with symbols is validated
    Given the user is on the products page
    When the user opens product details by index 0
    And attempts to submit a review with email "name@$gmail.com"
    Then email field validation message should be present

  @TC_PROD_019
  Scenario: Verify review email missing '@' is validated
    Given the user is on the products page
    When the user opens product details by index 0
    And attempts to submit a review with email "namegmail.com"
    Then email field validation message should be present

  @TC_PROD_020
  Scenario: Verify subscribing with a valid email shows success
    Given the user is on the products page
    When the user subscribes with "mohamed@test.com"
    Then subscription should show a success confirmation

  @TC_PROD_021
  Scenario: Verify empty subscription triggers validation
    Given the user is on the products page
    When the user subscribes with ""
    Then subscription validation message should be present

  @TC_PROD_022
  Scenario: Verify subscription invalid domain is validated
    Given the user is on the products page
    When the user subscribes with "test@gm$ail.com"
    Then subscription validation message should be present

  @TC_PROD_023
  Scenario: Verify subscription missing TLD is validated
    Given the user is on the products page
    When the user subscribes with "test@gmail"
    Then subscription validation message should be present

  @TC_PROD_024
  Scenario: Verify Scroll to Top control works
    Given the user is on the products page
    When the user scrolls to bottom and clicks scroll up
    Then the page should scroll to top

  @TC_PROD_025
  Scenario: Verify clicking site logo redirects to home
    Given the user is on the products page
    When the user clicks the site logo
    Then the user should be redirected to the home page
