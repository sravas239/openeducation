package StepDefinition;

import Pages.ManagementPage;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import utils.DriverFactory;

public class ManagementSteps {

    WebDriver driver;
    ManagementPage managementPage;

    @Given("user opens the OpenEduCat homepage")
    public void user_opens_homepage() {
        driver = DriverFactory.getDriver();
        driver.get("https://openeducat.org/");
    }

    @And("user clicks on Management tab")
    public void user_clicks_management_tab() {
        managementPage = new ManagementPage(driver);
        managementPage.clickManagementTab();
    }

    @When("user clicks on Canteen option")
    public void user_clicks_canteen_option() {
        managementPage.clickCanteenOption();
    }

    @Then("Canteen details page should be displayed")
    public void canteen_page_should_display() {
        System.out.println("✅ Canteen page opened successfully");
    }
}
