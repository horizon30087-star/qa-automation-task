Feature: Login Validation

Scenario: Invalid Login

Given user is on login page
When user enters invalid username and password
And clicks login button
Then error message should be displayed