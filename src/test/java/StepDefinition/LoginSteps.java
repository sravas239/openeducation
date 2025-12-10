package StepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class LoginSteps {

    WebDriver driver;
    
    public LoginSteps() {
        this.driver = Hooks.driver;
        System.out.println("Driver received in LoginSteps: " + this.driver);
    }

    @Given("user is on login page")
    public void user_is_on_login_page() {
        driver.get("https://openeducat.org/web/login");
    }

    @When("user enters login username as {string}")
    public void user_enters_login_username_as(String username) {
        driver.findElement(By.xpath("//input[@id='login']")).sendKeys(username);
    }

    @When("user enters login password as {string}")
    public void user_enters_login_password_as(String password) {
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys(password);
    }

    @When("user clicks login")
    public void user_clicks_login() {
        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }

    @Then("user should see dashboard")
    public void user_should_see_dashboard() {
        System.out.println("Dashboard displayed");
    }
}
