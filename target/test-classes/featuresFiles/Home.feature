@Home
Feature: Home Page

@Home1
Scenario: Verify category section is visible
     Given User in login page
    When user click on the Home page
    When User checks the category section
    Then "MEN", "WOMEN", and "KIDS" categories should be displayed

 @Home2
 Scenario: Verify the home page with Automation Excerise
 Given User in login page
 When user click on the Home page
 Then Verify the "Automation" text
 
 @Home3
 Scenario: Verify user able to add items in carts 
 Given User in login page
 When user click on the Home page
 And Click on the Add to Cart option