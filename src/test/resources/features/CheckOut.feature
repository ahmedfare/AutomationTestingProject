Feature: Checkout Process

  # TC_CH_001
  Scenario: Register/Login Modal for unauthenticated user
    Given user is logged out
    When user adds product with index "0" to cart
    And user proceeds to checkout
    Then register login modal should be displayed

  # TC_CH_002
  Scenario: Authenticated user navigates successfully to checkout
    Given user is logged in
    When user adds product with index "0" to cart
    And user proceeds to checkout
    Then user should be navigated to checkout page

  # TC_CH_003
  Scenario: Delivery address is pre-populated
    Given user is logged in
    And user navigates to checkout page
    Then delivery address should contain user name

  # TC_CH_004
  Scenario: Billing address is pre-populated
    Given user is logged in
    And user navigates to checkout page
    Then billing address should contain user name

  # TC_CH_005
  Scenario: Verify order table with 1 item
    Given user is logged in
    And cart is empty
    When user adds product with index "0" to cart
    And user proceeds to checkout
    Then order table should contain at least "1" items

  # TC_CH_006
  Scenario: Verify order table with 2 items
    Given user is logged in
    And cart is empty
    When user adds product with index "0" to cart
    And user adds product with index "1" to cart
    And user proceeds to checkout
    Then order table should contain at least "2" items

  # TC_CH_007
  Scenario: Verify updated quantity
    Given user is logged in
    And cart is empty
    When user adds product with index "10" to cart
    And user updates cart quantity to "3"
    And user proceeds to checkout
    Then item quantity should be "3"

  # TC_CH_008
  Scenario: Verify total amount calculation
    Given user is logged in
    And user navigates to checkout page
    Then total amount should be greater than "0"

  # TC_CH_009
  Scenario: Place order with comment
    Given user is logged in
    And user has item in cart
    And user navigates to checkout page
    When user enters comment "Test Comment by Mohamed"
    And user places the order
    Then user should be redirected to payment page

  # TC_CH_010
  Scenario: Place order without comment
    Given user is logged in
    And user has item in cart
    And user navigates to checkout page
    When user enters comment ""
    And user places the order
    Then user should be redirected to payment page

  # TC_CH_011
  Scenario: Direct access to checkout as guest
    Given user is logged out
    When user navigates to checkout page directly
    Then user should be redirected to login page

  # TC_CH_012
  Scenario: Access checkout with empty cart
    Given user is logged in
    And cart is empty
    When user navigates to checkout page directly
    Then checkout should not load with empty cart

  # TC_CH_013
  Scenario: Incomplete address (Skipped)
    Given user is logged in
    Then incomplete address test is skipped

  # TC_CH_014
  Scenario: Modify cart in new tab
    Given user is logged in
    And cart is empty
    When user adds product with index "0" to cart
    And user proceeds to checkout
    And user removes item from cart in new tab
    Then checkout should be updated to empty cart

  # TC_CH_015
  @Checkout
  Scenario: Empty cart in new tab then order
    Given user is logged in
    When user adds product with index "0" to cart
    And user proceeds to checkout
    And user empties cart in new tab
    And user tries to place order
    Then system should not allow order with empty cart

  # TC_CH_016
  Scenario: Tablet layout check
    Given user is logged in
    When user navigates to checkout page
    And user resizes window to tablet mode
    Then place order button should be visible in viewport
