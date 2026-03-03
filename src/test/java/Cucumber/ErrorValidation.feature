@tag
Feature: Error Validation

@ErrorValidation
Scenario Outline: Title of your Scenarion outline
Given I landed on Ecommerce page
When Logged in with username <username> and password <password>
Then "Incorrect email or password." message is displayed

Examples:

|username                        | password  | 
|santoshmeesala@gmail.com      |  Msk5280@   | 



