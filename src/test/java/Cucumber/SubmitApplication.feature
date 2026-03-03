@tag
Feature: purchase the order from Ecommerce website
I want to use this template for my feature file

Background:
Given I landed on Ecommerce page

@Regression
Scenario Outline: Positive Test of Submitting the order
Given Logged in with username <username> and password <password>
When I add product to <productName> cart
And Checkout <productName> and submit the order
Then "Thankyou for the order." message is displayed on confirmation page

Examples:
|username                        | password  | productName    |
|santoshmeesala94@gmail.com      |  Msk5280@ | ADIDAS ORIGINAL|


  