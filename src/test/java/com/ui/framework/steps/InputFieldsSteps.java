package com.ui.framework.steps;

import com.ui.framework.config.ConfigManager;
import com.ui.framework.context.TestContext;
import com.ui.framework.pages.InputFieldsPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class InputFieldsSteps {

    private final TestContext testContext;
    private final InputFieldsPage inputFieldsPage;
    private String lastAppendedText = "";

    public InputFieldsSteps(TestContext testContext) {
        this.testContext = testContext;
        this.inputFieldsPage = new InputFieldsPage(testContext.getPage());
    }

    @Given("the user navigates to the Input Fields practice page")
    public void navigateToInputFieldsPage() {
        // Retrieves the baseUrl (e.g. https://www.qaplayground.com) from qa.properties
        String baseUrl = ConfigManager.getBaseUrl();
        testContext.getPage().navigate(baseUrl + "/practice/input-fields");
    }

    @When("the user enters {string} into the movie input field")
    public void theUserEntersIntoTheMovieInputField(String movieName) {
        inputFieldsPage.enterMovieName(movieName);
    }

    @Then("the movie input field should display {string}")
    public void theMovieInputFieldShouldDisplay(String expectedMovieName) {
        String actualMovieName = inputFieldsPage.getMovieNameInputValue();
        Assert.assertEquals(actualMovieName, expectedMovieName, "The movie input value did not match the expected value.");
    }

    @When("the user types into the movie input field")
    public void theUserTypesIntoTheMovieInputField() {
        inputFieldsPage.enterMovieName("The Matrix");
    }

    @Then("the placeholder text should no longer be visible")
    public void thePlaceholderTextShouldNoLongerBeVisible() {
        boolean isVisible = inputFieldsPage.isPlaceholderVisible();
        Assert.assertFalse(isVisible, "Placeholder text should not be visible after typing.");
    }

    @When("the user appends {string} to the append input field")
    public void theUserAppendsToTheAppendInputField(String textToAppend) {
        this.lastAppendedText = textToAppend;
        inputFieldsPage.appendText(textToAppend);
    }

    @When("the user presses the Tab key")
    public void theUserPressesTheTabKey() {
        inputFieldsPage.pressTabKey();
    }

    @Then("the focus should successfully shift to the next element")
    public void theFocusShouldSuccessfullyShiftToTheNextElement() {
        boolean isFocused = inputFieldsPage.isAppendInputFocused();
        Assert.assertFalse(isFocused, "Focus did not shift. The append input field is still focused.");
    }

    @Then("the append input field should retain the appended text value")
    public void theAppendInputFieldShouldRetainTheAppendedTextValue() {
        String actualText = inputFieldsPage.getAppendInputValue();
        Assert.assertTrue(actualText.endsWith(lastAppendedText), "The append input field did not retain the appended text. Actual value: " + actualText);
    }

    @Then("the text inside the value input field should match {string}")
    public void theTextInsideTheValueInputFieldShouldMatch(String expectedValue) {
        String actualValue = inputFieldsPage.getValueInputText();
        Assert.assertEquals(actualValue, expectedValue, "The text inside the value input field did not match the expected value.");
    }

    @Then("the {string} attribute of the value input field should return {string}")
    public void theAttributeOfTheValueInputFieldShouldReturn(String attributeName, String expectedValue) {
        String actualAttributeValue = inputFieldsPage.getValueInputAttribute(attributeName);
        Assert.assertEquals(actualAttributeValue, expectedValue, "The " + attributeName + " attribute did not return the expected text.");
    }

    @When("the user clears the clearable input field")
    public void theUserClearsTheClearableInputField() {
        inputFieldsPage.clearInputField();
    }

    @Then("the clearable input field should have no text")
    public void theClearableInputFieldShouldHaveNoText() {
        String actualValue = inputFieldsPage.getClearableInputValue();
        Assert.assertEquals(actualValue, "", "The clearable input field was not empty after clearing.");
    }

    @When("the user triggers the clear action on the clearable input field")
    public void theUserTriggersTheClearActionOnTheClearableInputField() {
        inputFieldsPage.clearInputField();
    }

    @Then("the clearable input field should be completely empty")
    public void theClearableInputFieldShouldBeCompletelyEmpty() {
        String actualValue = inputFieldsPage.getClearableInputValue();
        Assert.assertTrue(actualValue.isEmpty(), "The clearable input field was expected to be completely empty.");
    }

    @Then("the disabled input field should be identified as disabled")
    public void theDisabledInputFieldShouldBeIdentifiedAsDisabled() {
        Assert.assertTrue(inputFieldsPage.isDisabledInputDisabled(), "The disabled input field is not identified as disabled by Playwright.");
    }

    @Then("the user should not be able to edit the disabled input field")
    public void theUserShouldNotBeAbleToEditTheDisabledInputField() {
        Assert.assertFalse(inputFieldsPage.isDisabledInputEditable(), "The disabled input field is editable, but it should not be.");
    }

    @Then("the {string} attribute of the readonly input field should evaluate to true")
    public void theAttributeOfTheReadonlyInputFieldShouldEvaluateToTrue(String attributeName) {
        String attrValue = inputFieldsPage.getReadonlyInputAttribute(attributeName);
        // HTML boolean attributes like 'readonly' return null if they are not present on the element
        boolean isAttributePresent = attrValue != null;
        Assert.assertTrue(isAttributePresent, "The " + attributeName + " attribute was not present on the readonly input field.");
    }

    @Then("the readonly input field should not accept user typing")
    public void theReadonlyInputFieldShouldNotAcceptUserTyping() {
        Assert.assertFalse(inputFieldsPage.isReadonlyInputEditable(), "The readonly input field is editable, but it should be restricted from user typing.");
    }
}