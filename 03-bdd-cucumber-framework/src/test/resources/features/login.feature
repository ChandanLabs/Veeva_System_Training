Feature: Login page Functionality
  
  Scenario: login with valid credentials
    Given user on the saucedemo page
    When user enters the username "standard_user" and password "secret_sauce"
    And user click on login button
    Then use should be redirected to Inventory page
    
  Scenario: login with invalid credentials
    Given user on the saucedemo page
    When user enters the invalid_username "chandan" and password "password"
    And user click on the login page
    Then user should be redicted to Inventory page
    