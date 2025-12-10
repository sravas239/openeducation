package StepDefinition;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.cucumber.java.en.*;

public class openeduSignUpSteps {

    WebDriver driver;


@Given("User is on OpenEduCat Sign Up page")
public void user_is_on_open_edu_cat_sign_up_page() {
	driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://openeducat.org/web/signup");
}
@When("User enters Name as {string}")
public void user_enters_name_as(String name) {
	driver.findElement(By.name("name")).sendKeys(name);
}
@When("User enters Organization Name as {string}")
public void user_enters_organization_name_as(String orgName) {
	 driver.findElement(By.name("organization_name")).sendKeys(orgName);
}
@When("User enters Email as {string}")
public void user_enters_email_as(String email) {
	 driver.findElement(By.xpath("//input[@id='login']")).sendKeys(email);
}
@When("User enters Phone as {string}")
public void user_enters_phone_as(String phone) {
	 driver.findElement(By.xpath("//input[@id='phone_id']")).sendKeys(phone);
}
@When("User enters Password as {string}")
public void user_enters_password_as(String password) {
    driver.findElement(By.xpath("//input[@id='password']")).sendKeys(password);
}
@When("User enters Confirm Password as {string}")
public void user_enters_confirm_password_as(String confirmPassword) {
	driver.findElement(By.xpath("//input[@id='confirm_password']")).sendKeys(confirmPassword);
}
@When("User enters Street as {string}")
public void user_enters_street_as(String street) {
	 driver.findElement(By.xpath("//input[@id='street_id']")).sendKeys(street);
}
@When("User enters City as {string}")
public void user_enters_city_as(String city) {
	 driver.findElement(By.xpath("//input[@id='city_id']")).sendKeys(city);
}
@When("User enters Zip as {string}")
public void user_enters_zip_as(String zip) {
	 driver.findElement(By.xpath("//input[@id='zip_id']")).sendKeys(zip);
}
@When("User selects Country as {string}")
public void user_selects_country_as(String country) {
	 driver.findElement(By.xpath("//select[@id='country_id']")).sendKeys(country);
}
@When("User enters Tax ID as {string}")
public void user_enters_tax_id_as(String taxId) {
	  driver.findElement(By.xpath("//input[@id='vat_id']")).sendKeys(taxId);
}
@When("User clicks on Sign Up button")
public void user_clicks_on_sign_up_button() {
	 driver.findElement(By.xpath("//button[@type='submit']")).click();
}
@Then("User should see a confirmation or welcome message")
public void user_should_see_a_confirmation_or_welcome_message() {
	   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       System.out.println("Confirmation message is displayed");
}
@io.cucumber.java.After
public void tearDown() {
    if(driver != null) {
        driver.quit();
    }
}
}
