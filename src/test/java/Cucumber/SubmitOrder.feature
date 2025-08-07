
@tag
Feature: Purchase order
  I want to use this template for my feature file
  
  Background:
  Given I landed on Ecommerce page
  
  @tag2
  Scenario Outline: Positive case of purchasing order
    Given Logged in with <Email> and <Password>
    When I checkout and submit the order
    Then I verify the message
    Then I do quit the browser

    Examples: 
      | Email  | Password |
      | www.srm10@gmail.com |Sriram@12345|
      | www.srm10@gmail.com |Sriram@12345|
