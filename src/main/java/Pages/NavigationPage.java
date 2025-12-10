package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NavigationPage {

    WebDriver driver;
    WebDriverWait wait;

    // Constructor
    public NavigationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Generic locator for top menu
    private By topMenu(String menuName) {
        return By.xpath("//a[normalize-space()='" + menuName + "']");
    }

    // Generic click method
    public void clickMenu(String menuName) {
        WebElement menu = wait.until(ExpectedConditions.elementToBeClickable(topMenu(menuName)));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", menu);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", menu);
    }

    // Method to get current URL
    public String getUrl() {
        return driver.getCurrentUrl();
    }
}
