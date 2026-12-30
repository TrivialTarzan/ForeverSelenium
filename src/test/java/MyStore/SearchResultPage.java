package MyStore;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SearchResultPage extends BasePage {

    @FindBy(css = ".page-not-found h4")
    private WebElement noResultsMessage;

    public SearchResultPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductDisplayed(String productName) {
        WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText(productName)));
        return product.isDisplayed();
    }

    public void selectProduct(String productName) {
        click(driver.findElement(By.linkText(productName)));
    }

    public String getNoResultsMessage() {
        return getText(noResultsMessage);
    }
}
