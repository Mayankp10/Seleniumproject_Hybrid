@tag
Feature: Testing Login functionality
Scenario: Verify for correct credentials
    Given Browser is opened
    When  Enter correct credentials
    Then  Application should be navigated to home page