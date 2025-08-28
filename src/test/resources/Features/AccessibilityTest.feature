@Test
Feature: Accessibility Test of Demo Website
  Scenario: Home page Test
    Given SetUp Browser
    Given Open Home page "https://dequeuniversity.com/demo/mars/"
    Then Accessibility Test
    Then Tear Down the test