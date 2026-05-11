Feature: Alerts and Dialogs Handling
  As a user
  I want to interact with different types of alerts and dialogs
  So that I can verify their behavior and state changes

  Background:
    Given the user navigates to the Alerts and Dialogs practice page

  @TC01
  Scenario: Accept a simple browser alert and verify it closes
    Given the user configures the browser to accept alerts
    When the user clicks the 'Simple Alert' button
    Then the alert is dismissed and the page remains interactive

  @TC02
  Scenario: Get text from a simple browser alert before accepting
    Given the user configures the browser to expect the alert text "Welcome to QA PlayGround!" and accept it
    When the user clicks the 'Simple Alert' button
    Then the alert is dismissed

  @TC03
  Scenario: Accept a confirm dialog and verify accepted state
    Given the user configures the browser to accept dialogs
    When the user clicks the 'Confirm Alert' button
    Then the result display shows "Result: Accepted"

  @TC04
  Scenario: Dismiss a confirm dialog and verify dismissed state
    Given the user configures the browser to dismiss dialogs
    When the user clicks the 'Confirm Alert' button
    Then the result display shows "Result: Dismissed"

  @TC05
  Scenario: Enter text in a prompt dialog and accept it
    Given the user configures the browser to enter "John Doe" and accept the prompt
    When the user clicks the 'Prompt Alert' button
    Then the prompt result display shows "John Doe"

  @TC06
  Scenario: Dismiss a prompt dialog and verify no input is captured
    Given the user configures the browser to dismiss dialogs
    When the user clicks the 'Prompt Alert' button
    Then the prompt result display is empty or not visible

  @TC07
  Scenario: Verify toast notification appears after triggering
    When the user clicks the 'Toast Alert' button
    Then the toast notification should appear
    And the toast text should contain "This is simple toast"

  @TC08
  Scenario: Close a modal/sweet alert using the Cancel button
    When the user clicks the 'Sweet Alert' button
    And the user clicks the 'You Are!' cancel button inside the modal
    Then the modal dialog should be dismissed

  @TC09
  Scenario: Close an advanced dialog using the Close button
    When the user clicks the 'Share' button
    Then the dialog link input should be visible
    And the dialog input value should contain "qaplayground.com/practice/alerts-dialogs"
    When the user clicks the dialog Close button
    Then the dialog should be dismissed

  @TC10
  Scenario: Verify alerts page loads without errors
    Given the user navigates to the Alerts and Dialogs practice page and captures the response
    Then the alerts page should load successfully with HTTP 200 status
    And no JS console errors should be present
    And all 6 alert trigger buttons should be visible in the DOM