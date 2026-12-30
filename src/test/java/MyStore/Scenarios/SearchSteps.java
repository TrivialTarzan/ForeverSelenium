package MyStore.Scenarios;

import MyStore.SearchResultPage;
import MyStore.WebDriverHooks.WebDriverHooks;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SearchSteps {

    private final WebDriver driver;

    public SearchSteps(WebDriverHooks hooks) {
        this.driver = hooks.getDriver();
    }

    @Then("^I verify that the search message is displayed: (.*)$")
    public void verifySearchMessageDisplayed(String message) {
        assertEquals(message, new SearchResultPage(driver).getNoResultsMessage());
    }
}
