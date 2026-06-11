package com.ui.framework.steps;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.WaitForSelectorState;
import com.ui.framework.config.ConfigManager;
import com.ui.framework.context.TestContext;
import com.ui.framework.pages.BankLoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class BankLoginSteps {

    private final TestContext testContext;
    private final BankLoginPage bankLoginPage;

    public BankLoginSteps(TestContext testContext) {
        this.testContext = testContext;
        this.bankLoginPage = new BankLoginPage(testContext.getPage());
    }

    @When("the user enters {string} into the username field")
    public void enterUsername(String username) {
        bankLoginPage.enterUsername(username);
    }

    @When("the user enters {string} into the password field")
    public void enterPassword(String password) {
        bankLoginPage.enterPassword(password);
    }

    @When("the user clicks the bank login button")
    public void clickLogin() {
        bankLoginPage.clickLogin();
    }

    @Then("the browser should redirect to {string}")
    public void verifyRedirect(String expectedPath) {
        // Wait for the URL to change to the expected path
        testContext.getPage().waitForURL("**" + expectedPath);
        String currentUrl = testContext.getPage().url();
        Assert.assertTrue(currentUrl.endsWith(expectedPath), "Expected URL to end with: " + expectedPath + " but was: " + currentUrl);
    }

    @Then("the page title element should display {string}")
    public void verifyPageTitle(String expectedTitle) {
        Locator titleLocator = bankLoginPage.getPageTitleLocator();
        Assert.assertEquals(titleLocator.innerText().trim(), expectedTitle, "Page title does not match.");
    }

    @Then("the error alert should be visible")
    public void verifyErrorAlertVisible() {
        Locator alertLocator = bankLoginPage.getErrorAlertLocator();
        // Explicitly wait for the alert to become visible in the DOM
        alertLocator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        Assert.assertTrue(alertLocator.isVisible(), "Error alert is not visible.");
    }

    @Then("the error alert should contain {string}")
    public void verifyErrorAlertContains(String expectedText) {
        Locator alertLocator = bankLoginPage.getErrorAlertLocator();
        String alertText = alertLocator.innerText();
        Assert.assertTrue(alertText.contains(expectedText), "Error alert did not contain expected text: " + expectedText);
    }

    @Then("the browser URL should be {string}")
    public void verifyBrowserUrl(String expectedPath) {
        String currentUrl = testContext.getPage().url();
        Assert.assertTrue(currentUrl.endsWith(expectedPath), "Expected URL to end with: " + expectedPath + " but was: " + currentUrl);
    }

    @Then("the password input type attribute should be {string}")
    public void verifyPasswordInputType(String expectedType) {
        String actualType = bankLoginPage.getPasswordInputType();
        Assert.assertEquals(actualType, expectedType, "Password input type does not match.");
    }

    @When("the user clicks the toggle password visibility button")
    public void clickTogglePasswordVisibility() {
        bankLoginPage.clickTogglePasswordVisibility();
    }

    @When("the user presses the Enter key in the password field")
    public void pressEnterInPassword() {
        bankLoginPage.pressEnterInPassword();
    }

    @Then("the viewer badge should be visible with text {string}")
    public void verifyViewerBadge(String expectedText) {
        Locator badgeLocator = bankLoginPage.getViewerBadgeLocator();
        badgeLocator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        Assert.assertTrue(badgeLocator.isVisible(), "Viewer badge is not visible.");
        Assert.assertEquals(badgeLocator.innerText().trim(), expectedText, "Viewer badge text does not match.");
    }

    @Then("the role indicator should contain {string}")
    public void verifyRoleIndicator(String expectedRole) {
        Locator roleLocator = bankLoginPage.getRoleIndicatorLocator();
        Assert.assertTrue(roleLocator.innerText().contains(expectedRole), "Role indicator does not contain expected role.");
    }

    @Then("the 'Add New Account' button should not be present")
    public void verifyAddNewAccountButtonNotPresent() {
        Locator btnLocator = bankLoginPage.getAddNewAccountBtnLocator();
        // We don't wait here because we are asserting non-presence
        Assert.assertFalse(btnLocator.isVisible(), "'Add New Account' button should not be present.");
    }
}