package MyStore;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.Keys;

public class MainPage extends BasePage {

    @FindBy(xpath = "//span[text()='Sign in']")
    private WebElement signInElement;

    @FindBy(css = "a.logout")
    private WebElement signOutElement;

    @FindBy(xpath = "//input[@aria-label='Search']")
    private WebElement searchBar;

    public MainPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(TestConfig.getBaseUrl());
    }

    public boolean verifyDisplayedFullName(String expectedName) {
        WebElement name = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[text()='" + expectedName + "']")
        ));
        return name.isDisplayed();
    }

    public void clickOnSignInButton() {
        click(signInElement);
    }

    // Without it the next step could start before the shop finishes logging in
    public void waitUntilLoggedIn() {
        wait.until(ExpectedConditions.visibilityOf(signOutElement));
    }

    public void findProduct(String productName) {
        type(searchBar, productName);
        searchBar.sendKeys(Keys.RETURN);
    }
}
