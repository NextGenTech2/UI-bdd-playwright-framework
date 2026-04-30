package com.ui.framework.steps;

import com.ui.framework.context.TestContext;
import com.ui.framework.pages.DashboardPage;
import com.ui.framework.utils.WaitUtils;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.testng.Assert;

/**
 * Step definitions for Dashboard functionality after a user is logged in.
 */
public class DashboardSteps {

    private final TestContext testContext;
    private final DashboardPage dashboardPage;

    // PicoContainer automatically injects the TestContext
    public DashboardSteps(TestContext testContext) {
        this.testContext = testContext;
        this.dashboardPage = new DashboardPage(testContext.getPage());
    }

    

    @Then("the dashboard should show overall percentage as {string}")
public void verifyPercentage(String expectedPercentage) {
    testContext.getPage().reload();
     WaitUtils.waitForNetworkIdle(testContext.getPage());
    String actualPercentage = dashboardPage.getOverallPercentage();
    Assert.assertEquals(actualPercentage, expectedPercentage);
}

@Then("the topic count should be {string}")
public void verifyTopicCount(String expectedCount) {
    String actualCount = dashboardPage.getTopicStats();
    Assert.assertEquals(actualCount, expectedCount);
}
@When("the user refreshes the page")
public void userRefreshesThePage() {
    testContext.getPage().reload();
    WaitUtils.waitForNetworkIdle(testContext.getPage());
}
}