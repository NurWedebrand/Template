@wip
Feature: Login Functionality
#positive
  Scenario: Verify that the user can log in with valid credentials
    Given the user is on the login page
    When the user enters the username "tomsmith" and the password "SuperSecretPassword!"
    And clicks the login button
    Then the user should be redirected to "The Internet" page
    And the user should see the succes message "You logged into a secure area!"
#negative1
  Scenario: Verify that the user cannot log in with a valid username and an invalid password
    Given the user is on the login page
    When the user enters the username "tomsmith" and the password "SuperSecretPasswo"
    And clicks the login button
    Then the user should see the error message "Your password is invalid!"
#negative2
  Scenario: Verify that the user cannot log in with a valid password and an invalid username
    Given the user is on the login page
    When the user enters the username "tomsmit" and the password "SuperSecretPassword!"
    And clicks the login button
    Then the user should see the error message "Your username is invalid!"




