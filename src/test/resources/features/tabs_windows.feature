Feature: Tabs and Windows Handling
  As an automation tester
  I want to interact with links and buttons that open new tabs and windows
  So that I can verify multi-window handling and switching functionality

  Background: 
    Given the user navigates to the Tabs and Windows practice page

  @TC01
  Scenario: Open a link in a new tab and switch to it
    When the user clicks the 'Open Home Page' button
    Then a new tab should open with the home page
    And the new tab title should contain 'QA Playground'

  @TC02
  Scenario: Open multiple windows and print all window titles
    When the user clicks the 'Open Multiple Windows' button
    Then multiple windows or tabs should open
    And at least 2 window handles should exist
    And the titles of all open windows should be printed

  @TC03
  Scenario: Switch back to the parent window after switching to child
    When the user stores the parent window handle
    And the user opens a child tab using the 'Open Home Page' button
    And the user switches to the child tab
    And the user switches back to the parent window
    Then the current page title should match the tabs-windows page title

  @TC04
  Scenario: Close the child window and verify focus returns to parent
    When the user opens a child tab using the 'Open Home Page' button
    And the user closes the child window
    Then only one window handle should remain and the parent page should be active

  @TC05
  Scenario: Verify Ctrl+click opens a link in a new tab
    When the user performs a Ctrl+click on a link on the page
    Then a new tab should open