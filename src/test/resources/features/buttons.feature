Feature: Buttons Interactions and Validations
  As a user interacting with the QA Playground Buttons practice page
  I want to interact with various types of buttons
  So that I can verify their behaviors, states, and styling

  Background:
    Given the user navigates to the Buttons practice page

  @TC01
  Scenario: TC01 - Verify button is clickable and triggers action
    When the user clicks the primary button
    Then the expected action message should appear

  @TC02
  Scenario: TC02 - Verify button displays the correct label text
    Then the primary button text should match the expected label "Go To Home"

  @TC03
  Scenario: TC03 - Verify button triggers the correct action on click
    When the user clicks the primary button
    Then the resulting state should match the expectation

  @TC04
  Scenario: TC04 - Verify double-click button triggers double-click action
    When the user double-clicks the double-click button
    Then the double-click success message should appear

  @TC05
  Scenario: TC05 - Verify right-click button triggers context menu action
    When the user right-clicks the right-click button
    Then the right-click feedback message should appear

  @TC06
  Scenario: TC06 - Verify disabled button cannot be clicked
    Then the disabled button should be identified as disabled
    When the user attempts to click the disabled button
    Then no action should be triggered by the disabled button

  @TC07
  Scenario: TC07 - Verify button is enabled when it should be
    Then the primary button should be enabled
    And the primary button should not have the disabled attribute

  @TC08
  Scenario: TC08 - Verify button is responsive on different screen sizes
    When the browser is resized to mobile viewport "375" by "812"
    Then the primary button should be fully visible
    And the primary button should remain clickable at mobile size

  @TC09
  Scenario: TC09 - Verify button is accessible via keyboard
    When the user tabs to the primary button
    And the user presses the Enter key
    Then the expected action message should appear

  @TC10
  Scenario: TC10 - Verify button is accessible to screen readers
    Then the primary button should have a valid text label or aria-label
    And the element should have a valid button role or be a native button

  @TC11
  Scenario: TC11 - Verify button hover state is visually distinct
    When the user hovers over the primary button
    Then the button styling should change to indicate hover state

  @TC12
  Scenario: TC12 - Verify button state resets after page refresh
    When the user clicks the state-changing button
    And the user refreshes the page
    Then the button should return to its default state

  @TC13
  Scenario: TC13 - Verify button does not overlap other page elements
    Then the primary button bounding box should not intersect with adjacent elements

  @TC14
  Scenario: TC14 - Verify button styling matches design specification
    Then the primary button background color should match the expected value
    And the primary button font size and weight should be correct
    And the primary button border-radius and padding should match the design

  @TC15
  Scenario: TC15 - Verify button page loads without errors
    # We navigate explicitly here to capture the network response status
    Given the user navigates to the Buttons practice page and captures the response
    Then the page should load successfully with HTTP 200 status
    And all primary buttons should be visible in the DOM