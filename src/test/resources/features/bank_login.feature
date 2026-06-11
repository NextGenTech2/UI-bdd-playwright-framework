Feature: Bank Login Functionality
  As a user of the bank application
  I want to log in securely and see appropriate UI elements based on my role
  So that I can access my dashboard and accounts safely

  Background:
    Given the user navigates to the "/bank" page

  @TC-LOGIN-01
  Scenario: Successful login with admin credentials
    When the user enters "admin" into the username field
    And the user enters "admin123" into the password field
    And the user clicks the bank login button
    Then the browser should redirect to "/bank/dashboard"
    And the page title element should display "Dashboard"

  @TC-LOGIN-02
  Scenario Outline: Failed login shows error alert for various invalid credentials
    When the user enters "<username>" into the username field
    And the user enters "<password>" into the password field
    And the user clicks the bank login button
    Then the error alert should be visible
    And the error alert should contain "<expected_error>"
    And the browser URL should be "/bank"

    Examples:
      | username | password | expected_error               |
      | wrong    | wrong123 | Invalid username or password |
      | admin    | wrong123 | Invalid username or password |
      |          | admin123 | Username is required         |

  @TC-LOGIN-03
  Scenario: Toggle password visibility hides and reveals password text
    When the user enters "AnyPass123" into the password field
    Then the password input type attribute should be "password"
    When the user clicks the toggle password visibility button
    Then the password input type attribute should be "text"
    When the user clicks the toggle password visibility button
    Then the password input type attribute should be "password"

  @TC-LOGIN-04
  Scenario: Pressing Enter in the password field submits the login form
    When the user enters "admin" into the username field
    And the user enters "admin123" into the password field
    And the user presses the Enter key in the password field
    Then the browser should redirect to "/bank/dashboard"

  @TC-LOGIN-05
  Scenario: Read-only viewer login grants restricted access
    When the user enters "viewer" into the username field
    And the user enters "viewer123" into the password field
    And the user clicks the bank login button
    Then the browser should redirect to "/bank/dashboard"
    And the viewer badge should be visible with text "Read-only"
    And the role indicator should contain "Read-only Viewer"
    When the user navigates to the "/bank/accounts" page
    Then the 'Add New Account' button should not be present