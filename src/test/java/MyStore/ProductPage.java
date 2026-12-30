package MyStore;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductPage extends BasePage {

    @FindBy(className = "add-to-cart")
    private WebElement addToCartButton;

    @FindBy(className = "discount-percentage")
    private WebElement discountElement;

    @FindBy(className = "form-control-select")
    private WebElement sizeDropdown;

    @FindBy(className = "control-label")
    private WebElement sizeTextElement;

    @FindBy(css = "a[aria-controls='product-details']")
    private WebElement productDetailsElement;

    @FindBy(css = "dd.value")
    private WebElement materialCompositionElement;

    @FindBy(css = "span[data-stock]")
    private WebElement availableStockElement;

    @FindBy(className = "touchspin-up")
    private WebElement increaseQuantityButton;

    @FindBy(className = "touchspin-down")
    private WebElement decreaseQuantityButton;

    @FindBy(id = "quantity_wanted")
    private WebElement quantityInputElement;

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public boolean isDiscountDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(discountElement)).isDisplayed();
    }

    public boolean isDiscountValueCorrect(String discount) {
        return discountElement.getText().contains(discount);
    }

    public void chooseSize(String size) {
        click(sizeDropdown);
        click(driver.findElement(By.xpath("//option[@title='" + size + "']")));

        // The shop reloads a part of the page after changing the size
        wait.until(ExpectedConditions.textToBePresentInElement(sizeTextElement, "Size: " + size));
    }

    public boolean isSizeCorrect(String expectedSize) {
        return getText(sizeTextElement).contains("Size: " + expectedSize);
    }

    public String getQuantity() {
        return quantityInputElement.getAttribute("value");
    }

    public void adjustQuantity(String quantity) {
        int desiredQuantity = Integer.parseInt(quantity);
        int displayedQuantity = Integer.parseInt(getQuantity());

        if (desiredQuantity > displayedQuantity) {
            for (int i = displayedQuantity + 1; i <= desiredQuantity; i++) {
                click(increaseQuantityButton);
                waitForQuantity(i);
            }
        } else if ( displayedQuantity > desiredQuantity) {
            for (int i = displayedQuantity - 1; i >= desiredQuantity; i--) {
                click(decreaseQuantityButton);
                waitForQuantity(i);
            }
        }
    }

    private void waitForQuantity(int quantity) {
        wait.until(driver -> getQuantity().equals(String.valueOf(quantity)));
    }

    public void selectProductDetails() {
        click(productDetailsElement);
    }

    public String getMaterialComposition() {
        return materialCompositionElement.getAttribute("innerText");
    }

    public int getAvailableStock() {
        return Integer.parseInt(availableStockElement.getAttribute("data-stock"));
    }

    public void addToCart() {
        click(addToCartButton);
    }

}
