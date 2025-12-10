  
    Feature: Verify Core Features Functionality in Admin

  @Smoke
  Scenario: Verify user can open Admission page from Features -> Core menu
    Given User opens the browser
    When User navigates to OpenEduCat admin home page
    And User hovers on Features menu
    And User clicks on Core option
    And User clicks on Admission under Core
    Then Admission page should be displayed
    
