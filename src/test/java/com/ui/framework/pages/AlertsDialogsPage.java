package com.ui.framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class AlertsDialogsPage extends BasePage {

    // Alert Trigger Buttons
    private final Locator simpleAlertBtn;
    private final Locator confirmAlertBtn;
    private final Locator promptAlertBtn;
    private final Locator toastAlertBtn;
    private final Locator sweetAlertBtn;
    private final Locator shareDialogBtn;

    // Result displays (Assuming generic IDs like #confirm-ans / #prompt-ans, adjust if the actual DOM differs)
    private final Locator confirmResult;
    private final Locator promptResult;
    
    // Toast & Dialog Locators
    private final Locator toastNotification;
    private final Locator modalDialog;
    private final Locator modalCancelBtn;
    private final Locator dialogLinkInput;
    private final Locator dialogCloseBtn;

    public AlertsDialogsPage(Page page) {
        super(page);
        
        // Buttons mapped by data-testid as specified
        this.simpleAlertBtn = page.locator("[data-testid='btn-simple-alert']");
        this.confirmAlertBtn = page.locator("[data-testid='btn-confirm-alert']");
        this.promptAlertBtn = page.locator("[data-testid='btn-prompt-alert']");
        this.toastAlertBtn = page.locator("[data-testid='btn-toast-alert']");
        this.sweetAlertBtn = page.locator("[data-testid='btn-modal-alert']");
        this.shareDialogBtn = page.locator("[data-testid='btn-dialog-share']");

        // Result Text Locators
        this.confirmResult = page.locator("[data-testid='result-confirm']");
        
        this.promptResult = page.locator("[data-testid='result-prompt'] > span"); 
        
        // Popups, Toasts, and Advanced Dialog Elements
        this.toastNotification = page.locator("[data-sonner-toast]");
        this.modalDialog = page.locator(".swal2-popup, [role='dialog']").first();
        this.modalCancelBtn = page.locator("button:has-text('You Are!')");
        
        // Assuming inputs and close buttons reside within the active dialog
        this.dialogLinkInput = page.locator("[role='dialog'] input").first();
        this.dialogCloseBtn = page.locator("[role='dialog'] button:has-text('Close'), button.btn-close").first();
    }

    // --- Actions ---

    public void clickSimpleAlert() {
        simpleAlertBtn.click();
    }

    public void clickConfirmAlert() {
        confirmAlertBtn.click();
    }

    public void clickPromptAlert() {
        promptAlertBtn.click();
    }

    public void clickToastAlert() {
        toastAlertBtn.click();
    }

    public void clickSweetAlert() {
        sweetAlertBtn.click();
    }

    public void clickShareDialog() {
        shareDialogBtn.click();
    }

    public void clickModalCancel() {
        modalCancelBtn.click();
    }

    public void clickDialogClose() {
        dialogCloseBtn.click();
    }

    // --- Retrievals & State Checks ---

    public String getConfirmResultText() {
        return confirmResult.innerText();
    }

    public String getPromptResultText() {
        return promptResult.isVisible() ? promptResult.innerText() : "";
    }

    public boolean isPromptResultEmptyOrHidden() {
        return !promptResult.isVisible() || promptResult.innerText().trim().isEmpty();
    }

    public Locator getToastNotification() {
        return toastNotification;
    }

    public String getToastText() {
        return toastNotification.innerText();
    }

    public Locator getModalDialog() {
        return modalDialog;
    }

    public Locator getDialogLinkInput() {
        return dialogLinkInput;
    }

    public String getDialogLinkInputValue() {
        return dialogLinkInput.inputValue();
    }

    public boolean areAllAlertTriggersVisible() {
        return simpleAlertBtn.isVisible() &&
               confirmAlertBtn.isVisible() &&
               promptAlertBtn.isVisible() &&
               toastAlertBtn.isVisible() &&
               sweetAlertBtn.isVisible() &&
               shareDialogBtn.isVisible();
    }
}