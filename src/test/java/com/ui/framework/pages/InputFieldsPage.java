package com.ui.framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class InputFieldsPage {

    private final Page page;

    // Locators
    private final Locator movieNameInput;
    private final Locator appendInput;
    private final Locator valueInput;
    private final Locator clearInput;
    private final Locator disabledInput;
    private final Locator readonlyInput;

    public InputFieldsPage(Page page) {
        this.page = page;
        // Using the exact data-testid requested
        this.movieNameInput = page.locator("[data-testid='input-movie-name']");
        // Assuming ID based on standard QA playground conventions. Change to [data-testid='input-append'] if needed.
        this.appendInput = page.locator("[data-testid='input-append-text']");
        // Assuming ID based on typical 'get value' input fields. Update if a specific data-testid is used.
        this.valueInput = page.locator("[data-testid='input-verify-text']");
        // Assuming ID based on standard QA playground conventions.
        this.clearInput = page.locator("[data-testid='input-clear-text']");
        // Using CSS attribute selectors to reliably find the disabled and readonly inputs
        this.disabledInput = page.locator("input[disabled]").first();
        this.readonlyInput = page.locator("input[readonly]").first();
    }

    public void enterMovieName(String movieName) {
        movieNameInput.fill(movieName);
    }

    public String getMovieNameInputValue() {
        return movieNameInput.inputValue();
    }

    public boolean isPlaceholderVisible() {
        return (boolean) movieNameInput.evaluate("el => el.matches(':placeholder-shown')");
    }

    public void appendText(String text) {
        // Get current text and concatenate the new text
        String currentText = appendInput.inputValue();
        appendInput.fill(currentText + text);
        // Focus the element so the subsequent Tab key press originates from this input
        appendInput.focus();
    }

    public void pressTabKey() {
        page.keyboard().press("Tab");
    }

    public boolean isAppendInputFocused() {
        // Evaluates if the append input is currently the active element in the DOM
        return (boolean) appendInput.evaluate("el => el === document.activeElement");
    }

    public String getAppendInputValue() {
        return appendInput.inputValue();
    }

    public String getValueInputText() {
        return valueInput.inputValue();
    }

    public String getValueInputAttribute(String attributeName) {
        return valueInput.getAttribute(attributeName);
    }

    public void clearInputField() {
        clearInput.clear();
    }

    public String getClearableInputValue() {
        return clearInput.inputValue();
    }

    public boolean isDisabledInputDisabled() {
        return disabledInput.isDisabled();
    }

    public boolean isDisabledInputEditable() {
        return disabledInput.isEditable();
    }

    public String getReadonlyInputAttribute(String attributeName) {
        return readonlyInput.getAttribute(attributeName);
    }

    public boolean isReadonlyInputEditable() {
        return readonlyInput.isEditable();
    }
}