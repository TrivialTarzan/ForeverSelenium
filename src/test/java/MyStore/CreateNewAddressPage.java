package MyStore;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CreateNewAddressPage extends BasePage {

    @FindBy(id = "field-alias")
    private WebElement aliasInput;

    @FindBy(name = "company")
    private WebElement companyInput;

    @FindBy(id = "field-address1")
    private WebElement addressInput;

    @FindBy(id = "field-city")
    private WebElement cityInput;

    @FindBy(name = "postcode")
    private WebElement zipCodeInput;

    @FindBy(id = "field-phone")
    private WebElement phoneInput;

    @FindBy(className = "form-control-submit")
    private WebElement saveButton;

    public CreateNewAddressPage(WebDriver driver) {
        super(driver);
    }

    public void fillOutForm(
            String alias, String company, String address, String city, String zipCode, String phone
    ) {
        type(aliasInput, alias);
        type(companyInput, company);
        type(addressInput, address);
        type(cityInput, city);
        type(zipCodeInput, zipCode);
        type(phoneInput, phone);
    }

    public void saveChanges() {
        click(saveButton);
    }
}
