Feature: Store page browsing

  Background:
    Given I am on the store page

  Scenario: Store page shows product grid
    Then I should see a list of products
    And each product should show name and price

  Scenario Outline: Filter products within a price range
    When I filter products by price from <min> to <max>
    Then all displayed product prices should be between <min> and <max>

    Examples:
      | min | max |
      | 10  | 50  |
      | 50  | 100 |

  Scenario: Open a product from store
    When I open the first product in the list
    Then I should see the product name
    And I should see the product price
