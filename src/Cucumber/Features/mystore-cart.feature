@my-store
Feature: Removing products from the cart

  @remove-from-cart
  Scenario Outline: Removing a product from the cart

    Given I am on the main page
    And I log into my account with email: <email>
    And my cart is empty
    When I search for the product: <productName>
    And I verify the product: <productName> is displayed on the screen
    And I navigate to the product page, check if the discount is displayed and equals: <discount>
    And I choose the desired size: <size> and quantity: <quantity>
    And I add the product to the cart
    And I proceed to checkout
    And verify the price <price> for the <quantity> products matches the total price
    And I remove the product from the cart
    Then I verify that the cart message is displayed: <message>

    Examples:
      | email                | productName                 | discount | size | quantity | price | message                              |
      | rabarbea@whatfor.com | Hummingbird Printed Sweater | 20%      | L    | 2        | 28.72 | There are no more items in your cart |
