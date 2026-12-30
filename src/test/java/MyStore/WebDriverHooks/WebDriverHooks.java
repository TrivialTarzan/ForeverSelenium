package MyStore.WebDriverHooks;

import MyStore.TestConfig;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.Map;

/**
* This class was created to prevent triggering multiple @Before and @After Cucumber fixtures,
* which caused the opening of multiple browser windows, even when only one scenario was being executed.
*
* All scenarios share one browser. Chrome with a new profile can try to log into Windows with an empty password,
* so starting it many times in a row can lock the Windows account
 **/

public class WebDriverHooks {

    private static ChromeDriver driver;

    @Before
    public void setup() {
        if (driver != null) {
            clearBrowser();
            return;
        }
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1920,1080");
        if (TestConfig.isHeadless()) {
            options.addArguments("--headless=new");
        }
        driver = new ChromeDriver(options);
    }

    // The lowest order means that this method runs after all the other @After methods
    @After(order = 0)
    public void takeScreenshotAfterFailure(Scenario scenario) {
        if (driver != null && scenario.isFailed()) {
            byte[] screenshot = driver.getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Failed: " + driver.getCurrentUrl());
        }
    }

    @AfterAll
    public static void closeBrowser() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    // Every scenario has to start logged out. The shop uses two domains, and deleteAllCookies() clears only the current one
    private void clearBrowser() {
        driver.get("about:blank");
        driver.executeCdpCommand("Network.clearBrowserCookies", Map.of());
    }

    public WebDriver getDriver() {
        return driver;
    }
}
