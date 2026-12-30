package MyStore.Scenarios;

import MyStore.LoginPage;
import MyStore.MainPage;
import MyStore.TestConfig;
import MyStore.WebDriverHooks.WebDriverHooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Steps used by more than one feature
 */

public class CommonSteps {

    private final WebDriver driver;
    private MainPage mainPage;
    private LoginPage loginPage;

    public CommonSteps(WebDriverHooks hooks) {
        this.driver = hooks.getDriver();
    }

    @Given("I am on the main page")
    public void navigateToMainPage() {
        mainPage = new MainPage(driver);
        mainPage.open();
    }

    // The password is taken from config.properties
    @Given("^I log into my account with email: (.*)$")
    public void logIntoAccount(String email) {
        tryToLogIn(TestConfig.getPassword(email), email);
        mainPage.waitUntilLoggedIn();
    }

    @When("^I use the password: (.*) to log in with email: (.*)$")
    public void tryToLogIn(String password, String email) {
        mainPage.clickOnSignInButton();

        loginPage = new LoginPage(driver);
        loginPage.loginAs(email, password);
    }

    @Then("^I verify that the name: (.*) is displayed on the screen$")
    public void verifyNameDisplayedOnScreen(String name) {
        assertTrue(mainPage.verifyDisplayedFullName(name));
    }

    @Then("^I verify that the login error is displayed: (.*)$")
    public void verifyLoginErrorDisplayed(String error) {
        assertEquals(error, loginPage.getErrorMessage());
    }

    @When("^I search for the product: (.*)$")
    public void searchForProduct(String productName) {
        mainPage.findProduct(productName);
    }
}
