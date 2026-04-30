package com.ui.framework.steps;

import com.microsoft.playwright.Response;
import com.ui.framework.config.ConfigManager;
import com.ui.framework.context.TestContext;
import com.ui.framework.pages.FormsPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class FormsSteps {

    private final TestContext testContext;
    private final FormsPage formsPage;
    private Response lastNavigationResponse;

    public FormsSteps(TestContext testContext) {
        this.testContext = testContext;
        this.formsPage = new FormsPage(testContext.getPage());
    }

    @Given("the user navigates to the Forms practice page")
    public void navigateToFormsPage() {
        String baseUrl = ConfigManager.getBaseUrl();
        testContext.getPage().navigate(baseUrl + "/practice/forms");
    }

    @Given("the user navigates to the Forms practice page and captures the response")
    public void navigateToFormsPageAndCaptureResponse() {
        String baseUrl = ConfigManager.getBaseUrl();
        lastNavigationResponse = testContext.getPage().navigate(baseUrl + "/practice/forms");
    }

    @When("the user fills all required fields with valid data")
    public void fillAllRequiredFields() {
        formsPage.fillValidFormDefaults();
    }

    @When("the user checks the terms and conditions checkbox")
    public void checkTerms() {
        formsPage.checkTerms();
    }

    @When("the user leaves the terms checkbox unchecked")
    public void uncheckTerms() {
        formsPage.uncheckTerms();
    }

    @When("the user clicks the submit button")
    public void clickSubmit() {
        formsPage.clickSubmit();
    }

    @Then("the form success message should be visible")
    public void verifySuccessMessage() {
        Assert.assertTrue(formsPage.isSuccessMessageVisible(), "Success message was not visible after submission.");
        Assert.assertEquals(formsPage.getSuccessMessageText(),  "Form Submitted Successfully!");
    }

    @When("the user leaves all fields empty")
    public void leaveFieldsEmpty() {
        // By default, navigating leaves fields empty, but we ensure no prepopulation occurs.
        Assert.assertTrue(formsPage.areAllInputsEmpty(), "Fields were not empty.");
    }

    @Then("the required error messages should be visible for all fields")
    public void verifyAllErrorMessages() {
        Assert.assertTrue(formsPage.areAllRequiredErrorsVisible(), "Not all required field error messages are visible.");
    }

    @When("the user fills the email field with {string}")
    public void fillEmailField(String email) {
        formsPage.fillEmail(email);
    }

    @Then("the email error should show {string}")
    public void verifyEmailError(String expectedError) {
        Assert.assertTrue(formsPage.getEmailErrorText().contains(expectedError), "Email error message did not match expected text.");
    }

    @When("the user fills the phone field with {string}")
    public void fillPhoneField(String phone) {
        formsPage.fillPhone(phone);
    }

    @Then("the phone error should show {string}")
    public void verifyPhoneError(String expectedError) {
        Assert.assertTrue(formsPage.getPhoneErrorText().contains(expectedError), "Phone error message did not match expected text.");
    }

    @When("the user fills the password field with {string}")
    public void fillPasswordField(String password) {
        formsPage.fillPassword(password);
    }

    @Then("the password error should show {string}")
    public void verifyPasswordError(String expectedError) {
        Assert.assertTrue(formsPage.getPasswordErrorText().contains(expectedError), "Password error message did not match expected text.");
    }

    @When("the user fills the confirm password field with {string}")
    public void fillConfirmPasswordField(String confirmPwd) {
        formsPage.fillConfirmPassword(confirmPwd);
    }

    @Then("the confirm password error should show {string}")
    public void verifyConfirmPasswordError(String expectedError) {
        Assert.assertTrue(formsPage.getConfirmPasswordErrorText().contains(expectedError), "Confirm password error message did not match.");
    }

    @Then("the terms error should show {string}")
    public void verifyTermsError(String expectedError) {
        Assert.assertTrue(formsPage.getTermsErrorText().contains(expectedError), "Terms error message did not match expected text.");
    }

    @When("the user fills the first name with {string} and last name with {string}")
    public void fillNameFields(String first, String last) {
        formsPage.fillFirstName(first);
        formsPage.fillLastName(last);
    }

    @When("the user fills the first name with {string}")
    public void fillFirstName(String first) {
        formsPage.fillFirstName(first);
    }

    @When("the user fills all other fields with valid data")
    public void fillOtherFieldsValid() {
        formsPage.fillEmail("test@example.com");
        formsPage.fillPhone("9876543210");
        formsPage.fillDob("1990-01-01");
        formsPage.selectMaleGender();
        formsPage.selectCountry("India");
        formsPage.fillCity("Mumbai");
        formsPage.fillPassword("pass123");
        formsPage.fillConfirmPassword("pass123");
    }

    @Then("the submitted name text should contain {string}")
    public void verifySubmittedName(String expectedName) {
        Assert.assertTrue(formsPage.getSubmittedNameText().contains(expectedName), "Submitted name did not display as expected.");
    }

    @When("the user clicks the reset form button")
    public void clickReset() {
        formsPage.clickReset();
    }

    @Then("the first name field should be empty")
    public void verifyFirstNameEmpty() {
        Assert.assertTrue(formsPage.getFirstNameValue().isEmpty(), "First name was not empty.");
    }

    @Then("the email field should be empty")
    public void verifyEmailEmpty() {
        Assert.assertTrue(formsPage.getEmailValue().isEmpty(), "Email field was not empty.");
    }

    @Then("no error messages should be visible")
    public void verifyNoErrors() {
        Assert.assertTrue(formsPage.noErrorsVisible(), "Error messages were unexpectedly visible.");
    }

    @When("the user clicks the female gender radio button")
    public void clickFemaleRadio() {
        formsPage.selectFemaleGender();
    }

    @Then("the female gender radio button should be selected")
    public void verifyFemaleSelected() {
        Assert.assertTrue(formsPage.isFemaleSelected(), "Female radio button was not selected.");
    }

    @Then("the male and other gender radio buttons should not be selected")
    public void verifyMaleOtherNotSelected() {
        Assert.assertFalse(formsPage.isMaleSelected(), "Male radio button was unexpectedly selected.");
        Assert.assertFalse(formsPage.isOtherSelected(), "Other radio button was unexpectedly selected.");
    }

    @When("the user selects {string} from the country dropdown")
    public void selectCountry(String country) {
        formsPage.selectCountry(country);
    }

    @Then("the country dropdown displayed value should be {string}")
    public void verifyCountrySelected(String expectedCountry) {
        Assert.assertEquals(formsPage.getCountryValue().trim(), expectedCountry, "Country dropdown did not reflect selection.");
    }

    @When("the user checks the Selenium interest checkbox")
    public void checkSelenium() {
        formsPage.checkSelenium();
    }

    @When("the user checks the Playwright interest checkbox")
    public void checkPlaywright() {
        formsPage.checkPlaywright();
    }

    @Then("the Selenium interest checkbox should be checked")
    public void verifySeleniumChecked() {
        Assert.assertTrue(formsPage.isSeleniumChecked(), "Selenium checkbox was not checked.");
    }

    @Then("the Playwright interest checkbox should be checked")
    public void verifyPlaywrightChecked() {
        Assert.assertTrue(formsPage.isPlaywrightChecked(), "Playwright checkbox was not checked.");
    }

    @Then("the first name field should retain {string}")
    public void verifyFirstNameRetained(String expected) {
        Assert.assertEquals(formsPage.getFirstNameValue(), expected, "First name did not retain its value.");
    }

    @Then("the email field should retain {string}")
    public void verifyEmailRetained(String expected) {
        Assert.assertEquals(formsPage.getEmailValue(), expected, "Email did not retain its value.");
    }

    @Then("the registration form should be visible")
    public void verifyRegistrationFormVisible() {
        Assert.assertTrue(formsPage.isRegistrationFormVisible(), "Registration form is not visible.");
    }

    @Then("all form fields should be empty")
    public void verifyAllFieldsEmpty() {
        Assert.assertTrue(formsPage.areAllInputsEmpty(), "Not all fields reset to empty state.");
    }

    @Then("the forms page should load successfully with HTTP 200 status")
    public void verifyFormsPageHttp() {
        Assert.assertNotNull(lastNavigationResponse, "No navigation response was captured.");
        Assert.assertEquals(lastNavigationResponse.status(), 200, "Page did not load with HTTP 200.");
    }

    @Then("the user registration form should be visible in the DOM")
    public void verifyFormInDOM() {
        Assert.assertTrue(formsPage.isRegistrationFormVisible(), "Form is not visible in DOM.");
    }

    @Then("the submit and reset buttons should be visible")
    public void verifyButtonsVisible() {
        Assert.assertTrue(formsPage.isSubmitBtnVisible(), "Submit button is not visible.");
        Assert.assertTrue(formsPage.isResetBtnVisible(), "Reset button is not visible.");
    }
}