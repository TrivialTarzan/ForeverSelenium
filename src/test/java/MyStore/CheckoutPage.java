package MyStore;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.math.BigDecimal;
import java.util.List;


public class CheckoutPage extends BasePage {

    @FindBy(xpath = "//span[@class='product-price']")
    private WebElement totalPriceElement;

    @FindBy(xpath = "//a[contains(text(),'Proceed to checkout')]")
    private WebElement checkoutButton;

    @FindBy(className = "remove-from-cart")
    private List<WebElement> removeButtons;

    @FindBy(className = "no-items")
    private WebElement emptyCartMessage;


    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(TestConfig.getBaseUrl() + "/index.php?controller=cart&action=show");
    }

    // BigDecimal, because double can give results like 57.36000000000001
    public static String calculateTotalPrice(String price, String quantity) {
        return "€" + new BigDecimal(price).multiply(new BigDecimal(quantity));
    }

    public String getTotalPrice() {
        return getText(totalPriceElement);
    }

    public void removeAllProducts() {
        while (!removeButtons.isEmpty()) {
            WebElement removeButton = removeButtons.get(0);
            click(removeButton);
            wait.until(ExpectedConditions.stalenessOf(removeButton));
        }
    }

    public String getEmptyCartMessage() {
        return getText(emptyCartMessage);
    }

    public void proceedToOrderConfirmationPage() {
        click(checkoutButton);
    }
}
