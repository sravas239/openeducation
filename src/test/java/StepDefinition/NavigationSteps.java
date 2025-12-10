package StepDefinition;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.cucumber.java.en.*;

public class NavigationSteps {

    WebDriver driver;

    public NavigationSteps() {
        this.driver = Hooks.driver;   // ← FIX (get driver from hooks)
    }

    @Given("user opens OpenEduCat website")
    public void user_opens_website() {
        driver.get("https://openeducat.org");
    }

    @When("user clicks on {string} menu")
    public void user_clicks_menu(String menuName) {
        driver.findElement(By.linkText(menuName)).click();
    }

    @Then("{string} page should open successfully")
    public void page_should_open(String pageName) {
        String title = driver.getTitle();
        System.out.println("Page title: " + title);
    }
}
