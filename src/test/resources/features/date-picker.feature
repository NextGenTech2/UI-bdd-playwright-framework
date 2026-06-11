Feature: Date Picker Handling
  As a user
  I want to interact with date picker inputs
  So that I can verify their values and constraints

  Background:
    Given the user navigates to the Date Picker practice page

  @TC01
  Scenario: Fill today's date in the date input and verify the value
    When the user fills the today's date input with "2024-03-28"
    Then the today's date input value should be "2024-03-28"

  @TC02
  Scenario: Enter a birthday date and assert the value is stored
    When the user fills the birthday input with "1995-06-15"
    Then the birthday input value should be "1995-06-15"

  @TC03
  Scenario: Fill a date range — start date and end date
    When the user fills the start date input with "2024-01-01"
    And the user fills the end date input with "2024-01-31"
    Then the start date input value should be "2024-01-01"
    And the end date input value should be "2024-01-31"

  @TC04
  Scenario: Verify date input rejects out-of-range date
    Then the restricted date input should have a minimum date constraint
    When the user attempts to set the restricted date input to an out-of-range date
    Then the restricted date input should reject the out-of-range value

  @TC05
  Scenario: Clear a date input and verify it becomes empty
    When the user fills the today's date input with a valid date
    And the user clears the today's date input
    Then the today's date input value should be empty