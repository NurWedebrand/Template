Feature: Etsy Search Functionality
  Agile Story: User should be able to type any keyword and see relevant information


  Scenario: Etsy Search Functionality Title Verification
    Given User is on "https://www.etsy.com"
    When User types "Wooden spoon" in the search box
    And User clicks search button
    Then User sees "Wooden spoon - Etsy" is in the title


