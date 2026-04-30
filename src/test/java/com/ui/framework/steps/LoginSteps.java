package com.ui.framework.steps;

import com.ui.framework.config.ConfigManager;
import com.ui.framework.context.TestContext;
import com.ui.framework.pages.LoginPage;
import com.ui.framework.data.JsonDataReader;
import com.ui.framework.data.User;
import java.util.List;
import java.util.Map;
import io.cucumber.datatable.DataTable;

import com.microsoft.playwright.options.LoadState;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import com.ui.framework.assertions.WebAssertions;

/**
 * Step definitions for Login functionality.
 * Strictly delegates to Page Objects and maintains no business logic.
 */
public class LoginSteps {

    private final TestContext testContext;
    private final LoginPage loginPage;

    // PicoContainer automatically injects the TestContext
    public LoginSteps(TestContext testContext) {
        this.testContext = testContext;
        this.loginPage = new LoginPage(testContext.getPage());
    }

    @Given("the user is on the login page")
    public void navigateToLoginPage() {
        String baseUrl = ConfigManager.getBaseUrl();
        System.out.println("DEBUG: Navigating to URL -> " + baseUrl + "/login");
        testContext.getPage().navigate(baseUrl + "/login");
        
        // Ensure the DOM has finished loading before we attempt to interact with it
        testContext.getPage().waitForLoadState(LoadState.DOMCONTENTLOADED);
    }

    @When("the user logs in with {string} credentials from external data")
    public void userLogsInWithCredentialsFromExternalData(String targetUsername) {
        List<User> users = JsonDataReader.readList("testdata/users.json", User.class);
        User targetUser = users.stream()
                .filter(u -> u.getUsername().equals(targetUsername))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("User not found in JSON: " + targetUsername));
        
        loginPage.login(targetUser.getUsername(), targetUser.getPassword());
        
    }

    @Then("the user should see the dashboard page with {string}:")
    public void userShouldSeeDashboardPage(String columnKey, DataTable dataTable) {
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        String expectedTitle = data.get(0).get(columnKey);
        WebAssertions.assertPageTitle(testContext.getPage(), expectedTitle);
    }
}