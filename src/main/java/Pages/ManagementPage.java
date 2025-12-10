package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ManagementPage {

    WebDriver driver;
    WebDriverWait wait;

    // ✅ Corrected Locators (stable XPaths)
    By featuresMenu = By.xpath("//span[normalize-space()='Features']");
    By managementTab = By.xpath("//button[contains(.,'Management')]");
    By canteenOption = By.xpath("//p[@title='Canteen']");

    // ✅ Constructor
    public ManagementPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ✅ Correct Hover + Click on Features
    public void hoverAndClickFeatures() {
        WebElement feature = wait.until(ExpectedConditions
                .elementToBeClickable(featuresMenu));

        Actions action = new Actions(driver);
        action.moveToElement(feature).perform();

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", feature);
    }

    // ✅ Safe Click on Management Tab
    public void clickManagementTab() {

        hoverAndClickFeatures();  // ✅ Mandatory step

        WebElement tab = wait.until(ExpectedConditions
                .elementToBeClickable(managementTab));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", tab);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", tab);
    }

    // ✅ Safe Click on Canteen Option
    public void clickCanteenOption() {

        WebElement canteen = wait.until(ExpectedConditions
                .elementToBeClickable(canteenOption));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", canteen);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", canteen);
    }

    // ✅ Page URL Verification
    public String getPageURL() {
        return driver.getCurrentUrl();
    }

    // ✅ Page Title Verification
    public String getPageTitle() {
        return driver.getTitle();
    }
}
