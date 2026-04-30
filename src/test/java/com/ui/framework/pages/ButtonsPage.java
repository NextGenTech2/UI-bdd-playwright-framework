package com.ui.framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.BoundingBox;

public class ButtonsPage {

    private final Page page;

    // Locators
    private final Locator primaryButton;
    private final Locator doubleClickButton;
    private final Locator rightClickButton;
    private final Locator disabledButton;
    private final Locator stateChangingButton;
    private final Locator actionMessage;
    private final Locator adjacentElement;

    public ButtonsPage(Page page) {
        this.page = page;
        // Update these locators as needed based on the exact DOM of the page
        this.primaryButton = page.locator("#btn-goto-home");
        this.doubleClickButton = page.locator("#double-click");
        this.rightClickButton = page.locator("#right-click");
        this.disabledButton = page.locator("button[disabled], input[type='button'][disabled]").first();
        this.stateChangingButton = page.locator("#click"); // Reusing primary if it changes state
        this.actionMessage = page.locator("#message, .success-message").first();
        this.adjacentElement = page.locator("h2, h3, p").first(); // Fallback adjacent element for overlap testing
    }

    public void clickPrimaryButton() {
        primaryButton.click();
    }

    public void forceClickDisabledButton() {
        // Playwright strictly prevents clicking disabled elements. We force it to test if backend/JS handles it.
        disabledButton.click(new Locator.ClickOptions().setForce(true));
    }

    public void doubleClickButton() {
        doubleClickButton.dblclick();
    }

    public void rightClickButton() {
        rightClickButton.click(new Locator.ClickOptions().setButton(com.microsoft.playwright.options.MouseButton.RIGHT));
    }

    public void hoverPrimaryButton() {
        primaryButton.hover();
    }

    public void clickStateChangingButton() {
        stateChangingButton.click();
    }

    public void focusPrimaryButton() {
        primaryButton.focus();
    }

    public String getPrimaryButtonText() {
        return primaryButton.innerText().trim();
    }

    public String getActionMessageText() {
        return actionMessage.innerText().trim();
    }

    public boolean isActionMessageVisible() {
        return actionMessage.isVisible();
    }

    public boolean isPrimaryButtonEnabled() {
        return primaryButton.isEnabled();
    }

    public boolean isDisabledButtonDisabled() {
        return disabledButton.isDisabled();
    }

    public String getPrimaryButtonAttribute(String attributeName) {
        return primaryButton.getAttribute(attributeName);
    }

    public boolean isPrimaryButtonVisible() {
        return primaryButton.isVisible();
    }

    public String getCssProperty(Locator locator, String propertyName) {
        return (String) locator.evaluate("el => window.getComputedStyle(el).getPropertyValue('" + propertyName + "')");
    }

    public String getPrimaryButtonCssProperty(String propertyName) {
        return getCssProperty(primaryButton, propertyName);
    }

    public boolean doesPrimaryButtonIntersectWithAdjacent() {
        BoundingBox box1 = primaryButton.boundingBox();
        BoundingBox box2 = adjacentElement.boundingBox();

        if (box1 == null || box2 == null) return false;

        // Check for intersection
        return !(box2.x >= box1.x + box1.width ||
                 box2.x + box2.width <= box1.x ||
                 box2.y >= box1.y + box1.height ||
                 box2.y + box2.height <= box1.y);
    }

    public Locator getPrimaryButtonLocator() {
        return primaryButton;
    }
}