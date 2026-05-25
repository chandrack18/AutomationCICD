@tag
Feature: Purchase the order from Ecommerce website

  Background:
    Given I landed on Ecommerce page

@Regression
  Scenario Outline: Positive test submitting the order
    Given Logged in with username <Username> and password <Password>
    When I add the product <Product name> to cart
    And Checkout <Product name> and sumbit the order
    Then "Thankyou for the order." is displayed on confirmation page

    Examples:
      | Username              | Password | Product name |
      | chandrack18@gmail.com | Demo@123 | ZARA COAT 3  |
