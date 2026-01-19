Feature: Category pages

  Scenario Outline: Category page loads and shows products
    Given I am on the "<category>" category page
    Then the page heading should be "<category>"
    And I should see a list of products

    Examples:
      | category    |
      | Men         |
      | Women       |
      | Accessories |
