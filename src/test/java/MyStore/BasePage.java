package MyStore;

import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Things shared by all the pages: the driver and methods that wait for an element before using it
 */

public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TestConfig.getTimeout()));
        // The page can reload while a test is waiting, so try again instead of failing
        this.wait.ignoring(StaleElementReferenceException.class, ElementNotInteractableException.class);
        PageFactory.initElements(driver, this);
    }

    protected void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    // For radio buttons and checkboxes. The shop hides the real ones under its own icons, so waiting until they are
    // visible would never end
    protected void select(WebElement element) {
        wait.until(driver -> {
            if (!element.isSelected()) {
                element.click();
            }
            return element.isSelected();
        });
    }

    protected void type(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element)).clear();
        element.sendKeys(text);
    }

    protected String getText(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element)).getText();
    }
}
