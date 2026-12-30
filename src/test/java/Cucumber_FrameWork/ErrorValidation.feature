@tag
Feature: Purchase the Order from Ecommerce Website
  I want to use this template for my feature File


  @ErrorValidation
  Scenario Outline:Error Validation on Login Page
    Given I landed on Ecommmerce Page
    When Logged in with Username <name> and password <password>
    Then "Incorrect email or password." error message is displayed on Login Page

    Examples:
      | name                  | password     |
      | pramodkumar@gmail.com | Pramod123    |