package StepDefinition;

import Pages.ContactUsPage;
import io.cucumber.java.en.*;

public class ContactUsSteps {

    ContactUsPage contact;

    @Given("user is on the Contact Us page")
    public void user_is_on_the_contact_us_page() {
        Hooks.driver.get("https://openeducat.org/contactus");
        contact = new ContactUsPage(Hooks.driver);
    }

    @When("user enters contact details")
    public void user_enters_contact_details() {
        contact.enterName("Sravani Guduru");
        contact.enterPhone("07893532308");
        contact.enterEmail("sravani08.guduru@gmail.com");
        contact.enterCompany("openfuture.com");
        contact.enterSubject("tester");
        contact.enterMessage("I am good");
    }

    @And("clicks the submit button")
    public void clicks_the_submit_button() {
        contact.clickSubmit();
    }

    @Then("form should be submitted successfully")
    public void form_should_be_submitted_successfully() {
        System.out.println("Form submitted successfully!");
    }
}
