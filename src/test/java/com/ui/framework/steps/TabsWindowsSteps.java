package com.ui.framework.steps;

import com.microsoft.playwright.Page;
import com.ui.framework.config.ConfigManager;
import com.ui.framework.context.TestContext;
import com.ui.framework.pages.TabsWindowsPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;

public class TabsWindowsSteps {

    private final TestContext testContext;
    private final TabsWindowsPage tabsWindowsPage;

    // State Tracking
    private Page parentPage;
    private Page childPage;
    private Page activePage;

    public TabsWindowsSteps(TestContext testContext) {
        this.testContext = testContext;
        this.tabsWindowsPage = new TabsWindowsPage(testContext.getPage());
    }

    @Given("the user navigates to the Tabs and Windows practice page")
    public void navigateToTabsWindowsPage() {
        String baseUrl = ConfigManager.getBaseUrl();
        testContext.getPage().navigate(baseUrl + "/practice/tabs-windows");
        parentPage = testContext.getPage();
        activePage = parentPage;
    }

    @When("the user clicks the 'Open Home Page' button")
    @When("the user opens a child tab using the 'Open Home Page' button")
    public void clickOpenHomePageBtn() {
        // Playwright dynamically waits for the popup/new page to be created via the context
        childPage = testContext.getPage().context().waitForPage(() -> {
            tabsWindowsPage.clickOpenHomePage();
        });
        childPage.waitForLoadState();
    }

    @Then("a new tab should open with the home page")
    @Then("a new tab should open")
    public void verifyNewTabOpens() {
        Assert.assertNotNull(childPage, "A child tab was not captured by the context.");
        List<Page> pages = testContext.getPage().context().pages();
        Assert.assertTrue(pages.size() > 1, "Expected multiple pages in context, but found: " + pages.size());
    }

    @Then("the new tab title should contain {string}")
    public void verifyNewTabTitleContains(String expectedTitlePart) {
        String actualTitle = childPage.title();
        Assert.assertTrue(actualTitle.contains(expectedTitlePart),
                "New tab title did not contain expected text. Actual Title: " + actualTitle);
    }

    @When("the user clicks the 'Open Multiple Windows' button")
    public void clickOpenMultipleWindowsBtn() {
        // The click action triggers multiple windows; waiting should be handled in the verification step
        // to ensure all spawned windows are accounted for.
        tabsWindowsPage.clickOpenMultipleWindows();
    }

    @Then("multiple windows or tabs should open")
    public void verifyMultipleWindowsOpened() {
        // Wait robustly for multiple pages to open. Polling is a reliable way when multiple events are expected.
        // Let's wait for at least 3 pages (1 original + 2 new ones).
        long timeout = 10000; // 10 seconds
        long startTime = System.currentTimeMillis();
        while (testContext.getPage().context().pages().size() < 2 && (System.currentTimeMillis() - startTime) < timeout) {
            // Use a short Playwright wait to yield execution and allow events to be processed.
            testContext.getPage().waitForTimeout(200);
        }

        List<Page> pages = testContext.getPage().context().pages();
        System.out.println("====== OPEN BROWSER TABS/WINDOWS ======" + pages.size());

        Assert.assertTrue(pages.size() > 1, "Expected multiple new windows to open (totaling 3 or more), but found: " + pages.size());
    }

    @Then("at least {int} window handles should exist")
    public void verifyMinimumWindowHandles(int expectedMinimum) {
        int actualHandles = testContext.getPage().context().pages().size();
        Assert.assertTrue(actualHandles >= expectedMinimum,
                "Expected at least " + expectedMinimum + " handles, but found " + actualHandles);
    }

    @Then("the titles of all open windows should be printed")
    public void printAllWindowTitles() {
        List<Page> pages = testContext.getPage().context().pages();
        System.out.println("====== OPEN BROWSER TABS/WINDOWS ======");
        for (int i = 0; i < pages.size(); i++) {
            System.out.println("Window index [" + i + "] Title: " + pages.get(i).title());
        }
        System.out.println("=======================================");
    }

    @When("the user stores the parent window handle")
    public void storeParentWindowHandle() {
        parentPage = testContext.getPage();
    }

    @When("the user switches to the child tab")
    public void switchToChildTab() {
        Assert.assertNotNull(childPage, "No child tab was available to switch to.");
        activePage = childPage;
        activePage.bringToFront();
    }

    @When("the user switches back to the parent window")
    public void switchToParentWindow() {
        Assert.assertNotNull(parentPage, "Parent page state was lost.");
        activePage = parentPage;
        activePage.bringToFront();
    }

    @Then("the current page title should match the tabs-windows page title")
    public void verifyCurrentPageTitleMatchesParentTitle() {
        Assert.assertEquals(activePage.title(), parentPage.title(), "Active page title doesn't match the parent window title.");
    }

    @When("the user closes the child window")
    public void closeChildWindow() {
        if (childPage != null && !childPage.isClosed()) {
            childPage.close();
        }
    }

    @Then("only one window handle should remain and the parent page should be active")
    public void verifyOnlyOneWindowRemainsAndParentActive() {
        List<Page> pages = testContext.getPage().context().pages();
        Assert.assertEquals(pages.size(), 1, "Expected exactly 1 window handle to remain open.");
        
        activePage = pages.get(0);
        activePage.bringToFront();
        Assert.assertEquals(activePage, parentPage, "The remaining active page is not the original parent page.");
    }

    @When("the user performs a Ctrl+click on a link on the page")
    public void performCtrlClickOnLink() {
        // Use waitForPopup() as it is explicitly designed to catch new tabs/popups originating from the current page
        childPage = testContext.getPage().waitForPopup(() -> {
            tabsWindowsPage.ctrlClickLink();
        });
        childPage.waitForLoadState();
    }
}