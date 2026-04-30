package com.ui.framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

/**
 * Page Object for the Login Page.
 * Contains only Locators and Actions. NO Assertions!
 */
public class LoginPage extends BasePage {

    // Locators
    private final Locator usernameInput;
    private final Locator passwordInput;
    private final Locator loginButton;

    public LoginPage(Page page) {
        super(page);
        // Using unique data-qa attributes to avoid ambiguity with the Signup form's email input
        this.usernameInput = page.locator("[data-testid='email-input']");
        this.passwordInput = page.locator("[id='password']");
        //this.passwordInput = page.getByPlaceholder("Password");
        this.loginButton = page.locator("[id='login-btn']");
        //this.loginButton = page.getByRole(AriaRole.BUTTON
        //this.loginButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login"));
    }

    // Actions
    public void enterUsername(String username) {
        usernameInput.fill(username, new Locator.FillOptions().setForce(true));
    }

    public void enterPassword(String password) {
        passwordInput.fill(password, new Locator.FillOptions().setForce(true));
    }

    public void clickLogin() {
        loginButton.click(new Locator.ClickOptions().setForce(true));
    }

    // Composite action for convenience
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        
    }
}