Feature: Management Module Validation

  Scenario: Validate navigation to Canteen functionality
    Given user opens the OpenEduCat homepage
    And user clicks on Management tab
    When user clicks on Canteen option
    Then Canteen details page should be displayed
