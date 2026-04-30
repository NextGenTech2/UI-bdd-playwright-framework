package com.ui.framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class DashboardPage {

    private final Page page;

    // Core page locators
    private final Locator pageHeader;
    private final Locator exportButton;
    private final Locator importButton;
    private final Locator clearDataButton;

    public DashboardPage(Page page) {
        this.page = page;
        
        // Using Playwright's recommended role-based locators for top-level interactive elements
        this.pageHeader = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("QA Study Tracker"));
        this.exportButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Export"));
        this.importButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Import"));
        this.clearDataButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Clear Data"));
    }

    // ------ Required by existing DashboardSteps.java ------ //

    public String getOverallPercentage() {
        return getPercentageForSubject("Overall");
    }

    public String getTopicStats() {
        return getTopicCountForSubject("Overall");
    }

    // ------ Dynamic Locators for specific Subjects ------ //

    /**
     * Extracts the percentage (e.g. "16%") for any given subject block (Overall, API Testing, Playwright, etc.)
     */
    public String getPercentageForSubject(String subjectName) {
        return page.locator(String.format("//span[text()='%s']/following-sibling::span", subjectName)).innerText().trim();
    }

    /**
     * Extracts the topic counts (e.g. "10 / 64 topics") for any given subject block
     */
    public String getTopicCountForSubject(String subjectName) {
        return page.locator(String.format("//span[text()='%s']/parent::div/following-sibling::div[contains(text(), 'topics')]", subjectName)).innerText().trim();
    }
}