package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactUsPage {

    WebDriver driver;

    // Locators using @FindBy
    @FindBy(xpath = "//input[@name='name']")
    WebElement nameField;

    @FindBy(xpath = "//input[@name='phone']")
    WebElement phoneField;

    @FindBy(xpath = "//input[@name='email']")
    WebElement emailField;

    @FindBy(xpath = "//input[@id='opportunity4']")
    WebElement companyField;

    @FindBy(xpath = "//input[@id='opportunity5']")
    WebElement subjectField;

    @FindBy(xpath = "//textarea[@id='opportunity6']")
    WebElement messageField;

    @FindBy(xpath = "//a[normalize-space()='Submit']")
    WebElement submitButton;

    // Constructor
    public ContactUsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Methods
    public void enterName(String name) {
        nameField.clear();
        nameField.sendKeys(name);
    }

    public void enterPhone(String phone) {
        phoneField.clear();
        phoneField.sendKeys(phone);
    }

    public void enterEmail(String email) {
        emailField.clear();
        emailField.sendKeys(email);
    }

    public void enterCompany(String company) {
        companyField.clear();
        companyField.sendKeys(company);
    }

    public void enterSubject(String subject) {
        subjectField.clear();
        subjectField.sendKeys(subject);
    }

    public void enterMessage(String msg) {
        messageField.clear();
        messageField.sendKeys(msg);
    }

    public void clickSubmit() {
        submitButton.click();
    }
}
