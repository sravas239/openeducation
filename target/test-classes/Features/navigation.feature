Feature: Validate top menu navigation on OpenEduCat

  Scenario Outline: User navigates to <MenuName> page
    Given user opens OpenEduCat website
    When user clicks on "<MenuName>" menu
    Then "<MenuName>" page should open successfully

    Examples:
      | MenuName   |
      | Demo       |
      | Pricing    |
     
