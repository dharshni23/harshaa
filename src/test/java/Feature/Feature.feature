Feature: Login page visibility

  Scenario: Login page shows required fields
    Given user is on login page
    Then login page should display username, password and login button