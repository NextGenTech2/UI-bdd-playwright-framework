package com.ui.framework.steps;

import com.deque.html.axecore.playwright.AxeBuilder;
import com.microsoft.playwright.Response;
import com.ui.framework.config.ConfigManager;
import com.ui.framework.context.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class CommonSteps {

    private final TestContext testContext;
    private Response lastNavigationResponse;
    private boolean consoleErrorOccurred = false;

    public CommonSteps(TestContext testContext) {
        this.testContext = testContext;
    }

    @Given("the user navigates to the {string} page")
    public void navigateToPage(String path) {
        String baseUrl = ConfigManager.getBaseUrl();
        testContext.getPage().navigate(baseUrl + path);
    }

    @Given("the user navigates to the {string} page and captures the response")
    public void navigateToPageAndCaptureResponse(String path) {
        String baseUrl = ConfigManager.getBaseUrl();
        
        // Setup listener to catch unhandled JS errors
        testContext.getPage().onPageError(error -> consoleErrorOccurred = true);
        
        lastNavigationResponse = testContext.getPage().navigate(baseUrl + path);
    }

    @Then("the page should load successfully with HTTP {int} status")
    public void verifyPageLoadStatus(int expectedStatus) {
        Assert.assertNotNull(lastNavigationResponse, "No navigation response was captured. Ensure you used the '...and captures the response' step.");
        Assert.assertEquals(lastNavigationResponse.status(), expectedStatus, "Page did not load with expected HTTP status.");
    }

    @Then("no JS console errors should be present")
    public void verifyNoJsConsoleErrors() {
        Assert.assertFalse(consoleErrorOccurred, "JavaScript console/page errors were detected on load.");
    }

    @Then("the browser URL should end with {string}")
    @Then("the browser URL should contain {string}")
    public void verifyBrowserUrl(String expectedUrlPart) {
        String currentUrl = testContext.getPage().url();
        Assert.assertTrue(currentUrl.contains(expectedUrlPart), "Expected URL to contain: " + expectedUrlPart + " but was: " + currentUrl);
    }

    @When("the user presses the {string} key")
    public void pressKey(String key) {
        testContext.getPage().keyboard().press(key);
    }

    @When("the browser is resized to viewport {int} by {int}")
    public void resizeBrowser(int width, int height) {
        testContext.getPage().setViewportSize(width, height);
    }

    @When("the user refreshes the page")
    public void userRefreshesThePage() {
        testContext.getPage().reload();
    }

    @Then("the page title should be {string}")
    public void verifyPageTitle(String expectedTitle) {
        String actualTitle = testContext.getPage().title();
        Assert.assertEquals(actualTitle, expectedTitle, "Page title does not match.");
    }

    @Then("the page title should contain {string}")
    public void verifyPageTitleContains(String expectedTitlePart) {
        String actualTitle = testContext.getPage().title();
        Assert.assertTrue(actualTitle.contains(expectedTitlePart), 
                "Page title does not contain expected text. Actual Title: " + actualTitle);
    }

    @Then("the text {string} should be visible on the page")
    public void verifyTextVisibleOnPage(String expectedText) {
        boolean isVisible = testContext.getPage().getByText(expectedText).first().isVisible();
        Assert.assertTrue(isVisible, "Expected text '" + expectedText + "' was not visible on the page.");
    }

    @Then("the page should have no accessibility violations")
    public void verifyNoAccessibilityViolations() {
        AxeBuilder axeBuilder = new AxeBuilder(testContext.getPage());
        var axeResults = axeBuilder.analyze();
        Assert.assertTrue(axeResults.violationFree(), "Accessibility violations (WCAG) were found on the page.");
    }

    @Then("the page should have no accessibility violations excluding {string}")
    public void verifyNoAccessibilityViolationsExcluding(String excludeSelector) {
        AxeBuilder axeBuilder = new AxeBuilder(testContext.getPage()).exclude(excludeSelector);
        var axeResults = axeBuilder.analyze();
        Assert.assertTrue(axeResults.violationFree(), "Accessibility violations (WCAG) were found on the page (excluding: " + excludeSelector + ").");
    }
}