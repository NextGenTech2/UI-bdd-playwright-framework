package com.ui.framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.List;

public class RadioCheckboxPage {

    private final Page page;

    // Locators
    private final Locator allRadioButtons;
    private final Locator allCheckboxes;
    private final Locator disabledRadio;
    private final Locator disabledCheckbox;
    private final Locator radioLabels;
    private final Locator fieldset;
    private final Locator genericFocusableElement;

    public RadioCheckboxPage(Page page) {
        this.page = page;
        
        // Locate elements targeting either native inputs or custom UI buttons (like Shadcn/Radix), ignoring hidden backing inputs
        this.allRadioButtons = page.locator("button[role='radio']:not([disabled]), input[type='radio']:not([disabled]):not([aria-hidden='true'])");
        this.allCheckboxes = page.locator("button[role='checkbox']:not([disabled]), input[type='checkbox']:not([disabled]):not([aria-hidden='true'])");
        
        this.disabledRadio = page.locator("button[role='radio'][disabled], input[type='radio'][disabled]:not([aria-hidden='true'])").first();
        this.disabledCheckbox = page.locator("button[role='checkbox'][disabled], input[type='checkbox'][disabled]:not([aria-hidden='true'])").first();
        
        this.radioLabels = page.locator("label:has(input[type='radio']), input[type='radio'] ~ label");
        this.fieldset = page.locator("fieldset").first();
        
        // Element to interact with to lose focus / click away
        this.genericFocusableElement = page.locator("h1, h2, h3").first();
    }

    // --- Actions ---

    public void clickFirstRadioButton() {
        allRadioButtons.first().click();
    }

    public void clickSecondRadioButton() {
        allRadioButtons.nth(1).click();
    }
    
    public void clickRadioButtonByIndex(int index) {
        allRadioButtons.nth(index).click();
    }

    public void checkFirstCheckbox() {
        allCheckboxes.first().check();
    }
    
    public void uncheckFirstCheckbox() {
        allCheckboxes.first().uncheck();
    }

    public void checkSecondCheckbox() {
        allCheckboxes.nth(1).check();
    }
    
    public void interactWithOtherElement() {
        genericFocusableElement.click();
    }

    public void focusFirstRadioButton() {
        allRadioButtons.first().focus();
    }
    
    public void focusFirstCheckbox() {
        allCheckboxes.first().focus();
    }

    public void forceClickDisabledRadio() {
        disabledRadio.click(new Locator.ClickOptions().setForce(true));
    }

    public void forceClickDisabledCheckbox() {
        disabledCheckbox.click(new Locator.ClickOptions().setForce(true));
    }

    // --- State Checks & Retrievals ---

    public boolean isFirstRadioButtonSelected() {
        return allRadioButtons.first().isChecked();
    }

    public boolean isSecondRadioButtonSelected() {
        return allRadioButtons.nth(1).isChecked();
    }

    public boolean isFirstCheckboxChecked() {
        return allCheckboxes.first().isChecked();
    }

    public boolean isSecondCheckboxChecked() {
        return allCheckboxes.nth(1).isChecked();
    }

    public boolean isDisabledRadioSelected() {
        return disabledRadio.isChecked();
    }
    
    public boolean isDisabledRadioDisabled() {
        return disabledRadio.isDisabled();
    }

    public boolean isDisabledCheckboxChecked() {
        return disabledCheckbox.isChecked();
    }
    
    public boolean isDisabledCheckboxDisabled() {
        return disabledCheckbox.isDisabled();
    }

    public Locator getAllRadioButtons() {
        return allRadioButtons;
    }

    public Locator getAllCheckboxes() {
        return allCheckboxes;
    }

    public List<String> getRadioButtonLabels() {
        return radioLabels.allInnerTexts();
    }
    
    public int getRadioButtonsCount() {
        return allRadioButtons.count();
    }

    public int getTotalRadioButtonsCount() {
        return page.locator("button[role='radio'], input[type='radio']:not([aria-hidden='true'])").count();
    }

    // --- Accessibility & Semantic Verifications ---
    
    public boolean hasFieldsetAndLegend() {
        boolean hasNativeFieldset = fieldset.isVisible() && fieldset.locator("legend").isVisible();
        
        Locator radiogroup = page.locator("[role='radiogroup']").first();
        boolean hasAriaRadiogroup = radiogroup.isVisible() && 
            (radiogroup.getAttribute("aria-label") != null || radiogroup.getAttribute("aria-labelledby") != null);
            
        return hasNativeFieldset || hasAriaRadiogroup;
    }

    public String getFirstRadioButtonAriaChecked() {
        return allRadioButtons.first().getAttribute("aria-checked");
    }

    public boolean areAllElementsVisible() {
        boolean radiosVisible = allRadioButtons.count() > 0 && allRadioButtons.first().isVisible();
        boolean checkboxesVisible = allCheckboxes.count() > 0 && allCheckboxes.first().isVisible();
        return radiosVisible && checkboxesVisible;
    }
}