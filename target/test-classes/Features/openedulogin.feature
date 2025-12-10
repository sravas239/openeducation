Feature: Login functionality

Scenario: Login with valid credentials
    Given user is on login page
    When user enters login username as "johndoe@example.com"
    And user enters login password as "Password123"
    And user clicks login
    Then user should see dashboard
