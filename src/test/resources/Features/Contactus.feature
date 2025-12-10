Feature: Contact Us Form

  Scenario: Submit the Contact Us form successfully
    Given user is on the Contact Us page
    When user enters contact details
    And clicks the submit button
    Then form should be submitted successfully
