Feature: Link Validation and Interaction
  As a user
  I want to interact with various types of links
  So that I can verify their behavior, destination, and accessibility

  Background:
    Given the user navigates to the Links practice page

  @TC01
  Scenario: Verify link navigates to the correct URL on click
    When the user clicks the "Home" link
    Then the browser URL should be the home page URL

  @TC02
  Scenario: Verify link text matches expected label
    Then the "Home" link text should be "Home"

  @TC03
  Scenario: Verify external link opens in a new tab
    When the user clicks the "Open in New Tab" link
    Then a new tab should be opened with the correct external URL
    And the "Open in New Tab" link should have the target "_blank"

  @TC04
  Scenario: Verify internal link stays in the same tab
    When the user clicks the "Go to Home" link
    Then no new tab should be opened
    And the browser URL should change to the expected internal path

  @TC05
  Scenario: Verify broken link returns HTTP error status
    When the user checks the status of the broken link
    Then the response status should be a 404 error

  @TC06
  Scenario: Verify link is keyboard accessible
    When the user tabs to the "Go to Home" link
    And the link should receive focus with a visible focus ring
    When the user presses Enter on the focused link
    Then the browser should navigate to the home page

  @TC07
  Scenario: Verify link href attribute contains the correct URL
    Then the href attribute of the "Go to Home" link should be the correct URL

  @TC08
  Scenario: Verify link has accessible label for screen readers
    Then each link on the page should have a descriptive text or an aria-label
    And no link text should be ambiguous like "click here"

  @TC09
  Scenario: Verify link hover state is visually distinct
    When the user hovers over the "Go to Home" link
    Then the link's appearance should change to indicate a hover state

  @TC10
  Scenario: Verify right-click on link shows browser context menu
    When the user right-clicks the "Go to Home" link
    Then the browser's native context menu should appear

  @TC11
  Scenario: Verify link with dynamic URL resolves correctly
    When the user inspects the dynamic link
    Then its href attribute should resolve to a valid and expected URL pattern

  @TC12
  Scenario: Verify link page loads without console errors
    Given the user navigates to the Links practice page and captures the response
    Then the links page should load successfully with HTTP 200 status
    And no JS console errors should be present
    And all primary links should be visible and clickable