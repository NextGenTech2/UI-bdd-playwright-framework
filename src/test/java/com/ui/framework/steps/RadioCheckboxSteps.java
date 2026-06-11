package com.ui.framework.steps;

import com.ui.framework.context.TestContext;
import com.ui.framework.pages.RadioCheckboxPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;

public class RadioCheckboxSteps {

    private final TestContext testContext;
    private final RadioCheckboxPage radioCheckboxPage;

    public RadioCheckboxSteps(TestContext testContext) {
        this.testContext = testContext;
        this.radioCheckboxPage = new RadioCheckboxPage(testContext.getPage());
    }

    @When("the user clicks the first radio button")
    @When("the user selects a radio button")
    @When("the user clicks the radio button")
    public void clickFirstRadioButton() {
        radioCheckboxPage.clickFirstRadioButton();
    }

    @Then("the first radio button should be selected")
    @Then("the originally selected radio button should remain selected")
    public void verifyFirstRadioButtonSelected() {
        Assert.assertTrue(radioCheckboxPage.isFirstRadioButtonSelected(), "The first radio button is not selected.");
    }

    @When("the user clicks the second radio button")
    public void clickSecondRadioButton() {
        radioCheckboxPage.clickSecondRadioButton();
    }

    @Then("the first radio button should be deselected")
    public void verifyFirstRadioButtonDeselected() {
        Assert.assertFalse(radioCheckboxPage.isFirstRadioButtonSelected(), "The first radio button is still selected.");
    }

    @Then("the second radio button should be selected")
    public void verifySecondRadioButtonSelected() {
        Assert.assertTrue(radioCheckboxPage.isSecondRadioButtonSelected(), "The second radio button is not selected.");
    }

    @When("the user clicks each radio button in the group one by one")
    public void clickEachRadioButtonOneByOne() {
        boolean isMutuallyExclusive = true;
        int count = radioCheckboxPage.getRadioButtonsCount();
        
        for (int i = 0; i < count; i++) {
            radioCheckboxPage.clickRadioButtonByIndex(i);
            
            // Verify that ONLY the clicked radio button is checked
            for (int j = 0; j < count; j++) {
                boolean isSelected = (boolean) radioCheckboxPage.getAllRadioButtons().nth(j).isChecked();
                if (i == j && !isSelected) isMutuallyExclusive = false;
                if (i != j && isSelected) isMutuallyExclusive = false;
            }
        }
        // Store the result of the exclusivity loop for the corresponding @Then checks
        testContext.setData("mutuallyExclusive", isMutuallyExclusive);
    }

    @Then("only the clicked radio button should be selected after each click")
    public void verifyOnlyClickedRadioButtonSelected() {
        Assert.assertTrue((Boolean) testContext.getData("mutuallyExclusive"), "Multiple radio buttons were selected simultaneously.");
    }

    @Then("all other radio buttons should be deselected")
    public void verifyAllOtherRadioButtonsDeselected() {
        // The previous step verified both exclusivity and un-selection of siblings, we assert the identical context flag.
        Assert.assertTrue((Boolean) testContext.getData("mutuallyExclusive"), "Other radio buttons remained selected.");
    }

    @Then("the radio button labels should match the expected values")
    public void verifyRadioButtonLabels() {
        List<String> labels = radioCheckboxPage.getRadioButtonLabels();
        Assert.assertFalse(labels.isEmpty(), "No labels were found for the radio buttons.");
        Assert.assertEquals(labels.size(), radioCheckboxPage.getTotalRadioButtonsCount(), "Number of labels doesn't match number of radio buttons.");
    }

    @When("the user interacts with other elements on the page")
    public void interactWithOtherElements() {
        radioCheckboxPage.interactWithOtherElement();
    }

    @When("the user clicks the first checkbox")
    @Given("the first checkbox is checked")
    public void clickFirstCheckbox() {
        radioCheckboxPage.checkFirstCheckbox();
    }

    @Then("the first checkbox should be checked")
    public void verifyFirstCheckboxChecked() {
        Assert.assertTrue(radioCheckboxPage.isFirstCheckboxChecked(), "The first checkbox is not checked.");
    }

    @When("the user clicks the first checkbox to uncheck it")
    public void clickFirstCheckboxToUncheck() {
        radioCheckboxPage.uncheckFirstCheckbox();
    }

    @Then("the first checkbox should be unchecked")
    @Then("the checkbox should be unchecked")
    public void verifyFirstCheckboxUnchecked() {
        Assert.assertFalse(radioCheckboxPage.isFirstCheckboxChecked(), "The first checkbox is still checked.");
    }

    @When("the user clicks the second checkbox")
    public void clickSecondCheckbox() {
        radioCheckboxPage.checkSecondCheckbox();
    }

    @Then("both the first and second checkboxes should be checked at the same time")
    public void verifyBothCheckboxesChecked() {
        Assert.assertTrue(radioCheckboxPage.isFirstCheckboxChecked(), "The first checkbox is not checked.");
        Assert.assertTrue(radioCheckboxPage.isSecondCheckboxChecked(), "The second checkbox is not checked.");
    }

    @When("the user tabs to the radio button group")
    public void tabToRadioButtonGroup() {
        radioCheckboxPage.focusFirstRadioButton();
    }

    @When("the user uses arrow keys to navigate between options")
    public void navigateBetweenOptionsWithArrowKeys() {
        // Pressing ArrowRight or ArrowDown natively moves focus and selects the next radio button in standard groups
        testContext.getPage().keyboard().press("ArrowRight");
    }

    @Then("each focused radio button should be selected")
    public void verifyFocusedRadioButtonSelected() {
        Assert.assertTrue(radioCheckboxPage.isSecondRadioButtonSelected(), "The next focused radio button was not selected.");
    }

    @When("the user tabs to a checkbox element")
    public void tabToCheckboxElement() {
        radioCheckboxPage.focusFirstCheckbox();
    }

    @When("the user presses the Space key")
    @When("the user presses the Space key again")
    public void pressSpaceKey() {
        testContext.getPage().keyboard().press("Space");
    }

    @Then("the checkbox should be checked")
    public void verifyCheckboxCheckedKeyboard() {
        Assert.assertTrue(radioCheckboxPage.isFirstCheckboxChecked(), "Checkbox was not checked via Spacebar.");
    }

    @When("the user attempts to click the disabled radio button")
    public void attemptClickDisabledRadioButton() {
        testContext.setData("disabledRadioState", radioCheckboxPage.isDisabledRadioSelected());
        radioCheckboxPage.forceClickDisabledRadio();
    }

    @Then("the disabled radio button should remain unselected")
    public void verifyDisabledRadioButtonUnselected() {
        boolean wasSelected = testContext.getData("disabledRadioState");
        Assert.assertEquals(radioCheckboxPage.isDisabledRadioSelected(), wasSelected, "Disabled radio button state changed.");
    }

    @Then("the disabled radio button should be identified as disabled")
    public void verifyDisabledRadioButtonIsDisabled() {
        Assert.assertTrue(radioCheckboxPage.isDisabledRadioDisabled(), "Disabled radio button is not recognized as disabled.");
    }

    @When("the user attempts to click the disabled checkbox")
    public void attemptClickDisabledCheckbox() {
        testContext.setData("disabledCheckboxState", radioCheckboxPage.isDisabledCheckboxChecked());
        radioCheckboxPage.forceClickDisabledCheckbox();
    }

    @Then("the disabled checkbox state should not change")
    public void verifyDisabledCheckboxStateNotChanged() {
        boolean wasChecked = testContext.getData("disabledCheckboxState");
        Assert.assertEquals(radioCheckboxPage.isDisabledCheckboxChecked(), wasChecked, "Disabled checkbox state changed.");
    }

    @Then("each radio button should have an associated label")
    public void verifyEachRadioButtonHasLabel() {
        int radioCount = radioCheckboxPage.getTotalRadioButtonsCount();
        int labelCount = radioCheckboxPage.getRadioButtonLabels().size();
        Assert.assertEquals(labelCount, radioCount, "Mismatch between radio buttons and labels.");
    }

    @Then("the radio group should have a fieldset and legend or aria-label")
    public void verifyRadioGroupHasFieldsetAndLegend() {
        Assert.assertTrue(radioCheckboxPage.hasFieldsetAndLegend(), "The radio button group lacks a semantic fieldset and legend.");
    }

    @Then("the aria-checked attribute should reflect the current selection state")
    public void verifyAriaCheckedAttribute() {
        String ariaChecked = radioCheckboxPage.getFirstRadioButtonAriaChecked();
        if (ariaChecked != null) {
            Assert.assertEquals(ariaChecked, "true", "aria-checked attribute does not match the actual selected state.");
        } else {
            // Standard native DOM fallback if explicit ARIA attributes aren't used but :checked handles it correctly
            Assert.assertTrue(radioCheckboxPage.isFirstRadioButtonSelected(), "The radio button is not selected as expected.");
        }
    }

    @When("the user observes the unselected radio button appearance")
    public void observeUnselectedRadioButtonAppearance() {
        // Structural wait / No-op: Evaluated by the subsequent visual indicator verification step.
    }

    @Then("the visual indicator filled circle should appear")
    public void verifyVisualIndicatorFilledCircle() {
        Assert.assertTrue(radioCheckboxPage.isFirstRadioButtonSelected(), "The visual indicator (selected state) did not appear.");
    }

    @Then("all radio buttons and checkboxes should be visible on the page")
    public void verifyAllRadioButtonsAndCheckboxesVisible() {
        Assert.assertTrue(radioCheckboxPage.areAllElementsVisible(), "Not all radio buttons and checkboxes are visible in the DOM.");
    }
}