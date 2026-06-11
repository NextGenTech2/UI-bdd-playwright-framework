package com.ui.framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class BankLoginPage extends BasePage {

    private final Locator usernameInput;
    private final Locator passwordInput;
    private final Locator loginBtn;
    private final Locator pageTitle;
    private final Locator errorAlert;
    private final Locator togglePasswordBtn;
    private final Locator viewerBadge;
    private final Locator roleIndicator;
    private final Locator addNewAccountBtn;

    public BankLoginPage(Page page) {
        super(page);
        this.usernameInput = page.locator("[data-testid='username-input']");
        this.passwordInput = page.locator("[data-testid='password-input']");
        this.loginBtn = page.locator("[data-testid='login-button']");
        this.pageTitle = page.locator("[data-testid='page-title']");
        this.errorAlert = page.locator("[data-testid='login-alert']");
        this.togglePasswordBtn = page.locator("[data-testid='toggle-password-btn']");
        this.viewerBadge = page.locator("[data-testid='viewer-badge']");
        this.roleIndicator = page.locator("[data-testid='role-indicator']");
        this.addNewAccountBtn = page.locator("button:has-text('Add New Account')");
    }

    public void enterUsername(String username) {
        usernameInput.fill(username);
    }

    public void enterPassword(String password) {
        passwordInput.fill(password);
    }

    public void clickLogin() {
        loginBtn.click();
    }

    public void pressEnterInPassword() {
        passwordInput.press("Enter");
    }

    public String getPasswordInputType() {
        return passwordInput.getAttribute("type");
    }

    public void clickTogglePasswordVisibility() {
        togglePasswordBtn.click();
    }

    public Locator getPageTitleLocator() {
        return pageTitle;
    }

    public Locator getErrorAlertLocator() {
        return errorAlert;
    }

    public Locator getViewerBadgeLocator() {
        return viewerBadge;
    }

    public Locator getRoleIndicatorLocator() {
        return roleIndicator;
    }

    public Locator getAddNewAccountBtnLocator() {
        return addNewAccountBtn;
    }
}