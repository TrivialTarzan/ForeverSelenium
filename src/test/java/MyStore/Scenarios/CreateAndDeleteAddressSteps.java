package MyStore.Scenarios;

import MyStore.*;
import MyStore.WebDriverHooks.WebDriverHooks;
import io.cucumber.java.After;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.*;


public class CreateAndDeleteAddressSteps {

    private final WebDriver driver;
    private CreateNewAddressPage createNewAddressPage;
    private AddressesPage addressesPage;
    private int numberOfAddressesAtStart;
    private String addedAlias;


    public CreateAndDeleteAddressSteps(WebDriverHooks hooks) {
        this.driver = hooks.getDriver();
    }

    @And("I navigate to 'Address' tab and click on 'Create new address' button")
    public void navigateToAddressTab() {
        AccountPage accountPage = new AccountPage(driver);
        accountPage.goToAddressTab();

        addressesPage = new AddressesPage(driver);
        numberOfAddressesAtStart = addressesPage.checkNumberOfAddresses();
        addressesPage.navigateToCreateNewAddressPage();
    }

    @When("^I fill out the form with following credentials: (.*), (.*), (.*), (.*), (.*), (.*)$")
    public void fillTheForm(
            String alias, String company, String address, String city, String zipCode, String phone) {
        createNewAddressPage = new CreateNewAddressPage(driver);
        createNewAddressPage.fillOutForm(makeUnique(alias), company, address, city, zipCode, phone);
    }

    @And("save the changes")
    public void saveTheChanges() {
        createNewAddressPage.saveChanges();
        assertEquals("Address successfully added!", addressesPage.getSuccessMessage());
    }

    @Then("^I verify if the added address contains the correct " +
            "credentials: (.*), (.*), (.*), (.*), (.*), (.*)$")
    public void verifyIfCredentialsAreCorrect(
            String alias, String company, String address, String city, String zipCode, String phone) {
        assertTrue(addedAlias.startsWith(alias));
        assertTrue(addressesPage.verifyIfAddressAdded(addedAlias, company, address, city, zipCode, phone));
        assertEquals(numberOfAddressesAtStart + 1, addressesPage.checkNumberOfAddresses());
    }

    @Then("I delete the address and verify it was successfully deleted")
    public void deleteAddressAndVerifyItWasDeleted() {
        addressesPage.deleteAddress(addedAlias);
        assertEquals("Address successfully deleted!", addressesPage.getSuccessMessage());
        assertEquals(numberOfAddressesAtStart, addressesPage.checkNumberOfAddresses());
        addedAlias = null;
    }

    // The account can already have an address with the same data, so the alias has to be different every time
    private String makeUnique(String alias) {
        addedAlias = alias + " " + System.currentTimeMillis();
        return addedAlias;
    }

    // If the scenario failed halfway, don't leave the new address on the account
    @After("@add-and-delete-address")
    public void deleteAddressAfterFailure() {
        if (addedAlias != null) {
            addressesPage.open();
            addressesPage.deleteAddressIfPresent(addedAlias);
        }
    }

}
