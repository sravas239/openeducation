Feature: OpenEduCat Sign Up

  Scenario: User fills the sign-up form successfully
    Given User is on OpenEduCat Sign Up page
    When User enters Name as "John Doe"
    And User enters Organization Name as "ABC School"
    And User enters Email as "johndoe@example.com"
    And User enters Phone as "9876543210"
    And User enters Password as "Password123"
    And User enters Confirm Password as "Password123"
    And User enters Street as "MG Road"
    And User enters City as "Bangalore"
    And User enters Zip as "560001"
    And User selects Country as "India"
    And User enters Tax ID as "123456"
    And User clicks on Sign Up button
    Then User should see a confirmation or welcome message
