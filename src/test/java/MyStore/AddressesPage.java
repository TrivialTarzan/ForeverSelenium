package MyStore;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class AddressesPage extends BasePage {

    @FindBy(xpath = "//span[text()='Create new address']")
    private WebElement addressButton;

    @FindBy(className = "address-body")
    private List<WebElement> listOfAddedAddresses;

    @FindBy(className = "alert-success")
    private WebElement successMessage;

    public AddressesPage(WebDriver driver) {
        super(driver);
    }

    public boolean verifyIfAddressAdded(
            String alias, String company, String address, String city, String zipCode, String phone) {
        for (WebElement addedAddress : listOfAddedAddresses) {
            String currentAddress = addedAddress.getText();
            if (currentAddress.contains(alias)
                    && currentAddress.contains(company)
                    && currentAddress.contains(address)
                    && currentAddress.contains(city)
                    && currentAddress.contains(zipCode)
                    && currentAddress.contains(phone)) {
                return true;
            }
        }
        return false;
    }

    public String getSuccessMessage() {
        return getText(successMessage);
    }

    public int checkNumberOfAddresses() {
        wait.until(ExpectedConditions.visibilityOf(addressButton));
        return listOfAddedAddresses.size();
    }

    public void open() {
        driver.get(TestConfig.getBaseUrl() + "/index.php?controller=addresses");
    }

    public void deleteAddressIfPresent(String alias) {
        if (driver.getPageSource().contains(alias)) {
            deleteAddress(alias);
        }
    }

    // This method deletes only the address with the given alias
    public void deleteAddress(String alias) {
        WebElement deleteButton = driver.findElement(By.xpath(
                "//article[.//h4[text()='" + alias + "']]//a[@data-link-action='delete-address']"));
        click(deleteButton);
        wait.until(ExpectedConditions.stalenessOf(deleteButton));
    }

    public void navigateToCreateNewAddressPage() {
        click(addressButton);
    }
}
