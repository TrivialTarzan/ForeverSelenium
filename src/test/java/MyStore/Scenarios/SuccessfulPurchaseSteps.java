package MyStore.Scenarios;

import MyStore.*;
import MyStore.Screenshots.Screenshot;
import MyStore.WebDriverHooks.WebDriverHooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SuccessfulPurchaseSteps {

    private final WebDriver driver;
    private final String screenshotPath = "target/screenshots";
    private SearchResultPage searchResultPage;
    private ProductPage productPage;
    private CheckoutPage checkoutPage;
    private OrderConfirmationPage orderConfirmationPage;
    private OrderPlacedPage orderPlacedPage;
    private String productName;
    private String expectedTotalPrice;


    public SuccessfulPurchaseSteps(WebDriverHooks hooks) {
        this.driver = hooks.getDriver();
    }

    // Products left in the cart by an earlier test would change the total price
    @And("my cart is empty")
    public void emptyTheCart() {
        checkoutPage = new CheckoutPage(driver);
        checkoutPage.open();
        checkoutPage.removeAllProducts();
        assertEquals("There are no more items in your cart", checkoutPage.getEmptyCartMessage());
    }

    @And("^I verify the product: (.*) is displayed on the screen$")
    public void verifyProductIsDisplayed(String productName) {
        this.productName = productName;
        searchResultPage = new SearchResultPage(driver);
        assertTrue(searchResultPage.isProductDisplayed(productName));
    }

    @Then("^I navigate to the product page, check if the discount is displayed and equals: (.*)$")
    public void navigateToProductPageAndCheckDiscount(String discount) {
        searchResultPage.selectProduct(productName);

        productPage = new ProductPage(driver);
        assertTrue(productPage.isDiscountDisplayed());
        assertTrue(productPage.isDiscountValueCorrect(discount));
    }

    @Then("^I choose the desired size: (.*) and quantity: (.*)$")
    public void chooseSize(String size, String quantity) {
        productPage.chooseSize(size);
        productPage.adjustQuantity(quantity);

        assertEquals(quantity, productPage.getQuantity());
        assertTrue(productPage.isSizeCorrect(size), "Incorrect size");
    }

    @Then("^I verify the material composition of the product: (.*)$")
    public void checkMaterialCompositionOfProduct(String expectedMaterial) {
        productPage.selectProductDetails();
        assertEquals(expectedMaterial, productPage.getMaterialComposition());
    }

    @And("^I verify that there are more than (.*) items available in stock$")
    public void verifyAvailableStockGreaterThan(int minimalStock) {
        assertTrue(productPage.getAvailableStock() > minimalStock);
    }

    @Then("I add the product to the cart")
    public void addProductToCart() {
        productPage.addToCart();
    }

    @Then("I proceed to checkout")
    public void iProceedToCheckout() {
        CheckoutPopup checkoutPopup = new CheckoutPopup(driver);
        checkoutPopup.proceedToCheckout();
    }

    @And("^verify the price (.*) for the (.*) products matches the total price$")
    public void verifyPriceForProductsMatchesTotalPrice(String price, String quantity) {
        checkoutPage = new CheckoutPage(driver);
        expectedTotalPrice = CheckoutPage.calculateTotalPrice(price, quantity);
        assertEquals(expectedTotalPrice, checkoutPage.getTotalPrice());
    }

    @Then("^I select (.*) payment method and confirm my order$")
    public void selectPaymentMethodAndConfirmOrder(String paymentMethod) {
        checkoutPage.proceedToOrderConfirmationPage();

        orderConfirmationPage = new OrderConfirmationPage(driver);
        orderConfirmationPage.confirmPersonalInformation();
        orderConfirmationPage.confirmAddress();
        orderConfirmationPage.confirmShippingMethod();
        orderConfirmationPage.selectPaymentMethod(paymentMethod);
        assertTrue(orderConfirmationPage.getOrderAmount().contains(expectedTotalPrice));
        orderConfirmationPage.agreeToTermsOfService();
        orderConfirmationPage.placeOrder();
    }

    @Then("I verify that my order is confirmed and the total price is correct")
    public void verifyOrderIsConfirmed() {
        orderPlacedPage = new OrderPlacedPage(driver);
        assertTrue(orderPlacedPage.getConfirmationMessage().toLowerCase().contains("your order is confirmed"));
        assertEquals(expectedTotalPrice, orderPlacedPage.getTotalPrice());
    }

    @When("I remove the product from the cart")
    public void removeProductFromCart() {
        checkoutPage.removeAllProducts();
    }

    @Then("^I verify that the cart message is displayed: (.*)$")
    public void verifyCartMessageDisplayed(String message) {
        assertEquals(message, checkoutPage.getEmptyCartMessage());
    }

    @And("I take a screenshot with a confirmation that my order was placed successfully")
    public void takeScreenshotWithConfirmationThatOrderWasPlacedSuccessfully() {
        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
        String fileName = currentDateTime.format(formatter);
        Screenshot.takeFullPageScreenshot(driver, screenshotPath, fileName);
    }
}
