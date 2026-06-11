package com.ui.framework.steps;

import com.ui.framework.context.TestContext;
import com.ui.framework.pages.DatePickerPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class DatePickerSteps {

    private final TestContext testContext;
    private final DatePickerPage datePickerPage;
    
    // An arbitrarily old date likely to fall outside standard min bounds
    private static final String OUT_OF_RANGE_DATE = "1800-01-01";

    public DatePickerSteps(TestContext testContext) {
        this.testContext = testContext;
        this.datePickerPage = new DatePickerPage(testContext.getPage());
    }

    @When("the user fills the today's date input with {string}")
    public void fillTodayDate(String date) {
        datePickerPage.fillTodayDate(date);
    }

    @Then("the today's date input value should be {string}")
    public void verifyTodayDate(String expectedDate) {
        Assert.assertEquals(datePickerPage.getTodayDateValue(), expectedDate, "Today's date value does not match.");
    }

    @When("the user fills the birthday input with {string}")
    public void fillBirthday(String date) {
        datePickerPage.fillBirthday(date);
    }

    @Then("the birthday input value should be {string}")
    public void verifyBirthday(String expectedDate) {
        Assert.assertEquals(datePickerPage.getBirthdayValue(), expectedDate, "Birthday date value does not match.");
    }

    @When("the user fills the start date input with {string}")
    public void fillStartDate(String date) {
        datePickerPage.fillStartDate(date);
    }

    @When("the user fills the end date input with {string}")
    public void fillEndDate(String date) {
        datePickerPage.fillEndDate(date);
    }

    @Then("the start date input value should be {string}")
    public void verifyStartDate(String expectedDate) {
        Assert.assertEquals(datePickerPage.getStartDateValue(), expectedDate, "Start date value does not match.");
    }

    @Then("the end date input value should be {string}")
    public void verifyEndDate(String expectedDate) {
        Assert.assertEquals(datePickerPage.getEndDateValue(), expectedDate, "End date value does not match.");
    }

    @Then("the restricted date input should have a minimum date constraint")
    public void verifyRestrictedDateMinConstraint() {
        String minAttr = datePickerPage.getRestrictedDateMinAttribute();
        Assert.assertNotNull(minAttr, "Min attribute is missing on the restricted date input.");
        Assert.assertFalse(minAttr.isEmpty(), "Min attribute is empty on the restricted date input.");
    }

    @When("the user attempts to set the restricted date input to an out-of-range date")
    public void attemptOutOfRangeRestrictedDate() {
        datePickerPage.fillRestrictedDate(OUT_OF_RANGE_DATE);
    }

    @Then("the restricted date input should reject the out-of-range value")
    public void verifyRestrictedDateRejection() {
        // Native HTML5 date inputs allow out-of-range values to be present in the DOM, 
        // but they mark the field's validity state as invalid.
        Assert.assertTrue(datePickerPage.isRestrictedDateInvalid(), "The out-of-range date was erroneously accepted as a valid date!");
    }

    @When("the user fills the today's date input with a valid date")
    public void fillTodayDateWithValidDate() {
        datePickerPage.fillTodayDate("2024-03-28");
    }

    @When("the user clears the today's date input")
    public void clearTodayDate() {
        datePickerPage.clearTodayDate();
    }

    @Then("the today's date input value should be empty")
    public void verifyTodayDateEmpty() {
        Assert.assertTrue(datePickerPage.getTodayDateValue().isEmpty(), "Today's date input is not empty.");
    }
}