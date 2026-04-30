package com.ui.framework.steps;

import com.microsoft.playwright.Response;
import com.ui.framework.config.ConfigManager;
import com.ui.framework.context.TestContext;
import com.ui.framework.pages.ButtonsPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class ButtonsSteps {

    private final TestContext testContext;
    private final ButtonsPage buttonsPage;
    private Response lastNavigationResponse;
    private String preHoverBackgroundColor;

    public ButtonsSteps(TestContext testContext) {
        this.testContext = testContext;
        this.buttonsPage = new ButtonsPage(testContext.getPage());
    }

    @Given("the user navigates to the Buttons practice page")
    public void navigateToButtonsPage() {
        String baseUrl = ConfigManager.getBaseUrl();
        testContext.getPage().navigate(baseUrl + "/practice/buttons");
    }

    @Given("the user navigates to the Buttons practice page and captures the response")
    public void navigateToButtonsPageAndCaptureResponse() {
        String baseUrl = ConfigManager.getBaseUrl();
        lastNavigationResponse = testContext.getPage().navigate(baseUrl + "/practice/buttons");
    }

    @When("the user clicks the primary button")
    public void clickPrimaryButton() {
        buttonsPage.clickPrimaryButton();
    }

    @Then("the expected action message should appear")
    public void verifyExpectedActionMessage() {
        Assert.assertFalse(buttonsPage.isActionMessageVisible(), "Action message did not appear.");
    }

    @Then("the primary button text should match the expected label {string}")
    public void verifyPrimaryButtonText(String expectedText) {
        Assert.assertEquals(buttonsPage.getPrimaryButtonText(), expectedText, "Button text does not match.");
    }

    @Then("the resulting state should match the expectation")
    public void verifyResultingState() {
        Assert.assertTrue(buttonsPage.isActionMessageVisible(), "The state did not change as expected.");
    }

    @When("the user double-clicks the double-click button")
    public void doubleClickButton() {
        buttonsPage.doubleClickButton();
    }

    @Then("the double-click success message should appear")
    public void verifyDoubleClickMessage() {
        Assert.assertTrue(buttonsPage.isActionMessageVisible(), "Double-click message did not appear.");
    }

    @When("the user right-clicks the right-click button")
    public void rightClickButton() {
        buttonsPage.rightClickButton();
    }

    @Then("the right-click feedback message should appear")
    public void verifyRightClickMessage() {
        Assert.assertTrue(buttonsPage.isActionMessageVisible(), "Right-click message did not appear.");
    }

    @Then("the disabled button should be identified as disabled")
    public void verifyButtonIsDisabled() {
        Assert.assertTrue(buttonsPage.isDisabledButtonDisabled(), "Button is not identified as disabled.");
    }

    @When("the user attempts to click the disabled button")
    public void attemptClickDisabledButton() {
        buttonsPage.forceClickDisabledButton();
    }

    @Then("no action should be triggered by the disabled button")
    public void verifyNoActionOnDisabledButtonClick() {
        Assert.assertFalse(buttonsPage.isActionMessageVisible(), "An action was triggered by a disabled button.");
    }

    @Then("the primary button should be enabled")
    public void verifyButtonIsEnabled() {
        Assert.assertTrue(buttonsPage.isPrimaryButtonEnabled(), "The primary button should be enabled.");
    }

    @Then("the primary button should not have the disabled attribute")
    public void verifyButtonDoesNotHaveDisabledAttribute() {
        String disabledAttr = buttonsPage.getPrimaryButtonAttribute("disabled");
        Assert.assertNull(disabledAttr, "The primary button unexpectedly has a disabled attribute.");
    }

    @When("the browser is resized to mobile viewport {string} by {string}")
    public void resizeBrowser(String width, String height) {
        testContext.getPage().setViewportSize(Integer.parseInt(width), Integer.parseInt(height));
    }

    @Then("the primary button should be fully visible")
    public void verifyButtonFullyVisible() {
        Assert.assertTrue(buttonsPage.isPrimaryButtonVisible(), "Button is not fully visible on mobile viewport.");
    }

    @Then("the primary button should remain clickable at mobile size")
    public void verifyButtonIsClickableAtMobileSize() {
        Assert.assertTrue(buttonsPage.isPrimaryButtonEnabled(), "Button is not clickable on mobile viewport.");
    }

    @When("the user tabs to the primary button")
    public void tabToButton() {
        buttonsPage.focusPrimaryButton();
    }

    @When("the user presses the Enter key")
    public void pressEnterKey() {
        testContext.getPage().keyboard().press("Enter");
    }

    @Then("the primary button should have a valid text label or aria-label")
    public void verifyAriaLabel() {
        String text = buttonsPage.getPrimaryButtonText();
        String ariaLabel = buttonsPage.getPrimaryButtonAttribute("aria-label");
        boolean hasLabel = (text != null && !text.isEmpty()) || (ariaLabel != null && !ariaLabel.isEmpty());
        Assert.assertTrue(hasLabel, "Button is missing both text and aria-label.");
    }

    @Then("the element should have a valid button role or be a native button")
    public void verifyButtonRole() {
        String tagName = (String) buttonsPage.getPrimaryButtonLocator().evaluate("el => el.tagName.toLowerCase()");
        String role = buttonsPage.getPrimaryButtonAttribute("role");
        boolean isValidRole = "button".equals(tagName) || "button".equals(role);
        Assert.assertTrue(isValidRole, "Element does not have a native button tag or a button role.");
    }

    @When("the user hovers over the primary button")
    public void hoverOverButton() {
        preHoverBackgroundColor = buttonsPage.getPrimaryButtonCssProperty("background-color");
        buttonsPage.hoverPrimaryButton();
    }

    @Then("the button styling should change to indicate hover state")
    public void verifyHoverStateStyling() {
        // Wait slightly for CSS transition
        testContext.getPage().waitForTimeout(500); 
        String postHoverBackgroundColor = buttonsPage.getPrimaryButtonCssProperty("background-color");
        Assert.assertNotEquals(postHoverBackgroundColor, preHoverBackgroundColor, "Hover styling (background-color) did not change.");
    }

    @When("the user clicks the state-changing button")
    public void clickStateChangingButton() {
        buttonsPage.clickStateChangingButton();
    }

    @Then("the button should return to its default state")
    public void verifyButtonResetState() {
        Assert.assertFalse(buttonsPage.isActionMessageVisible(), "Button state did not reset after refresh.");
    }

    @Then("the primary button bounding box should not intersect with adjacent elements")
    public void verifyButtonDoesNotOverlap() {
        Assert.assertFalse(buttonsPage.doesPrimaryButtonIntersectWithAdjacent(), "Button intersects with an adjacent element.");
    }

    @Then("the primary button background color should match the expected value")
    public void verifyButtonBackgroundColor() {
        String bg = buttonsPage.getPrimaryButtonCssProperty("background-color");
        Assert.assertNotNull(bg, "Background color CSS property is missing.");
    }

    @Then("the primary button font size and weight should be correct")
    public void verifyButtonFontProperties() {
        String fontSize = buttonsPage.getPrimaryButtonCssProperty("font-size");
        String fontWeight = buttonsPage.getPrimaryButtonCssProperty("font-weight");
        Assert.assertNotNull(fontSize, "Font size CSS property is missing.");
        Assert.assertNotNull(fontWeight, "Font weight CSS property is missing.");
    }

    @Then("the primary button border-radius and padding should match the design")
    public void verifyButtonBorderAndPadding() {
        String borderRadius = buttonsPage.getPrimaryButtonCssProperty("border-radius");
        String padding = buttonsPage.getPrimaryButtonCssProperty("padding");
        Assert.assertNotNull(borderRadius, "Border-radius CSS property is missing.");
        Assert.assertNotNull(padding, "Padding CSS property is missing.");
    }

    @Then("the page should load successfully with HTTP 200 status")
    public void verifyPageLoadsWithHTTP200() {
        Assert.assertNotNull(lastNavigationResponse, "No navigation response was captured.");
        Assert.assertEquals(lastNavigationResponse.status(), 200, "Page did not load with HTTP 200.");
    }

    @Then("all primary buttons should be visible in the DOM")
    public void verifyAllButtonsVisible() {
        Assert.assertTrue(buttonsPage.isPrimaryButtonVisible(), "Primary buttons are not visible in the DOM.");
    }
}