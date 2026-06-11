package com.ui.framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class DatePickerPage {

    private final Page page;

    // Locators
    private final Locator todayDateInput;
    private final Locator birthdayInput;
    private final Locator startDateInput;
    private final Locator endDateInput;
    private final Locator restrictedDateInput;

    public DatePickerPage(Page page) {
        this.page = page;
        
        // Using CSS selectors with fallbacks for both ID and data-testid where applicable
        this.todayDateInput = page.locator("#input-today-date, [data-testid='input-today-date']").first();
        this.birthdayInput = page.locator("#input-birthday, [data-testid='input-birthday']").first();
        this.startDateInput = page.locator("[data-testid='input-date-start']").first();
        this.endDateInput = page.locator("[data-testid='input-date-end']").first();
        this.restrictedDateInput = page.locator("[data-testid='input-date-restricted']").first();
    }

    // --- Actions ---

    public void fillTodayDate(String date) {
        todayDateInput.fill(date);
    }

    public void clearTodayDate() {
        // Playwright's fill("") effectively clears the input field
        todayDateInput.fill("");
    }

    public void fillBirthday(String date) {
        birthdayInput.fill(date);
    }

    public void fillStartDate(String date) {
        startDateInput.fill(date);
    }

    public void fillEndDate(String date) {
        endDateInput.fill(date);
    }

    public void fillRestrictedDate(String date) {
        restrictedDateInput.fill(date);
    }

    // --- State Checks & Retrievals ---

    public String getTodayDateValue() {
        return todayDateInput.inputValue();
    }

    public String getBirthdayValue() {
        return birthdayInput.inputValue();
    }

    public String getStartDateValue() {
        return startDateInput.inputValue();
    }

    public String getEndDateValue() {
        return endDateInput.inputValue();
    }

    public String getRestrictedDateValue() {
        return restrictedDateInput.inputValue();
    }

    public String getRestrictedDateMinAttribute() {
        return restrictedDateInput.getAttribute("min");
    }

    public boolean isRestrictedDateInvalid() {
        return (Boolean) restrictedDateInput.evaluate("el => !el.validity.valid");
    }
}