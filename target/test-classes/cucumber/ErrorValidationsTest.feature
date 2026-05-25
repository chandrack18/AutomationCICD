@tag
Feature: Error validation


 @ErrorValidation
  Scenario Outline: Rest for error validation
    Given I landed on Ecommerce page
   When  Logged in with username <Username> and password <Password>
    Then "Incorrect email or password." message is displayed

    Examples:
      | Username              | Password  |
      | chandrack18@gmail.com | Demo@1232 |
