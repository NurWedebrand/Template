Feature: Google search functionality
  Agile Story: User should be able to type any keyword and see relevant information
  @wip
  Scenario: Google search functionality title verification
    Given user is on  "https://www.google.com/"
    When user types "hello kitty" in the search box and hits enter
    Then user sees "hello kitty - Google Search" in the title