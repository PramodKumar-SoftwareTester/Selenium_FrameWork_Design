@tag
  Feature: Purchase the Order from Ecommerce Website
    I want to use this template for my feature File

    Background:
      Given I landed on Ecommmerce Page

  @Regression
  Scenario Outline:Positive Test Of Submitting the Order
    Given Logged in with Username <name> and password <password>
    When I added product <productName> to Cart
    And Checkout <productName> and submit the order
    Then "THANKYOU FOR THE ORDER." message is displayed on Confirmation Page

    Examples:
      | name                  | password     | productName | confirmation message   |
      | pramodkumar@gmail.com | Pk1234567890@ | ZARA COAT 3 | THANKYOU FOR THE ORDER.|

