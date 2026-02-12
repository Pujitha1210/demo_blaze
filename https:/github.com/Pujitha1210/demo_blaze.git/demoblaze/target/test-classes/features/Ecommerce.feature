Feature: Ecommerce Automation  End to End Flow

  Scenario: Complete order flow
    Given user is logged into Automation Test Store
    When user searches and sort the products
    And user add and reviews cart
    And user completes checkout
    And user contact the owner
    And user logout