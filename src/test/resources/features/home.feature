Feature: Home page content

  Scenario: Home page loads successfully
    Given I am on the home page
    Then the main banner should be visible
    And the featured products section should be visible

  Scenario: Open a featured product from home
    Given I am on the home page
    When I open a featured product
    Then I should be on the product details page
    And I should see an "Add to cart" action
