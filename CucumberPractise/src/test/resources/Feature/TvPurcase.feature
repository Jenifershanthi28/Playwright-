#Author: jeniferjohn289.email@your.domain.com
Feature: Tv Purchase
  I want to use this template for my feature file

  Background: 
    Given user launching browser
    And user launching flipkart

  Scenario: Realme
    When user search realme mobile
    And user handling window
    Then user getting the text of the mobile

  Scenario Outline: Samsung tv
    When user search  <samsung tv>
    And user handling window
    Then user take screenshot
