<h1 align="center">ForeverSelenium</h1>
<h2 align="center">Selenium/Gherkin/Cucumber/JUnit/Maven</h2>

> **Note:** I wrote and uploaded this project before the AI era. It was later improved by AI.
> It is outdated and useless today, but I decided to keep it for archival purposes.

ForeverSelenium is a Java project using Selenium WebDriver with Gherkin/Cucumber for automated UI testing, integrating JUnit for test execution and Maven for dependency management.

## Dir Tree

  - src
    - Cucumber
      - Features
    - test
      - java
        - MyStore
          - Scenarios 
          - Screenshots
          - WebDriverHooks
          - ... and the classes representing website pages
        - RunTest.java
      - resources
        - config.properties

## What is tested

The tests use [a training shop](https://mystore-testlab.coderslab.pl) made by CodersLab.

| Tag | Scenario |
| ------ | ------ |
| `@successful-purchase` | Buying a sweater, from the search to the order confirmation |
| `@add-and-delete-address` | Adding and deleting an address |
| `@remove-from-cart` | Removing a product from the cart |
| `@invalid-login` | Logging in with a wrong password |
| `@search-no-results` | Searching for a product that doesn't exist |

## How to run

You need Java 17, Maven and Chrome.

```
mvn test
```

Without a browser window:

```
mvn test -Dheadless=true
```

Only one scenario:

```
mvn test -Dcucumber.filter.tags=@invalid-login
```

The report is saved in `target/cucumber-report.html`. If a scenario fails, the report shows a screenshot.

`@successful-purchase` places a real order in the training shop, so don't run it more often than you need.

All scenarios share one browser. Starting Chrome with a new profile many times in a few minutes can lock your Windows account, so don't run the tests over and over.

## Files

| Directory/File | Description |
| ------ | ------ |
| `src/Cucumber/Features/` | Contains Gherkin feature files defining test scenarios |
| `src/test/java/MyStore/Scenarios/` | Contains the code of the steps used in the scenarios |
| `src/test/java/MyStore/Screenshots/` | Contains the class that takes screenshots, and a few old ones (new ones go to `target/screenshots/`) |
| `src/test/java/MyStore/WebDriverHooks/` | Includes WebDriver setup and teardown hooks |
| `src/test/resources/config.properties` | Stores the shop address, settings and passwords to made-up test accounts |


## Dependencies

- Java
- Selenium WebDriver
- Gherkin/Cucumber
- JUnit
- Maven
