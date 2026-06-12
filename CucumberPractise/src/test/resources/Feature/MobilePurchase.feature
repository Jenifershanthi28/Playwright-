#Author: your.email@your.domain.com
Feature: Mobile Purchase

  Background: 
    Given user launches browser
    And user handles popup

  Scenario: Nokia Smart Phone
    When user searches nokia mobile
    And user chooses mobile
    Then user handles window
    And user takes screenshot

  Scenario Outline: Smart Phones
    When user searches 
    | samsung  | one plus |iphone   |
    Then user handles windows
      