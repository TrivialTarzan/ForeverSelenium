@my-store
Feature: Searching for products

  @search-no-results
  Scenario Outline: Searching for a product that doesn't exist

    Given I am on the main page
    When I search for the product: <productName>
    Then I verify that the search message is displayed: <message>

    Examples:
      | productName        | message                                  |
      | nonexistingproduct | No matches were found for your search    |
