package MyStore;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OrderPlacedPage extends BasePage {

    @FindBy(css = "#content-hook_order_confirmation h3")
    private WebElement confirmationMessage;

    @FindBy(css = ".order-confirmation-table .total-value td:last-child")
    private WebElement totalPriceElement;

    public OrderPlacedPage(WebDriver driver) {
        super(driver);
    }

    public String getConfirmationMessage() {
        return getText(confirmationMessage);
    }

    public String getTotalPrice() {
        return getText(totalPriceElement);
    }
}
