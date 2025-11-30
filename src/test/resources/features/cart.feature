Feature: Cart Functionality

  # CART-001
  Scenario: CART-001 Verify product displayed with quantity 1
    Given I open the home page
    When I add product 1 to cart
    And I open the cart page
    Then Product 1 should be displayed in cart
    And Quantity of product 1 should be "1"

  # CART-002
  Scenario: CART-002 Verify two different items appear
    Given I open the home page
    When I add product 1 to cart and continue shopping
    And I add product 2 to cart
    And I open the cart page
    Then Product 1 should be displayed in cart
    And Product 2 should be displayed in cart

  # CART-003
  Scenario: CART-003 Quantity updates to 2
    Given I open the home page
    When I add product 1 to cart and continue shopping
    And I add product 1 to cart
    And I open the cart page
    Then Quantity of product 1 should be "2"

  # CART-004
  Scenario: CART-004 Remove product 1 only
    Given I open the cart page directly
    When I delete product 1 from cart
    Then Product 1 should not be visible
    And Product 2 should be displayed in cart

  # CART-005
  Scenario: CART-005 Delete all products and show empty message
    Given I open the cart page directly
    When I delete product 1 from cart
    And I delete product 2 from cart
    And I delete product 3 from cart
    Then The empty cart message should appear

  # CART-006
  Scenario: CART-006 Opening empty cart shows message
    Given I open the home page
    When I open the cart page
    Then The empty cart message should appear

  # CART-007
  Scenario: CART-007 Quantity is not editable for product 1
    Given I open the cart page directly
    Then Quantity element for product 1 should not be editable

  # CART-008
  Scenario: CART-008 Quantity not editable for product 2
    Given I open the cart page directly
    Then Quantity of product 2 should be "4"
    And Quantity element for product 2 should not be editable

  # CART-009
  Scenario: CART-009 Invalid input not accepted
    Given I open the cart page directly
    Then Quantity element for product 4 should not be editable

  # CART-010
  Scenario: CART-010 Unit price matches
    Given I open the cart page directly
    Then Unit price of product 1 should be "Rs. 500"

  # CART-011
  Scenario: CART-011 Subtotal is correct
    Given I open the cart page directly
    Then Subtotal for product 2 should be "Rs. 1600"

  # CART-012
  Scenario: CART-012 Grand total is correct
    Given I open the cart page directly
    Then Grand total should be "Rs. 900"

  # CART-013
  Scenario: CART-013 Image and name match
    Given I open the cart page directly
    Then Product 3 name should be "Sleeveless Dress"
    And Product 3 image should be correct

  # CART-014
  Scenario: CART-014 Clicking image does not redirect
    Given I open the cart page directly
    When I click the image of product 4
    Then URL should not change

  # CART-015
  Scenario: CART-015 Continue shopping redirects to products
    Given I open the cart page directly
    When I click Continue Shopping
    Then I should be redirected to products page

  # CART-016
  Scenario: CART-016 Refresh keeps quantities
    Given I open the cart page directly
    Then Quantities for products 5 and 6 should not change after refresh

  # CART-017
  Scenario: CART-017 Cart persists after logout and login
    Given I open the cart page directly
    When I logout and login again
    Then Product 7 should be displayed in cart

  # CART-018
  Scenario: CART-018 Checkout redirects logged-in user
    Given I open the cart page directly
    When I click checkout
    Then I should be redirected to checkout page

  # CART-019
  Scenario: CART-019 Checkout as guest opens login modal
    Given I open the cart page directly
    When I click checkout
    Then The login modal should appear
