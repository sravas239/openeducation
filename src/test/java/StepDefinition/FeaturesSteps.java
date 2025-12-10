package StepDefinition;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import Pages.HomePage;
import io.cucumber.java.en.*;


public class FeaturesSteps {

    WebDriver driver;
    HomePage home;

    @Given("User opens the browser")
    public void user_opens_the_browser() {
        driver = Hooks.driver;   // IMPORTANT
    }

    @When("User navigates to OpenEduCat admin home page")
    public void user_navigates_to_home() {
        driver.get("https://openeducat.org");
        driver.manage().window().maximize();
    }

    @When("User hovers on Features menu")
    public void user_hovers_on_features_menu() {
        home = new HomePage(driver);
        home.hoverFeatures();
    }

    @When("User clicks on Core option")
    public void user_clicks_on_core_option() {
        home.clickCore();
    }

    @When("User clicks on Admission under Core")
    public void user_clicks_on_admission_under_core() {
        home.clickAdmission();
    }

    @Then("Admission page should be displayed")
    public void admission_page_should_be_displayed() {
        String expected = "admission";
        Assert.assertTrue(driver.getCurrentUrl().contains(expected));
    }
}
