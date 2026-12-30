package MyStore;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPopup extends BasePage {

    @FindBy(xpath = "//div[@id='blockcart-modal']//a[contains(text(),'Proceed to checkout')]")
    private WebElement checkoutButton;

    public CheckoutPopup(WebDriver driver) {
        super(driver);
    }

    public void proceedToCheckout() {
        click(checkoutButton);
    }
}
