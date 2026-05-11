package com.ui.framework.steps;

import com.microsoft.playwright.Dialog;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.WaitForSelectorState;
import com.ui.framework.config.ConfigManager;
import com.ui.framework.context.TestContext;
import com.ui.framework.pages.AlertsDialogsPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.function.Consumer;

public class AlertsDialogsSteps {

    private final TestContext testContext;
    private final AlertsDialogsPage alertsDialogsPage;
    private Response lastNavigationResponse;
    
    // State tracking for verification
    private boolean alertHandled = false;
    private boolean consoleErrorOccurred = false;
    private Consumer<Dialog> dialogHandler;

    public AlertsDialogsSteps(TestContext testContext) {
        this.testContext = testContext;
        this.alertsDialogsPage = new AlertsDialogsPage(testContext.getPage());
    }

    /**
     * Helper method to safely attach a dialog listener.
     * Removes the previous listener (if any) to prevent multiple handlers from firing.
     */
    private void setDialogHandler(Consumer<Dialog> handler) {
        if (dialogHandler != null) {
            testContext.getPage().offDialog(dialogHandler);
        }
        dialogHandler = handler;
        testContext.getPage().onDialog(dialogHandler);
    }

    @Given("the user navigates to the Alerts and Dialogs practice page")
    public void navigateToAlertsDialogsPage() {
        String baseUrl = ConfigManager.getBaseUrl();
        testContext.getPage().navigate(baseUrl + "/practice/alerts-dialogs");
    }

    @Given("the user navigates to the Alerts and Dialogs practice page and captures the response")
    public void navigateToAlertsDialogsPageAndCaptureResponse() {
        String baseUrl = ConfigManager.getBaseUrl();
        
        // Setup a listener to catch page JS errors
        testContext.getPage().onPageError(error -> consoleErrorOccurred = true);
        
        lastNavigationResponse = testContext.getPage().navigate(baseUrl + "/practice/alerts-dialogs");
    }

    @Given("the user configures the browser to accept alerts")
    public void configureBrowserToAcceptAlerts() {
        setDialogHandler(dialog -> {
            dialog.accept();
            alertHandled = true;
        });
    }

    @Given("the user configures the browser to expect the alert text {string} and accept it")
    public void configureBrowserToExpectAlertTextAndAccept(String expectedText) {
        setDialogHandler(dialog -> {
            Assert.assertEquals(dialog.message(), expectedText, "Alert message did not match expected.");
            dialog.accept();
            alertHandled = true;
        });
    }

    @Given("the user configures the browser to accept dialogs")
    public void configureBrowserToAcceptDialogs() {
        setDialogHandler(dialog -> {
            dialog.accept();
            alertHandled = true;
        });
    }

    @Given("the user configures the browser to dismiss dialogs")
    public void configureBrowserToDismissDialogs() {
        setDialogHandler(dialog -> {
            dialog.dismiss();
            alertHandled = true;
        });
    }

    @Given("the user configures the browser to enter {string} and accept the prompt")
    public void configureBrowserToEnterTextAndAcceptPrompt(String promptText) {
        setDialogHandler(dialog -> {
            dialog.accept(promptText);
            alertHandled = true;
        });
    }

    @When("the user clicks the 'Simple Alert' button")
    public void clickSimpleAlertButton() {
        alertsDialogsPage.clickSimpleAlert();
    }

    @When("the user clicks the 'Confirm Alert' button")
    public void clickConfirmAlertButton() {
        alertsDialogsPage.clickConfirmAlert();
    }

    @When("the user clicks the 'Prompt Alert' button")
    public void clickPromptAlertButton() {
        alertsDialogsPage.clickPromptAlert();
    }

    @When("the user clicks the 'Toast Alert' button")
    public void clickToastAlertButton() {
        alertsDialogsPage.clickToastAlert();
    }

    @When("the user clicks the 'Sweet Alert' button")
    public void clickSweetAlertButton() {
        alertsDialogsPage.clickSweetAlert();
    }

    @When("the user clicks the 'Share' button")
    public void clickShareDialogButton() {
        alertsDialogsPage.clickShareDialog();
    }

    @When("the user clicks the 'You Are!' cancel button inside the modal")
    public void clickModalCancelButton() {
        alertsDialogsPage.clickModalCancel();
    }

    @When("the user clicks the dialog Close button")
    public void clickDialogCloseButton() {
        alertsDialogsPage.clickDialogClose();
    }

    @Then("the alert is dismissed and the page remains interactive")
    public void verifyAlertDismissedAndPageInteractive() {
        Assert.assertTrue(alertHandled, "The alert was never handled or triggered.");
        Assert.assertTrue(alertsDialogsPage.areAllAlertTriggersVisible(), "Page became un-interactive or lost elements.");
    }

    @Then("the alert is dismissed")
    public void verifyAlertDismissed() {
        Assert.assertTrue(alertHandled, "The alert was never handled or triggered.");
    }

    @Then("the result display shows {string}")
    public void verifyResultDisplayShows(String expectedText) {
        Assert.assertEquals(alertsDialogsPage.getConfirmResultText(), expectedText, "Confirm result text did not match.");
    }

    @Then("the prompt result display shows {string}")
    public void verifyPromptResultDisplayShows(String expectedText) {
        Assert.assertEquals(alertsDialogsPage.getPromptResultText(), expectedText, "Prompt result text did not match.");
    }

    @Then("the prompt result display is empty or not visible")
    public void verifyPromptResultEmptyOrHidden() {
        Assert.assertTrue(alertsDialogsPage.isPromptResultEmptyOrHidden(), "Prompt result display was visible and contained text.");
    }

    @Then("the toast notification should appear")
    public void verifyToastNotificationAppears() {
        alertsDialogsPage.getToastNotification().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        Assert.assertTrue(alertsDialogsPage.getToastNotification().isVisible(), "Toast notification did not appear.");
    }

    @Then("the toast text should contain {string}")
    public void verifyToastTextContains(String expectedText) {
        String actualText = alertsDialogsPage.getToastText();
        Assert.assertTrue(actualText.contains(expectedText), "Toast text '" + actualText + "' did not contain '" + expectedText + "'.");
    }

    @Then("the modal dialog should be dismissed")
    public void verifyModalDialogDismissed() {
        alertsDialogsPage.getModalDialog().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        Assert.assertFalse(alertsDialogsPage.getModalDialog().isVisible(), "The modal dialog is still visible.");
    }

    @Then("the dialog link input should be visible")
    public void verifyDialogLinkInputVisible() {
        alertsDialogsPage.getDialogLinkInput().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        Assert.assertTrue(alertsDialogsPage.getDialogLinkInput().isVisible(), "Dialog link input was not visible.");
    }

    @Then("the dialog input value should contain {string}")
    public void verifyDialogInputValue(String expectedValue) {
        String actualValue = alertsDialogsPage.getDialogLinkInputValue();
        Assert.assertTrue(actualValue.contains(expectedValue), "Dialog input value '" + actualValue + "' did not contain expected text.");
    }

    @Then("the dialog should be dismissed")
    public void verifyDialogDismissed() {
        // Reusing the modal validation as both act as dialog overlays in the DOM
        verifyModalDialogDismissed();
    }

    @Then("the alerts page should load successfully with HTTP 200 status")
    public void verifyAlertsPageLoadedSuccessfully() {
        Assert.assertNotNull(lastNavigationResponse, "No navigation response was captured.");
        Assert.assertEquals(lastNavigationResponse.status(), 200, "Page loaded with a non-200 HTTP status.");
    }

    @Then("no JS console errors should be present")
    public void verifyNoJsConsoleErrors() {
        Assert.assertFalse(consoleErrorOccurred, "JavaScript console/page errors were detected on load.");
    }

    @Then("all 6 alert trigger buttons should be visible in the DOM")
    public void verifyAllAlertTriggersVisible() {
        Assert.assertTrue(alertsDialogsPage.areAllAlertTriggersVisible(), "Not all alert trigger buttons are visible.");
    }
}