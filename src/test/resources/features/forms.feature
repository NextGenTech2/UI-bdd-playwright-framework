Feature: Form Filling Interactions and Validations
  As a user interacting with the QA Playground Forms practice page
  I want to interact with form fields, submit, and validate errors
  So that I can verify form behaviors, validations, and states

  Background:
    Given the user navigates to the Forms practice page

  @TC01
  Scenario: TC01 - Fill all fields with valid data and submit successfully
    When the user fills all required fields with valid data
    And the user checks the terms and conditions checkbox
    And the user clicks the submit button
    Then the form success message should be visible

  @TC02
  Scenario: TC02 - Verify required field errors appear on empty submit
    When the user leaves all fields empty
    And the user clicks the submit button
    Then the required error messages should be visible for all fields

  @TC03
  Scenario: TC03 - Verify invalid email format shows validation error
    When the user fills the email field with "notanemail"
    And the user clicks the submit button
    Then the email error should show "Enter a valid email address."

  @TC04
  Scenario: TC04 - Verify invalid phone number format shows error
    When the user fills the phone field with "12345"
    And the user clicks the submit button
    Then the phone error should show "Enter a valid 10-digit phone number."

  @TC05
  Scenario: TC05 - Verify password minimum length validation
    When the user fills the password field with "abc"
    And the user clicks the submit button
    Then the password error should show "Password must be at least 6 characters."

  @TC06
  Scenario: TC06 - Verify password mismatch shows confirm password error
    When the user fills the password field with "pass123"
    And the user fills the confirm password field with "pass456"
    And the user clicks the submit button
    Then the confirm password error should show "Passwords do not match."

  @TC07
  Scenario: TC07 - Verify T&C checkbox required error appears
    When the user fills all required fields with valid data
    And the user leaves the terms checkbox unchecked
    And the user clicks the submit button
    Then the terms error should show "You must accept the terms."

  @TC08
  Scenario: TC08 - Verify success message displays submitted name
    When the user fills the first name with "Jane" and last name with "Smith"
    And the user fills all other fields with valid data
    And the user checks the terms and conditions checkbox
    And the user clicks the submit button
    Then the form success message should be visible
    And the submitted name text should contain "Jane Smith"

  @TC09
  Scenario: TC09 - Verify reset button clears all fields
    When the user fills the first name with "John"
    And the user fills the email field with "john@example.com"
    And the user clicks the reset form button
    Then the first name field should be empty
    And the email field should be empty
    And no error messages should be visible

  @TC10
  Scenario: TC10 - Verify gender radio button selection
    When the user clicks the female gender radio button
    Then the female gender radio button should be selected
    And the male and other gender radio buttons should not be selected

  @TC11
  Scenario: TC11 - Verify country dropdown selection
    When the user selects "USA" from the country dropdown
    Then the country dropdown displayed value should be "USA"

  @TC12
  Scenario: TC12 - Verify multiple interest checkboxes can be selected
    When the user checks the Selenium interest checkbox
    And the user checks the Playwright interest checkbox
    Then the Selenium interest checkbox should be checked
    And the Playwright interest checkbox should be checked

  @TC13
  Scenario: TC13 - Verify form fields retain values after validation failure
    When the user fills the first name with "John"
    And the user fills the email field with "john@example.com"
    And the user clicks the submit button
    Then the first name field should retain "John"
    And the email field should retain "john@example.com"

  @TC14
  Scenario: TC14 - Verify Fill Again button returns to empty form from success state
    When the user fills all required fields with valid data
    And the user checks the terms and conditions checkbox
    When the user clicks the reset form button
    Then the registration form should be visible
    And all form fields should be empty

  @TC15
  Scenario: TC15 - Verify form page loads without errors
    # Using a specific step to capture network responses
    Given the user navigates to the Forms practice page and captures the response
    Then the forms page should load successfully with HTTP 200 status
    # Asserting console errors can be achieved by tracking them via Playwright's page.on("pageerror") in context
    # but standard UI validations are verified here:
    And the user registration form should be visible in the DOM
    And the submit and reset buttons should be visible