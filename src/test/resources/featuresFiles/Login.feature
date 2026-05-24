@login
Feature: Login Page

 Scenario: Succesful in login page with valid credential
 Given User in login page
 When User enter user name "arpit@gmail.com" and password "@3433"
 And Click on the Login button
 Then User redirect to home page