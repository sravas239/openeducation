package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    // Locators
    private By emailField = By.name("login");
    private By passwordField = By.name("password");
    private By loginButton = By.xpath("//button[contains(text(),'Log in')]");
    private By errorAlert = By.xpath("//*[contains(text(),'Invalid email') or contains(text(),'Wrong login')]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterEmail(String email) {
        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);
    }

    public void enterPassword(String pass) {
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(pass);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public boolean isErrorDisplayed() {
        return driver.findElements(errorAlert).size() > 0;
    }
}
