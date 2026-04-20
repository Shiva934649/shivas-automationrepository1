@smoke @sanity @regression
Feature: Food Order Login

Scenario: Successful food order category clicking
  Given user launches the food order application
  When user clicks on browse menu
  And user clicks on login
  And user enters email "pradeep@grafterr.com"
  And user enters password "Shiva@123456"
  And user clicks on login button
  And user clicks on category
  And user clicks on clickitem
  And user clicks on additem
  And user clicks on paybutton
  Then itemprice should be display correctly
  And user clicks on checkout
  And user clicks on finalpay
  And user clicks on backtohome
  And user clicks on deliveryservice
  And user enters postcode"EH6 6AX"
  And user clicks on proceedbutton
  
  
  
  
  @negative
Scenario Outline: Login with invalid credentials
  Given user launches the food order application
  When user clicks on browse menu
  And user clicks on login
  And user enters email "<email>"
  And user enters password "<password>"
  And user clicks on login button
  Then error message should be displayed

Examples:
  | email                | password |
  | wrong@mail.com       | 12345    |
  | shiva@123@gmail.com  | 12345    |
  | @johns@hotmail.com   | 12345    |
  | @Drona@hotmail.com   |Drona12345|
  