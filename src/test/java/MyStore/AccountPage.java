package MyStore;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountPage extends BasePage {

    @FindBy(id = "addresses-link")
    private WebElement addressTab;

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    public void goToAddressTab() {
        click(addressTab);
    }
}
