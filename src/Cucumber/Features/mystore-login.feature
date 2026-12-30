@my-store
Feature: Logging into the account

  @invalid-login
  Scenario Outline: Logging in with a wrong password

    Given I am on the main page
    When I use the password: <password> to log in with email: <email>
    Then I verify that the login error is displayed: <error>

    Examples:
      | email                | password       | error                  |
      | nobody@whatfor.com   | wrong-password | Authentication failed. |
