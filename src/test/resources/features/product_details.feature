Feature: Product details

  Scenario: Product page shows core details
    Given I am on any product details page
    Then I should see the product name
    And I should see the product price
    And I should see the quantity selector
    And I should see an "Add to cart" button

  Scenario: Add product to cart from product page
    Given I am on any product details page
    When I add the product to the cart
    Then I should see a confirmation that the product was added
