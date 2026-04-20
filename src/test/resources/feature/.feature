Feature: Food Order Login

  Background:
    Given user launches the food order application

  Scenario: Successful login with valid credentials
    When user clicks on browse menu
    And user clicks on login
    And user enters email "pradeep@grafterr.com"
    And user enters password "Shiva@123456"
    And user clicks on login button
    Then user should be logged in successfully

  Scenario: Login with invalid credentials
    When user clicks on browse menu
    And user clicks on login
    And user enters email "wrong@email.com"
    And user enters password "wrongpassword"
    And user clicks on login button
    Then error message should be displayed
