Feature: Cart page

  Scenario: Cart empty state
    Given I am on the cart page
    Then I should see "Your cart is currently empty."
    And I should see a "Return to shop" link

  Scenario: Cart shows added item
    Given I have added a product to the cart
    When I open the cart page
    Then I should see the product in the cart
    And I should see the cart totals section

  Scenario: Update quantity in cart
    Given I have a product in the cart
    When I change the quantity to 2
    Then the cart should reflect quantity 2
    And totals should be updated
