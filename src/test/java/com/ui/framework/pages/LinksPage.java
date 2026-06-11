package com.ui.framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.MouseButton;

public class LinksPage extends BasePage {

    // Locators
    private final Locator homeLink;
    private final Locator newTabLink;
    private final Locator brokenLink;
    private final Locator dynamicLink;
    private final Locator allLinks;

    public LinksPage(Page page) {
        super(page);

        // Using a combination of role locators and data-testids for robustness
        //this.homeLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Home"));
        this.homeLink = page.locator("[data-testid='link-internal-home']");
        this.newTabLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Open in New Tab"));
        this.brokenLink = page.locator("[data-testid='link-broken']");
        this.dynamicLink = page.locator("[data-testid='link-dynamic']");
        this.allLinks = page.locator("a");
    }

    // --- Actions ---

    public void clickHomeLink() {
        homeLink.click();
    }

    public Page clickNewTabLink() {
        // This action triggers a new tab, so we return the new Page object
        return page.waitForPopup(newTabLink::click);
    }

    public void focusHomeLink() {
        homeLink.focus();
    }

    public void pressEnterOnHomeLink() {
        homeLink.press("Enter");
    }

    public void hoverHomeLink() {
        homeLink.hover();
    }

    public void rightClickHomeLink() {
        homeLink.click(new Locator.ClickOptions().setButton(MouseButton.RIGHT));
    }

    // --- Retrievals & State Checks ---

    public String getHomeLinkText() {
        return homeLink.innerText();
    }

    public String getNewTabLinkTarget() {
        return newTabLink.getAttribute("target");
    }

    public String getBrokenLinkHref() {
        return brokenLink.getAttribute("href");
    }

    public String getHomeLinkHref() {
        return homeLink.getAttribute("href");
    }

    public Locator getAllLinks() {
        return allLinks;
    }

    public String getDynamicLinkHref() {
        return dynamicLink.getAttribute("href");
    }

    public boolean areAllPrimaryLinksVisible() {
        return homeLink.isVisible() && newTabLink.isVisible() && brokenLink.isVisible();
    }
}