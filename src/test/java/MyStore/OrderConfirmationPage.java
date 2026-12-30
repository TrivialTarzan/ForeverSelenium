package MyStore;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.interactions.Actions;

public class OrderConfirmationPage extends BasePage {

    @FindBy(name = "confirm-addresses")
    private WebElement confirmAddressButton;

    @FindBy(xpath = "//button[contains(text(), 'Continue')]")
    private WebElement confirmPersonalInfoButton;

    @FindBy(name = "confirmDeliveryOption")
    private WebElement confirmDeliveryOptionButton;

    @FindBy(id = "delivery_option_8")
    private WebElement selfPickUpCheckbox;

    @FindBy(id = "delivery_option_6")
    private WebElement myCarrierCheckbox;

    @FindBy(name = "delivery_message")
    private WebElement deliveryMessageInput;

    @FindBy(id = "payment-option-1")
    private WebElement payByCheckCheckbox;

    @FindBy(id = "payment-option-2")
    private WebElement payByBankWireCheckbox;

    @FindBy(id = "conditions_to_approve[terms-and-conditions]")
    private WebElement termsOfServiceCheckbox;

    @FindBy(xpath = "//button[contains(text(), 'Place order')]")
    private WebElement submitButton;

    @FindBy(xpath = "//dd[contains(text(), '€')]")
    private WebElement orderAmountText;

    public OrderConfirmationPage(WebDriver driver) {
        super(driver);
    }

    public void confirmPersonalInformation() {
        // This step is already done if the user is logged in
        wait.until(driver -> confirmPersonalInfoButton.isDisplayed() || confirmAddressButton.isDisplayed());
        if (confirmPersonalInfoButton.isDisplayed()) {
            click(confirmPersonalInfoButton);
        }
    }

    public void confirmAddress() {
        click(confirmAddressButton);
    }

    public void confirmShippingMethod() {
        click(confirmDeliveryOptionButton);
    }

    public void selectPaymentMethod(String paymentMethod) {
        if (paymentMethod.equals("Pay by Check")) {
            select(payByCheckCheckbox);
        } else if (paymentMethod.equals("Pay by bank wire")) {
            select(payByBankWireCheckbox);
        } else {
            throw new IllegalArgumentException("Unknown payment method: " + paymentMethod);
        }
    }

    public void agreeToTermsOfService() {
        select(termsOfServiceCheckbox);
    }

    public String getOrderAmount() {
        return getText(orderAmountText);
    }

    public void placeOrder() {
        Actions actions = new Actions(driver);
        actions.moveToElement(submitButton).perform();
        click(submitButton);
    }

}
