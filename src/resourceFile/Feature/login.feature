
Feature: Login into Coursera page

  Background:
    Given go to Coursera home page

  Scenario Outline: Login into Coursera website
    Given locate search bar in the website "<course_name>"
    When retrive the title of the string
    Then quit the browser

    Examples:
      | course_name     |
      | Web development |
