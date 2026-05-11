Feature: Data Table Grid Verifications

  Background:
    Given the user navigates to the Data Table practice page
    And the data table finishes loading

  @TC01
  Scenario: Verify all table column headers are present
    Then the table headers count should be 6
    And the table headers should include the following:
      | Sr No.         |
      | Book Name      |
      | Book Genre     |
      | Book Author    |
      | Book ISBN      |
      | Book Published |

  @TC02
  Scenario: Count the total number of rows in the data table
    Then exactly 10 data rows should be present in the table body

  @TC03
  Scenario: Read a cell value from a specific row and column
    Then the cell in row 1 and column 2 should contain a non-empty string

  @TC04
  Scenario: Find a book row by author name
    When the user notes the author name from the first row
    Then the row matching that author name should be found and visible

  @TC05
  Scenario: Verify the table is not empty after page load
    Then at least one data row should be visible in the table

  @TC06
  Scenario: Assert the ISBN column contains only string values
    Then all values in the ISBN column should be non-empty strings