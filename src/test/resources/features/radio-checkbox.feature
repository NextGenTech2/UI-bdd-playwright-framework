Feature: Radio Buttons and Checkboxes Handling
  As a user
  I want to interact with radio buttons and checkboxes
  So that I can verify their selection, state changes, and accessibility

  Background:
    Given the user navigates to the Radio and Checkbox practice page

  @TC01
  Scenario: Verify radio button is selected on click
    When the user clicks the first radio button
    Then the first radio button should be selected

  @TC02
  Scenario: Verify selecting another radio deselects the previous one
    When the user clicks the first radio button
    And the first radio button should be selected
    When the user clicks the second radio button
    Then the first radio button should be deselected
    And the second radio button should be selected

  @TC03
  Scenario: Verify only one radio button can be selected at a time
    When the user clicks each radio button in the group one by one
    Then only the clicked radio button should be selected after each click
    And all other radio buttons should be deselected

  @TC04
  Scenario: Verify radio button label text is correct
    Then the radio button labels should match the expected values

  @TC05
  Scenario: Verify radio button state persists after page interaction
    When the user selects a radio button
    And the user interacts with other elements on the page
    Then the originally selected radio button should remain selected

  @TC06
  Scenario: Verify checkbox can be checked
    When the user clicks the first checkbox
    Then the first checkbox should be checked

  @TC07
  Scenario: Verify checkbox can be unchecked
    Given the first checkbox is checked
    When the user clicks the first checkbox to uncheck it
    Then the first checkbox should be unchecked

  @TC08
  Scenario: Verify multiple checkboxes can be selected simultaneously
    When the user clicks the first checkbox
    And the first checkbox should be checked
    When the user clicks the second checkbox
    Then both the first and second checkboxes should be checked at the same time

  @TC09
  Scenario: Verify radio buttons are keyboard navigable
    When the user tabs to the radio button group
    And the user uses arrow keys to navigate between options
    Then each focused radio button should be selected

  @TC10
  Scenario: Verify checkbox is keyboard togglable
    When the user tabs to a checkbox element
    And the user presses the Space key
    Then the checkbox should be unchecked
    When the user presses the Space key again
    Then the checkbox should be checked

  @TC11
  Scenario: Verify disabled radio button cannot be selected
    When the user attempts to click the disabled radio button
    Then the disabled radio button should remain unselected
    And the disabled radio button should be identified as disabled

  #@TC12 
  #Scenario: Verify disabled checkbox cannot be toggled
   # When the user attempts to click the disabled checkbox
   # Then the disabled checkbox state should not change

  @TC13
  Scenario: Verify radio button group is accessible to screen readers
    Then each radio button should have an associated label
    And the radio group should have a fieldset and legend or aria-label
    And the aria-checked attribute should reflect the current selection state

  @TC14
  Scenario: Verify radio button visual state changes on selection
    When the user observes the unselected radio button appearance
    And the user clicks the radio button
    Then the visual indicator filled circle should appear

  @TC15
  Scenario: Verify radio and checkbox elements load without errors
    Given the user navigates to the Radio and Checkbox practice page and captures the response
    Then the radio and checkbox page should load successfully with HTTP 200 status
    And no JS console errors should be present
    And all radio buttons and checkboxes should be visible on the page