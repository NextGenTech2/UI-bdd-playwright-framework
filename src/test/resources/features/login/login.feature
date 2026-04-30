Feature: User Login
  As a user of the application
  I want to log in with my credentials
  So that I can access my account dashboard

  @regression @ui
  Scenario: Successful login with valid credentials
    Given the user is on the login page
    When the user logs in with "bewith.niraj@gmail.com" credentials from external data
    And the user refreshes the page 
    Then the user should see the dashboard page with "title":
      | title                                                    |
      | QA Playground: Practice Automation Testing with Selenium |

  @smoke @ui
  Scenario Outline: Verify Progress Stats
    Given the user is on the login page
    When the user logs in with "bewith.niraj@gmail.com" credentials from external data
    And the user refreshes the page 
    Then the dashboard should show overall percentage as "<percent>"
    And the topic count should be "<topics>"

    Examples:
      | percent | topics          |
      | 16%     | 10 / 64 topics  |
