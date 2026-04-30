Feature: Input Fields Interactions and Validations
  As a user interacting with the QA Playground Input Fields practice page
  I want to interact with various types of input fields
  So that I can verify standard input behaviors, states, and attributes

  Background:
    Given the user navigates to the Input Fields practice page

  @TC01
  Scenario: TC01 - Verify successful movie name input
    When the user enters "Inception" into the movie input field
    Then the movie input field should display "Inception"

  @TC02
  Scenario: TC02 - Verify input placeholder disappears on typing
    When the user types into the movie input field
    Then the placeholder text should no longer be visible

  @TC03
  Scenario: TC03 - Verify keyboard tab triggers focus change after append
    When the user appends " additional text" to the append input field
    And the user presses the Tab key
    Then the focus should successfully shift to the next element

  @TC04
  Scenario: TC04 - Verify appended text value is retained in the field
    When the user appends " additional text" to the append input field
    Then the append input field should retain the appended text value

  @TC05
  Scenario: TC05 - Verify text present inside input field matches expected value
    Then the text inside the value input field should match "QA PlayGround"

  @TC06
  Scenario: TC06 - Verify getAttribute returns the correct input value
    Then the "value" attribute of the value input field should return "QA PlayGround"

  @TC07
  Scenario: TC07 - Verify input field text can be cleared successfully
    When the user clears the clearable input field
    Then the clearable input field should have no text

  @TC08
  Scenario: TC08 - Verify field is empty after executing clear action
    When the user triggers the clear action on the clearable input field
    Then the clearable input field should be completely empty

  @TC09 @TC10
  Scenario: TC09 & TC10 - Verify disabled input field behavior
    Then the disabled input field should be identified as disabled
    And the user should not be able to edit the disabled input field

  @TC11 @TC12
  Scenario: TC11 & TC12 - Verify readonly input field behavior
    Then the "readonly" attribute of the readonly input field should evaluate to true
    And the readonly input field should not accept user typing