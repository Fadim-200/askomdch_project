Feature: Top navigation

  Background:
    Given I am on the home page

  Scenario Outline: Navigate using the top menu
    When I click "<menuItem>"
    Then the page title or heading should be "<heading>"

    Examples:
      | menuItem    | heading     |
      | Home        | Raining Offers for Hot Summer! |
      | Store       | Store       |
      | Men         | Men         |
      | Women       | Women       |
      | Accessories | Accessories |
      | Account     | Account     |
      | About       | About       |
      | Contact Us  | Contact Us  |
