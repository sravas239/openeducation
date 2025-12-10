package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.interactions.Actions;

public class HomePage {

    WebDriver driver;
    Actions action;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        action = new Actions(driver);
    }

    // Top menu: Features
    @FindBy(xpath = "//span[normalize-space()='Features']")
    WebElement featuresMenu;

    // Left side Core
    @FindBy(xpath = "//li[contains(.,'Core')]")
    WebElement coreMenu;

    // Admission under Core
    @FindBy(xpath = "//a[contains(@href,'admission-management-system')]")
    WebElement admissionLink;

    public void hoverFeatures() {
        action.moveToElement(featuresMenu).perform();
    }

    public void clickCore() {
        coreMenu.click();
    }

    public void clickAdmission() {
        admissionLink.click();
    }
}
