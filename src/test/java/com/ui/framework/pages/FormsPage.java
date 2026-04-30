package com.ui.framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;

import java.util.List;

public class FormsPage {
    private final Page page;

    // Form Locators
    private final Locator registrationForm;
    private final Locator firstNameInput;
    private final Locator lastNameInput;
    private final Locator emailInput;
    private final Locator phoneInput;
    private final Locator dobInput;
    private final Locator genderMaleRadio;
    private final Locator genderFemaleRadio;
    private final Locator genderOtherRadio;
    private final Locator countryDropdown;
    private final Locator cityInput;
    private final Locator passwordInput;
    private final Locator confirmPasswordInput;
    private final Locator termsCheckbox;
    private final Locator submitBtn;
    private final Locator resetBtn;
    
    private final Locator interestSelenium;
    private final Locator interestPlaywright;

    // Error Locators
    private final Locator errorFirstName;
    private final Locator errorLastName;
    private final Locator errorEmail;
    private final Locator errorPhone;
    private final Locator errorDob;
    private final Locator errorGender;
    private final Locator errorCountry;
    private final Locator errorCity;
    private final Locator errorPassword;
    private final Locator errorConfirmPassword;
    private final Locator errorTerms;

    // Success State Locators
    private final Locator successMessage;
    private final Locator submittedName;

    public FormsPage(Page page) {
        this.page = page;

        this.registrationForm = page.locator("#userRegistrationForm");
        this.firstNameInput = page.locator("#firstName");
        this.lastNameInput = page.locator("#lastName");
        this.emailInput = page.locator("#email");
        this.phoneInput = page.locator("#phone");
        this.dobInput = page.locator("#dob");
        this.genderMaleRadio = page.locator("#gender-male");
        this.genderFemaleRadio = page.locator("#gender-female");
        this.genderOtherRadio = page.locator("#gender-other");
        this.countryDropdown = page.locator("#userRegistrationForm > section:nth-child(2) > div > div:nth-child(1) > select");
        this.cityInput = page.locator("#city");
        this.passwordInput = page.locator("#password");
        this.confirmPasswordInput = page.locator("#confirmPassword");
        this.termsCheckbox = page.locator("#terms");
        this.submitBtn = page.locator("#submitFormBtn");
        this.resetBtn = page.locator("#resetFormBtn");

        this.interestSelenium = page.locator("#interest-selenium");
        this.interestPlaywright = page.locator("#interest-playwright");

        this.errorFirstName = page.locator("#firstNameError");
        this.errorLastName = page.locator("#lastNameError");
        this.errorEmail = page.locator("#emailError");
        this.errorPhone = page.locator("#phoneError");
        this.errorDob = page.locator("#dobError");
        this.errorGender = page.locator("#genderError");
        this.errorCountry = page.locator("#countryError");
        this.errorCity = page.locator("#cityError");
        this.errorPassword = page.locator("#passwordError");
        this.errorConfirmPassword = page.locator("#confirmPasswordError");
        this.errorTerms = page.locator("#termsError");

        this.successMessage = page.locator("#formSuccessMsg > h3");
        this.submittedName = page.locator("#submittedName");
    }

    // Interaction Methods
    public void fillFirstName(String text) { firstNameInput.fill(text); }
    public void fillLastName(String text) { lastNameInput.fill(text); }
    public void fillEmail(String text) { emailInput.fill(text); }
    public void fillPhone(String text) { phoneInput.fill(text); }
    public void fillDob(String text) { dobInput.fill(text); }
    public void fillCity(String text) { cityInput.fill(text); }
    public void fillPassword(String text) { passwordInput.fill(text); }
    public void fillConfirmPassword(String text) { confirmPasswordInput.fill(text); }
    
    public void selectMaleGender() { genderMaleRadio.check(); }
    public void selectFemaleGender() { genderFemaleRadio.check(); }
    public void selectCountry(String country) { countryDropdown.selectOption(new SelectOption().setLabel(country)); }
    
    public void checkTerms() { termsCheckbox.check(); }
    public void uncheckTerms() { termsCheckbox.uncheck(); }
    
    public void checkSelenium() { interestSelenium.check(); }
    public void checkPlaywright() { interestPlaywright.check(); }

    public void clickSubmit() { submitBtn.click(); }
    public void clickReset() { resetBtn.click(); }

    // State Checks
    public boolean isSuccessMessageVisible() { return successMessage.isVisible(); }
    public String getSuccessMessageText() { return successMessage.innerText(); }
    public boolean isRegistrationFormVisible() { return registrationForm.isVisible(); }
    public boolean isSubmitBtnVisible() { return submitBtn.isVisible(); }
    public boolean isResetBtnVisible() { return resetBtn.isVisible(); }

    public String getSubmittedNameText() { return submittedName.innerText(); }

    public String getFirstNameValue() { return firstNameInput.inputValue(); }
    public String getEmailValue() { return emailInput.inputValue(); }
    public String getCountryValue() { 
        return (String) countryDropdown.evaluate("el => el.options[el.selectedIndex].text"); 
    }

    public boolean isFemaleSelected() { return genderFemaleRadio.isChecked(); }
    public boolean isMaleSelected() { return genderMaleRadio.isChecked(); }
    public boolean isOtherSelected() { return genderOtherRadio.isChecked(); }
    
    public boolean isSeleniumChecked() { return interestSelenium.isChecked(); }
    public boolean isPlaywrightChecked() { return interestPlaywright.isChecked(); }

    // Error verifications
    public boolean areAllRequiredErrorsVisible() {
        return errorFirstName.isVisible() &&
               errorLastName.isVisible() &&
               errorEmail.isVisible() &&
               errorPhone.isVisible() &&
               errorDob.isVisible() &&
               errorGender.isVisible() &&
               errorCountry.isVisible() &&
               errorCity.isVisible() &&
               errorPassword.isVisible() &&
               errorConfirmPassword.isVisible() &&
               errorTerms.isVisible();
    }

    public boolean noErrorsVisible() {
        Locator[] errors = {errorFirstName, errorLastName, errorEmail, errorPhone, errorDob, 
                            errorGender, errorCountry, errorCity, errorPassword, errorConfirmPassword, errorTerms};
        for (Locator error : errors) {
            if (error.isVisible() && !error.innerText().trim().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public String getEmailErrorText() { return errorEmail.innerText(); }
    public String getPhoneErrorText() { return errorPhone.innerText(); }
    public String getPasswordErrorText() { return errorPassword.innerText(); }
    public String getConfirmPasswordErrorText() { return errorConfirmPassword.innerText(); }
    public String getTermsErrorText() { return errorTerms.innerText(); }

    // Helper function for TC01, TC07, TC08, TC14
    public void fillValidFormDefaults() {
        fillFirstName("John");
        fillLastName("Doe");
        fillEmail("john@example.com");
        fillPhone("9876543210");
        fillDob("1990-01-01");
        selectMaleGender();
        selectCountry("India");
        fillCity("Mumbai");
        fillPassword("pass123");
        fillConfirmPassword("pass123");
    }

    public boolean areAllInputsEmpty() {
        return firstNameInput.inputValue().isEmpty() &&
               lastNameInput.inputValue().isEmpty() &&
               emailInput.inputValue().isEmpty() &&
               phoneInput.inputValue().isEmpty() &&
               dobInput.inputValue().isEmpty() &&
               cityInput.inputValue().isEmpty() &&
               passwordInput.inputValue().isEmpty() &&
               confirmPasswordInput.inputValue().isEmpty();
    }
}